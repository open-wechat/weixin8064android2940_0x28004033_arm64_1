package org.chromium.net.impl;

import android.os.Build;
import java.nio.ByteBuffer;
import java.time.Duration;
import java.util.AbstractMap;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import org.chromium.base.Log;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.net.CronetException;
import org.chromium.net.InlineExecutionProhibitedException;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UrlRequest;
import org.chromium.net.impl.CronetLogger;
import org.chromium.net.impl.VersionSafeCallbacks;

@JNINamespace("cronet")
/* loaded from: classes15.dex */
public final class CronetUrlRequest extends UrlRequestBase {
    static final /* synthetic */ boolean $assertionsDisabled = false;
    private final boolean mAllowDirectExecutor;
    private final VersionSafeCallbacks.UrlRequestCallback mCallback;
    private final int mCronetEngineId;
    private final boolean mDisableCache;
    private final boolean mDisableConnectionMigration;
    private CronetException mException;
    private final Executor mExecutor;
    private int mFinishedReason;
    private final int mIdempotency;
    private String mInitialMethod;
    private final String mInitialUrl;
    private final CronetLogger mLogger;
    private CronetMetrics mMetrics;
    private final long mNetworkHandle;
    private Runnable mOnDestroyedCallbackForTesting;
    private OnReadCompletedRunnable mOnReadCompletedTask;
    private final int mPriority;
    private boolean mQuicConnectionMigrationAttempted;
    private boolean mQuicConnectionMigrationSuccessful;
    private final Collection<Object> mRequestAnnotations;
    private final CronetUrlRequestContext mRequestContext;
    private final VersionSafeCallbacks.RequestFinishedInfoListener mRequestFinishedListener;
    private final HeadersList mRequestHeaders;
    private UrlResponseInfoImpl mResponseInfo;
    private boolean mStarted;
    private final int mTrafficStatsTag;
    private final boolean mTrafficStatsTagSet;
    private final int mTrafficStatsUid;
    private final boolean mTrafficStatsUidSet;
    private CronetUploadDataStream mUploadDataStream;
    private final List<String> mUrlChain;
    private long mUrlRequestAdapter;
    private final Object mUrlRequestAdapterLock = new Object();
    private boolean mWaitingOnRead;
    private boolean mWaitingOnRedirect;

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.mUploadDataStream.initializeWithRequest();
            synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                if (CronetUrlRequest.this.isDoneLocked()) {
                    return;
                }
                CronetUrlRequest.this.mUploadDataStream.attachNativeAdapterToRequest(CronetUrlRequest.this.mUrlRequestAdapter);
                CronetUrlRequest.this.startInternalLocked();
            }
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ VersionSafeCallbacks.UrlRequestStatusListener val$listener;

        public AnonymousClass2(VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener) {
            urlRequestStatusListener = urlRequestStatusListener;
        }

        @Override // java.lang.Runnable
        public void run() {
            urlRequestStatusListener.onStatus(-1);
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ String val$newLocation;
        final /* synthetic */ UrlResponseInfoImpl val$responseInfo;

        public AnonymousClass3(UrlResponseInfoImpl urlResponseInfoImpl, String str) {
            urlResponseInfoImpl = urlResponseInfoImpl;
            str = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.checkCallingThread();
            synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                if (CronetUrlRequest.this.isDoneLocked()) {
                    return;
                }
                CronetUrlRequest.this.mWaitingOnRedirect = true;
                try {
                    CronetUrlRequest.this.mCallback.onRedirectReceived(CronetUrlRequest.this, urlResponseInfoImpl, str);
                } catch (Exception e16) {
                    CronetUrlRequest.this.onCallbackException(e16);
                }
            }
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$4 */
    public class AnonymousClass4 implements Runnable {
        public AnonymousClass4() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.checkCallingThread();
            synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                if (CronetUrlRequest.this.isDoneLocked()) {
                    return;
                }
                CronetUrlRequest.this.mWaitingOnRead = true;
                try {
                    VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    urlRequestCallback.onResponseStarted(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                } catch (Exception e16) {
                    CronetUrlRequest.this.onCallbackException(e16);
                }
            }
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$5 */
    public class AnonymousClass5 implements Runnable {
        public AnonymousClass5() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                if (CronetUrlRequest.this.isDoneLocked()) {
                    return;
                }
                CronetUrlRequest.this.destroyRequestAdapterLocked(0);
                try {
                    VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    urlRequestCallback.onSucceeded(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                } catch (Exception e16) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onSucceeded method", (Throwable) e16);
                }
                CronetUrlRequest.this.maybeReportMetrics();
            }
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$6 */
    public class AnonymousClass6 implements Runnable {
        public AnonymousClass6() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                urlRequestCallback.onCanceled(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
            } catch (Exception e16) {
                Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onCanceled method", (Throwable) e16);
            }
            CronetUrlRequest.this.maybeReportMetrics();
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ VersionSafeCallbacks.UrlRequestStatusListener val$listener;
        final /* synthetic */ int val$loadState;

        public AnonymousClass7(VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener, int i16) {
            urlRequestStatusListener = urlRequestStatusListener;
            i = i16;
        }

        @Override // java.lang.Runnable
        public void run() {
            urlRequestStatusListener.onStatus(UrlRequestBase.convertLoadState(i));
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$8 */
    public class AnonymousClass8 implements Runnable {
        public AnonymousClass8() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                urlRequestCallback.onFailed(cronetUrlRequest, cronetUrlRequest.mResponseInfo, CronetUrlRequest.this.mException);
            } catch (Exception e16) {
                Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onFailed method", (Throwable) e16);
            }
            CronetUrlRequest.this.maybeReportMetrics();
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequest$9 */
    public class AnonymousClass9 implements Runnable {
        final /* synthetic */ RefCountDelegate val$inflightCallbackCount;
        final /* synthetic */ RequestFinishedInfo val$requestInfo;

        public AnonymousClass9(RequestFinishedInfo requestFinishedInfo, RefCountDelegate refCountDelegate) {
            requestFinishedInfo = requestFinishedInfo;
            refCountDelegate = refCountDelegate;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    CronetUrlRequest.this.mRequestFinishedListener.onRequestFinished(requestFinishedInfo);
                } catch (Exception e16) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception thrown from request finished listener", (Throwable) e16);
                }
            } finally {
                refCountDelegate.decrement();
            }
        }
    }

    /* loaded from: classes14.dex */
    public static final class HeadersList extends ArrayList<Map.Entry<String, String>> {
    }

    public interface Natives {
        @NativeClassQualifiedName("CronetURLRequestAdapter")
        boolean addRequestHeader(long j16, CronetUrlRequest cronetUrlRequest, String str, String str2);

        long createRequestAdapter(CronetUrlRequest cronetUrlRequest, long j16, String str, int i16, boolean z16, boolean z17, boolean z18, int i17, boolean z19, int i18, int i19, long j17);

        @NativeClassQualifiedName("CronetURLRequestAdapter")
        void destroy(long j16, CronetUrlRequest cronetUrlRequest, boolean z16);

        @NativeClassQualifiedName("CronetURLRequestAdapter")
        void followDeferredRedirect(long j16, CronetUrlRequest cronetUrlRequest);

        @NativeClassQualifiedName("CronetURLRequestAdapter")
        void getStatus(long j16, CronetUrlRequest cronetUrlRequest, VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener);

        @NativeClassQualifiedName("CronetURLRequestAdapter")
        boolean readData(long j16, CronetUrlRequest cronetUrlRequest, ByteBuffer byteBuffer, int i16, int i17);

        @NativeClassQualifiedName("CronetURLRequestAdapter")
        boolean setHttpMethod(long j16, CronetUrlRequest cronetUrlRequest, String str);

        @NativeClassQualifiedName("CronetURLRequestAdapter")
        void start(long j16, CronetUrlRequest cronetUrlRequest);
    }

    public final class OnReadCompletedRunnable implements Runnable {
        ByteBuffer mByteBuffer;

        public /* synthetic */ OnReadCompletedRunnable(CronetUrlRequest cronetUrlRequest, b bVar) {
            this();
        }

        @Override // java.lang.Runnable
        public void run() {
            CronetUrlRequest.this.checkCallingThread();
            ByteBuffer byteBuffer = this.mByteBuffer;
            this.mByteBuffer = null;
            try {
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.this.mWaitingOnRead = true;
                    VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    urlRequestCallback.onReadCompleted(cronetUrlRequest, cronetUrlRequest.mResponseInfo, byteBuffer);
                }
            } catch (Exception e16) {
                CronetUrlRequest.this.onCallbackException(e16);
            }
        }

        private OnReadCompletedRunnable() {
        }
    }

    public CronetUrlRequest(CronetUrlRequestContext cronetUrlRequestContext, String str, int i16, UrlRequest.Callback callback, Executor executor, Collection<Object> collection, boolean z16, boolean z17, boolean z18, boolean z19, int i17, boolean z26, int i18, RequestFinishedInfo.Listener listener, int i19, long j16) {
        ArrayList arrayList = new ArrayList();
        this.mUrlChain = arrayList;
        this.mRequestHeaders = new HeadersList();
        Objects.requireNonNull(str, "URL is required");
        Objects.requireNonNull(callback, "Listener is required");
        Objects.requireNonNull(executor, "Executor is required");
        this.mAllowDirectExecutor = z18;
        this.mRequestContext = cronetUrlRequestContext;
        this.mCronetEngineId = cronetUrlRequestContext.getCronetEngineId();
        this.mLogger = cronetUrlRequestContext.getCronetLogger();
        this.mInitialUrl = str;
        arrayList.add(str);
        this.mPriority = convertRequestPriority(i16);
        this.mCallback = new VersionSafeCallbacks.UrlRequestCallback(callback);
        this.mExecutor = executor;
        this.mRequestAnnotations = collection;
        this.mDisableCache = z16;
        this.mDisableConnectionMigration = z17;
        this.mTrafficStatsTagSet = z19;
        this.mTrafficStatsTag = i17;
        this.mTrafficStatsUidSet = z26;
        this.mTrafficStatsUid = i18;
        this.mRequestFinishedListener = listener != null ? new VersionSafeCallbacks.RequestFinishedInfoListener(listener) : null;
        this.mIdempotency = convertIdempotency(i19);
        this.mNetworkHandle = j16;
    }

    private CronetLogger.CronetTrafficInfo buildCronetTrafficInfo() {
        Map<String, List<String>> mapEmptyMap;
        String str;
        boolean zWasCached;
        int i16;
        long jEstimateHeadersSizeInBytes;
        long jMax;
        long jEstimateHeadersSizeInBytes2;
        long jMax2;
        UrlResponseInfoImpl urlResponseInfoImpl = this.mResponseInfo;
        if (urlResponseInfoImpl != null) {
            mapEmptyMap = urlResponseInfoImpl.getAllHeaders();
            String negotiatedProtocol = this.mResponseInfo.getNegotiatedProtocol();
            int httpStatusCode = this.mResponseInfo.getHttpStatusCode();
            zWasCached = this.mResponseInfo.wasCached();
            str = negotiatedProtocol;
            i16 = httpStatusCode;
        } else {
            mapEmptyMap = Collections.emptyMap();
            str = "";
            zWasCached = false;
            i16 = 0;
        }
        long jLongValue = this.mMetrics.getSentByteCount().longValue();
        if (zWasCached && jLongValue == 0) {
            jEstimateHeadersSizeInBytes = 0;
            jMax = 0;
        } else {
            jEstimateHeadersSizeInBytes = estimateHeadersSizeInBytes(this.mRequestHeaders);
            jMax = Math.max(0L, jLongValue - jEstimateHeadersSizeInBytes);
        }
        long jLongValue2 = this.mMetrics.getReceivedByteCount().longValue();
        if (zWasCached && jLongValue2 == 0) {
            jEstimateHeadersSizeInBytes2 = 0;
            jMax2 = 0;
        } else {
            jEstimateHeadersSizeInBytes2 = estimateHeadersSizeInBytes(mapEmptyMap);
            jMax2 = Math.max(0L, jLongValue2 - jEstimateHeadersSizeInBytes2);
        }
        return new CronetLogger.CronetTrafficInfo(jEstimateHeadersSizeInBytes, jMax, jEstimateHeadersSizeInBytes2, jMax2, i16, (this.mMetrics.getRequestStart() == null || this.mMetrics.getResponseStart() == null) ? Duration.ofSeconds(0L) : Duration.ofMillis(this.mMetrics.getResponseStart().getTime() - this.mMetrics.getRequestStart().getTime()), (this.mMetrics.getRequestStart() == null || this.mMetrics.getRequestEnd() == null) ? Duration.ofSeconds(0L) : Duration.ofMillis(this.mMetrics.getRequestEnd().getTime() - this.mMetrics.getRequestStart().getTime()), str, this.mQuicConnectionMigrationAttempted, this.mQuicConnectionMigrationSuccessful);
    }

    private void checkNotStarted() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mStarted || isDoneLocked()) {
                throw new IllegalStateException("Request is already started.");
            }
        }
    }

    private static int convertIdempotency(int i16) {
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                return 0;
            }
        }
        return i17;
    }

    private static int convertRequestPriority(int i16) {
        if (i16 == 0) {
            return 1;
        }
        if (i16 == 1) {
            return 2;
        }
        if (i16 != 2) {
            return i16 != 4 ? 4 : 5;
        }
        return 3;
    }

    public void destroyRequestAdapterLocked(int i16) {
        this.mFinishedReason = i16;
        if (this.mUrlRequestAdapter == 0) {
            return;
        }
        this.mRequestContext.onRequestDestroyed();
        CronetUrlRequestJni.get().destroy(this.mUrlRequestAdapter, this, i16 == 2);
        this.mUrlRequestAdapter = 0L;
    }

    public static long estimateHeadersSizeInBytes(Map<String, List<String>> map) {
        long length = 0;
        if (map == null) {
            return 0L;
        }
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (entry.getKey() != null) {
                length += r3.length();
            }
            if (entry.getValue() != null) {
                while (entry.getValue().iterator().hasNext()) {
                    length += r2.next().length();
                }
            }
        }
        return length;
    }

    private void failWithException(CronetException cronetException) {
        synchronized (this.mUrlRequestAdapterLock) {
            if (isDoneLocked()) {
                return;
            }
            this.mException = cronetException;
            destroyRequestAdapterLocked(1);
        }
    }

    public boolean isDoneLocked() {
        return this.mStarted && this.mUrlRequestAdapter == 0;
    }

    public /* synthetic */ void lambda$maybeReportMetrics$0() {
        this.mRequestContext.onRequestFinished();
    }

    private int mapUrlRequestErrorToApiErrorCode(int i16) {
        switch (i16) {
            case 1:
                return 1;
            case 2:
                return 2;
            case 3:
                return 3;
            case 4:
                return 4;
            case 5:
                return 5;
            case 6:
                return 6;
            case 7:
                return 7;
            case 8:
                return 8;
            case 9:
                return 9;
            case 10:
                return 10;
            case 11:
                return 11;
            default:
                Log.e(CronetUrlRequestContext.LOG_TAG, "Unknown error code: " + i16);
                return i16;
        }
    }

    public void maybeReportMetrics() {
        RefCountDelegate refCountDelegate = new RefCountDelegate(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest$$a
            @Override // java.lang.Runnable
            public final void run() {
                this.f321563d.lambda$maybeReportMetrics$0();
            }
        });
        try {
            if (this.mMetrics == null) {
                refCountDelegate.decrement();
                return;
            }
            if (Build.VERSION.SDK_INT >= 26) {
                try {
                    this.mLogger.logCronetTrafficInfo(this.mCronetEngineId, buildCronetTrafficInfo());
                } catch (RuntimeException e16) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Error while trying to log CronetTrafficInfo: ", (Throwable) e16);
                }
            }
            RequestFinishedInfoImpl requestFinishedInfoImpl = new RequestFinishedInfoImpl(this.mInitialUrl, this.mRequestAnnotations, this.mMetrics, this.mFinishedReason, this.mResponseInfo, this.mException);
            this.mRequestContext.reportRequestFinished(requestFinishedInfoImpl, refCountDelegate);
            if (this.mRequestFinishedListener != null) {
                refCountDelegate.increment();
                try {
                    this.mRequestFinishedListener.getExecutor().execute(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.9
                        final /* synthetic */ RefCountDelegate val$inflightCallbackCount;
                        final /* synthetic */ RequestFinishedInfo val$requestInfo;

                        public AnonymousClass9(RequestFinishedInfo requestFinishedInfoImpl2, RefCountDelegate refCountDelegate2) {
                            requestFinishedInfo = requestFinishedInfoImpl2;
                            refCountDelegate = refCountDelegate2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                try {
                                    CronetUrlRequest.this.mRequestFinishedListener.onRequestFinished(requestFinishedInfo);
                                } catch (Exception e162) {
                                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception thrown from request finished listener", (Throwable) e162);
                                }
                            } finally {
                                refCountDelegate.decrement();
                            }
                        }
                    });
                } catch (RejectedExecutionException e17) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", (Throwable) e17);
                    refCountDelegate2.decrement();
                }
            }
            refCountDelegate2.decrement();
        } catch (Throwable th6) {
            refCountDelegate2.decrement();
            throw th6;
        }
    }

    public void onCallbackException(Exception exc) {
        CallbackExceptionImpl callbackExceptionImpl = new CallbackExceptionImpl("Exception received from UrlRequest.Callback", exc);
        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in CalledByNative method", (Throwable) exc);
        failWithException(callbackExceptionImpl);
    }

    private void onCanceled() {
        postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.6
            public AnonymousClass6() {
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                    CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                    urlRequestCallback.onCanceled(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                } catch (Exception e16) {
                    Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onCanceled method", (Throwable) e16);
                }
                CronetUrlRequest.this.maybeReportMetrics();
            }
        });
    }

    private void onError(int i16, int i17, int i18, String str, long j16) {
        UrlResponseInfoImpl urlResponseInfoImpl = this.mResponseInfo;
        if (urlResponseInfoImpl != null) {
            urlResponseInfoImpl.setReceivedByteCount(j16);
        }
        if (i16 == 10 || i16 == 3) {
            failWithException(new QuicExceptionImpl("Exception in CronetUrlRequest: " + str, i16, i17, i18));
        } else {
            failWithException(new NetworkExceptionImpl("Exception in CronetUrlRequest: " + str, mapUrlRequestErrorToApiErrorCode(i16), i17));
        }
    }

    private void onMetricsCollected(long j16, long j17, long j18, long j19, long j26, long j27, long j28, long j29, long j36, long j37, long j38, long j39, long j46, boolean z16, long j47, long j48, boolean z17, boolean z18) {
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mMetrics != null) {
                throw new IllegalStateException("Metrics collection should only happen once.");
            }
            this.mMetrics = new CronetMetrics(j16, j17, j18, j19, j26, j27, j28, j29, j36, j37, j38, j39, j46, z16, j47, j48);
            this.mQuicConnectionMigrationAttempted = z17;
            this.mQuicConnectionMigrationSuccessful = z18;
        }
    }

    private void onNativeAdapterDestroyed() {
        synchronized (this.mUrlRequestAdapterLock) {
            Runnable runnable = this.mOnDestroyedCallbackForTesting;
            if (runnable != null) {
                runnable.run();
            }
            if (this.mException == null) {
                return;
            }
            try {
                this.mExecutor.execute(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.8
                    public AnonymousClass8() {
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                            CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                            urlRequestCallback.onFailed(cronetUrlRequest, cronetUrlRequest.mResponseInfo, CronetUrlRequest.this.mException);
                        } catch (Exception e16) {
                            Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onFailed method", (Throwable) e16);
                        }
                        CronetUrlRequest.this.maybeReportMetrics();
                    }
                });
            } catch (RejectedExecutionException e16) {
                Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", (Throwable) e16);
            }
        }
    }

    private void onReadCompleted(ByteBuffer byteBuffer, int i16, int i17, int i18, long j16) {
        this.mResponseInfo.setReceivedByteCount(j16);
        if (byteBuffer.position() != i17 || byteBuffer.limit() != i18) {
            failWithException(new CronetExceptionImpl("ByteBuffer modified externally during read", null));
            return;
        }
        if (this.mOnReadCompletedTask == null) {
            this.mOnReadCompletedTask = new OnReadCompletedRunnable();
        }
        OnReadCompletedRunnable onReadCompletedRunnable = this.mOnReadCompletedTask;
        onReadCompletedRunnable.mByteBuffer = byteBuffer;
        postTaskToExecutor(onReadCompletedRunnable);
    }

    private void onRedirectReceived(String str, int i16, String str2, String[] strArr, boolean z16, String str3, String str4, long j16) {
        UrlResponseInfoImpl urlResponseInfoImplPrepareResponseInfoOnNetworkThread = prepareResponseInfoOnNetworkThread(i16, str2, strArr, z16, str3, str4, j16);
        this.mUrlChain.add(str);
        postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.3
            final /* synthetic */ String val$newLocation;
            final /* synthetic */ UrlResponseInfoImpl val$responseInfo;

            public AnonymousClass3(UrlResponseInfoImpl urlResponseInfoImplPrepareResponseInfoOnNetworkThread2, String str5) {
                urlResponseInfoImpl = urlResponseInfoImplPrepareResponseInfoOnNetworkThread2;
                str = str5;
            }

            @Override // java.lang.Runnable
            public void run() {
                CronetUrlRequest.this.checkCallingThread();
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.this.mWaitingOnRedirect = true;
                    try {
                        CronetUrlRequest.this.mCallback.onRedirectReceived(CronetUrlRequest.this, urlResponseInfoImpl, str);
                    } catch (Exception e16) {
                        CronetUrlRequest.this.onCallbackException(e16);
                    }
                }
            }
        });
    }

    private void onResponseStarted(int i16, String str, String[] strArr, boolean z16, String str2, String str3, long j16) {
        this.mResponseInfo = prepareResponseInfoOnNetworkThread(i16, str, strArr, z16, str2, str3, j16);
        postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.4
            public AnonymousClass4() {
            }

            @Override // java.lang.Runnable
            public void run() {
                CronetUrlRequest.this.checkCallingThread();
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.this.mWaitingOnRead = true;
                    try {
                        VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                        CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                        urlRequestCallback.onResponseStarted(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                    } catch (Exception e16) {
                        CronetUrlRequest.this.onCallbackException(e16);
                    }
                }
            }
        });
    }

    private void onStatus(VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener, int i16) {
        postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.7
            final /* synthetic */ VersionSafeCallbacks.UrlRequestStatusListener val$listener;
            final /* synthetic */ int val$loadState;

            public AnonymousClass7(VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener2, int i162) {
                urlRequestStatusListener = urlRequestStatusListener2;
                i = i162;
            }

            @Override // java.lang.Runnable
            public void run() {
                urlRequestStatusListener.onStatus(UrlRequestBase.convertLoadState(i));
            }
        });
    }

    private void onSucceeded(long j16) {
        this.mResponseInfo.setReceivedByteCount(j16);
        postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.5
            public AnonymousClass5() {
            }

            @Override // java.lang.Runnable
            public void run() {
                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                    if (CronetUrlRequest.this.isDoneLocked()) {
                        return;
                    }
                    CronetUrlRequest.this.destroyRequestAdapterLocked(0);
                    try {
                        VersionSafeCallbacks.UrlRequestCallback urlRequestCallback = CronetUrlRequest.this.mCallback;
                        CronetUrlRequest cronetUrlRequest = CronetUrlRequest.this;
                        urlRequestCallback.onSucceeded(cronetUrlRequest, cronetUrlRequest.mResponseInfo);
                    } catch (Exception e16) {
                        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in onSucceeded method", (Throwable) e16);
                    }
                    CronetUrlRequest.this.maybeReportMetrics();
                }
            }
        });
    }

    private void postTaskToExecutor(Runnable runnable) {
        try {
            this.mExecutor.execute(runnable);
        } catch (RejectedExecutionException e16) {
            Log.e(CronetUrlRequestContext.LOG_TAG, "Exception posting task to executor", (Throwable) e16);
            failWithException(new CronetExceptionImpl("Exception posting task to executor", e16));
        }
    }

    private UrlResponseInfoImpl prepareResponseInfoOnNetworkThread(int i16, String str, String[] strArr, boolean z16, String str2, String str3, long j16) {
        HeadersList headersList = new HeadersList();
        for (int i17 = 0; i17 < strArr.length; i17 += 2) {
            headersList.add(new AbstractMap.SimpleImmutableEntry(strArr[i17], strArr[i17 + 1]));
        }
        return new UrlResponseInfoImpl(new ArrayList(this.mUrlChain), i16, str, headersList, z16, str2, str3, j16);
    }

    public void startInternalLocked() {
        CronetUrlRequestJni.get().start(this.mUrlRequestAdapter, this);
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void addHeader(String str, String str2) {
        checkNotStarted();
        Objects.requireNonNull(str, "Invalid header name.");
        Objects.requireNonNull(str2, "Invalid header value.");
        this.mRequestHeaders.add(new AbstractMap.SimpleImmutableEntry(str, str2));
    }

    @Override // org.chromium.net.UrlRequest
    public void cancel() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (!isDoneLocked() && this.mStarted) {
                destroyRequestAdapterLocked(2);
            }
        }
    }

    public void checkCallingThread() {
        if (!this.mAllowDirectExecutor && this.mRequestContext.isNetworkThread(Thread.currentThread())) {
            throw new InlineExecutionProhibitedException();
        }
    }

    @Override // org.chromium.net.UrlRequest
    public void followRedirect() {
        synchronized (this.mUrlRequestAdapterLock) {
            if (!this.mWaitingOnRedirect) {
                throw new IllegalStateException("No redirect to follow.");
            }
            this.mWaitingOnRedirect = false;
            if (isDoneLocked()) {
                return;
            }
            CronetUrlRequestJni.get().followDeferredRedirect(this.mUrlRequestAdapter, this);
        }
    }

    @Override // org.chromium.net.UrlRequest
    public void getStatus(UrlRequest.StatusListener statusListener) {
        VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener = new VersionSafeCallbacks.UrlRequestStatusListener(statusListener);
        synchronized (this.mUrlRequestAdapterLock) {
            if (this.mUrlRequestAdapter != 0) {
                CronetUrlRequestJni.get().getStatus(this.mUrlRequestAdapter, this, urlRequestStatusListener);
            } else {
                postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.2
                    final /* synthetic */ VersionSafeCallbacks.UrlRequestStatusListener val$listener;

                    public AnonymousClass2(VersionSafeCallbacks.UrlRequestStatusListener urlRequestStatusListener2) {
                        urlRequestStatusListener = urlRequestStatusListener2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        urlRequestStatusListener.onStatus(-1);
                    }
                });
            }
        }
    }

    public long getUrlRequestAdapterForTesting() {
        long j16;
        synchronized (this.mUrlRequestAdapterLock) {
            j16 = this.mUrlRequestAdapter;
        }
        return j16;
    }

    @Override // org.chromium.net.UrlRequest
    public boolean isDone() {
        boolean zIsDoneLocked;
        synchronized (this.mUrlRequestAdapterLock) {
            zIsDoneLocked = isDoneLocked();
        }
        return zIsDoneLocked;
    }

    public void onUploadException(Throwable th6) {
        CallbackExceptionImpl callbackExceptionImpl = new CallbackExceptionImpl("Exception received from UploadDataProvider", th6);
        Log.e(CronetUrlRequestContext.LOG_TAG, "Exception in upload method", th6);
        failWithException(callbackExceptionImpl);
    }

    @Override // org.chromium.net.UrlRequest
    public void read(ByteBuffer byteBuffer) {
        Preconditions.checkHasRemaining(byteBuffer);
        Preconditions.checkDirect(byteBuffer);
        synchronized (this.mUrlRequestAdapterLock) {
            if (!this.mWaitingOnRead) {
                throw new IllegalStateException("Unexpected read attempt.");
            }
            this.mWaitingOnRead = false;
            if (isDoneLocked()) {
                return;
            }
            if (CronetUrlRequestJni.get().readData(this.mUrlRequestAdapter, this, byteBuffer, byteBuffer.position(), byteBuffer.limit())) {
                return;
            }
            this.mWaitingOnRead = true;
            throw new IllegalArgumentException("Unable to call native read");
        }
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void setHttpMethod(String str) {
        checkNotStarted();
        Objects.requireNonNull(str, "Method is required.");
        this.mInitialMethod = str;
    }

    public void setOnDestroyedCallbackForTesting(Runnable runnable) {
        synchronized (this.mUrlRequestAdapterLock) {
            this.mOnDestroyedCallbackForTesting = runnable;
        }
    }

    public void setOnDestroyedUploadCallbackForTesting(Runnable runnable) {
        this.mUploadDataStream.setOnDestroyedCallbackForTesting(runnable);
    }

    @Override // org.chromium.net.impl.UrlRequestBase
    public void setUploadDataProvider(UploadDataProvider uploadDataProvider, Executor executor) {
        Objects.requireNonNull(uploadDataProvider, "Invalid UploadDataProvider.");
        if (this.mInitialMethod == null) {
            this.mInitialMethod = "POST";
        }
        this.mUploadDataStream = new CronetUploadDataStream(uploadDataProvider, executor, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v26, types: [org.chromium.net.impl.CronetUrlRequest$Natives] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v3, types: [org.chromium.net.impl.CronetUrlRequest] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7, types: [org.chromium.net.impl.CronetUrlRequest] */
    /* JADX WARN: Type inference failed for: r7v8 */
    @Override // org.chromium.net.UrlRequest
    public void start() throws Throwable {
        Object obj;
        ?? r76;
        ?? HasNext;
        Map.Entry<String, String> next;
        Object obj2 = this.mUrlRequestAdapterLock;
        synchronized (obj2) {
            try {
                try {
                    checkNotStarted();
                    try {
                        obj = obj2;
                        try {
                            r76 = this;
                        } catch (RuntimeException e16) {
                            e = e16;
                            HasNext = 1;
                            r76 = this;
                        } catch (Throwable th6) {
                            th = th6;
                            throw th;
                        }
                        try {
                            r76.mUrlRequestAdapter = CronetUrlRequestJni.get().createRequestAdapter(this, this.mRequestContext.getUrlRequestContextAdapter(), this.mInitialUrl, this.mPriority, this.mDisableCache, this.mDisableConnectionMigration, this.mTrafficStatsTagSet, this.mTrafficStatsTag, this.mTrafficStatsUidSet, this.mTrafficStatsUid, this.mIdempotency, this.mNetworkHandle);
                            r76.mRequestContext.onRequestStarted();
                            if (r76.mInitialMethod != null && !CronetUrlRequestJni.get().setHttpMethod(r76.mUrlRequestAdapter, r76, r76.mInitialMethod)) {
                                throw new IllegalArgumentException("Invalid http method " + r76.mInitialMethod);
                            }
                            Iterator<Map.Entry<String, String>> it = r76.mRequestHeaders.iterator();
                            boolean z16 = false;
                            do {
                                HasNext = it.hasNext();
                                if (HasNext == 0) {
                                    CronetUploadDataStream cronetUploadDataStream = r76.mUploadDataStream;
                                    if (cronetUploadDataStream == null) {
                                        r76.mStarted = true;
                                        startInternalLocked();
                                        return;
                                    }
                                    try {
                                        if (!z16) {
                                            throw new IllegalArgumentException("Requests with upload data must have a Content-Type.");
                                        }
                                        r76.mStarted = true;
                                        cronetUploadDataStream.postTaskToExecutor(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequest.1
                                            public AnonymousClass1() {
                                            }

                                            @Override // java.lang.Runnable
                                            public void run() {
                                                CronetUrlRequest.this.mUploadDataStream.initializeWithRequest();
                                                synchronized (CronetUrlRequest.this.mUrlRequestAdapterLock) {
                                                    if (CronetUrlRequest.this.isDoneLocked()) {
                                                        return;
                                                    }
                                                    CronetUrlRequest.this.mUploadDataStream.attachNativeAdapterToRequest(CronetUrlRequest.this.mUrlRequestAdapter);
                                                    CronetUrlRequest.this.startInternalLocked();
                                                }
                                            }
                                        });
                                        return;
                                    } catch (RuntimeException e17) {
                                        e = e17;
                                        r76.destroyRequestAdapterLocked(HasNext);
                                        r76.mRequestContext.onRequestFinished();
                                        throw e;
                                    }
                                }
                                next = it.next();
                                if (next.getKey().equalsIgnoreCase("Content-Type") && !next.getValue().isEmpty()) {
                                    z16 = true;
                                }
                            } while (CronetUrlRequestJni.get().addRequestHeader(r76.mUrlRequestAdapter, this, next.getKey(), next.getValue()));
                            throw new IllegalArgumentException("Invalid header " + next.getKey() + "=" + next.getValue());
                        } catch (RuntimeException e18) {
                            e = e18;
                            r76 = r76;
                            HasNext = 1;
                            r76.destroyRequestAdapterLocked(HasNext);
                            r76.mRequestContext.onRequestFinished();
                            throw e;
                        }
                    } catch (RuntimeException e19) {
                        e = e19;
                        r76 = this;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    obj = obj2;
                }
            } catch (Throwable th8) {
                th = th8;
            }
        }
    }

    public static long estimateHeadersSizeInBytes(HeadersList headersList) {
        long length = 0;
        if (headersList == null) {
            return 0L;
        }
        Iterator<Map.Entry<String, String>> it = headersList.iterator();
        while (it.hasNext()) {
            Map.Entry<String, String> next = it.next();
            if (next.getKey() != null) {
                length += r3.length();
            }
            if (next.getValue() != null) {
                length += next.getValue().length();
            }
        }
        return length;
    }
}
