package org.chromium.net.impl;

import android.os.ConditionVariable;
import java.io.IOException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLStreamHandlerFactory;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.base.Log;
import org.chromium.base.ObserverList;
import org.chromium.base.annotations.JNINamespace;
import org.chromium.base.annotations.NativeClassQualifiedName;
import org.chromium.net.BidirectionalStream;
import org.chromium.net.CronetEngine;
import org.chromium.net.ExperimentalBidirectionalStream;
import org.chromium.net.NetworkQualityRttListener;
import org.chromium.net.NetworkQualityThroughputListener;
import org.chromium.net.RequestContextConfigOptions;
import org.chromium.net.RequestFinishedInfo;
import org.chromium.net.UrlRequest;
import org.chromium.net.impl.CronetEngineBuilderImpl;
import org.chromium.net.impl.CronetLogger;
import org.chromium.net.impl.VersionSafeCallbacks;
import org.chromium.net.urlconnection.CronetHttpURLConnection;
import org.chromium.net.urlconnection.CronetURLStreamHandlerFactory;

@JNINamespace("cronet")
/* loaded from: classes15.dex */
public class CronetUrlRequestContext extends CronetEngineBase {
    static final String LOG_TAG = "CronetUrlRequestContext";
    private static final HashSet<String> sInUseStoragePaths = new HashSet<>();
    private final AtomicInteger mActiveRequestCount;
    private final int mCronetEngineId;
    private int mDownstreamThroughputKbps;
    private int mEffectiveConnectionType;
    private final boolean mEnableTelemetry;
    private final Object mFinishedListenerLock;
    private final Map<RequestFinishedInfo.Listener, VersionSafeCallbacks.RequestFinishedInfoListener> mFinishedListenerMap;
    private int mHttpRttMs;
    private final String mInUseStoragePath;
    private final ConditionVariable mInitCompleted;
    private boolean mIsLogging;
    private boolean mIsStoppingNetLog;
    private final Object mLock;
    private final CronetLogger mLogger;
    private long mNetworkHandle;
    private final boolean mNetworkQualityEstimatorEnabled;
    private final Object mNetworkQualityLock;
    private Thread mNetworkThread;
    private final ObserverList<VersionSafeCallbacks.NetworkQualityRttListenerWrapper> mRttListenerList;
    private final AtomicInteger mRunningRequestCount;
    private final ConditionVariable mStopNetLogCompleted;
    private final ObserverList<VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper> mThroughputListenerList;
    private int mTransportRttMs;
    private long mUrlRequestContextAdapter;

    /* renamed from: org.chromium.net.impl.CronetUrlRequestContext$1 */
    public class AnonymousClass1 implements Runnable {
        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public void run() throws IOException {
            CronetLibraryLoader.ensureInitializedOnInitThread();
            synchronized (CronetUrlRequestContext.this.mLock) {
                CronetUrlRequestContextJni.get().initRequestContextOnInitThread(CronetUrlRequestContext.this.mUrlRequestContextAdapter, CronetUrlRequestContext.this);
            }
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequestContext$2 */
    public class AnonymousClass2 implements Runnable {
        final /* synthetic */ VersionSafeCallbacks.NetworkQualityRttListenerWrapper val$listener;
        final /* synthetic */ int val$rttMs;
        final /* synthetic */ int val$source;
        final /* synthetic */ long val$whenMs;

        public AnonymousClass2(VersionSafeCallbacks.NetworkQualityRttListenerWrapper networkQualityRttListenerWrapper, int i16, long j16, int i17) {
            networkQualityRttListenerWrapper = networkQualityRttListenerWrapper;
            i = i16;
            j = j16;
            i = i17;
        }

        @Override // java.lang.Runnable
        public void run() {
            networkQualityRttListenerWrapper.onRttObservation(i, j, i);
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequestContext$3 */
    public class AnonymousClass3 implements Runnable {
        final /* synthetic */ VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper val$listener;
        final /* synthetic */ int val$source;
        final /* synthetic */ int val$throughputKbps;
        final /* synthetic */ long val$whenMs;

        public AnonymousClass3(VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper networkQualityThroughputListenerWrapper, int i16, long j16, int i17) {
            networkQualityThroughputListenerWrapper = networkQualityThroughputListenerWrapper;
            i = i16;
            j = j16;
            i = i17;
        }

        @Override // java.lang.Runnable
        public void run() {
            networkQualityThroughputListenerWrapper.onThroughputObservation(i, j, i);
        }
    }

    /* renamed from: org.chromium.net.impl.CronetUrlRequestContext$4 */
    public class AnonymousClass4 implements Runnable {
        final /* synthetic */ VersionSafeCallbacks.RequestFinishedInfoListener val$listener;
        final /* synthetic */ RequestFinishedInfo val$requestInfo;

        public AnonymousClass4(VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener, RequestFinishedInfo requestFinishedInfo) {
            requestFinishedInfoListener = requestFinishedInfoListener;
            requestFinishedInfo = requestFinishedInfo;
        }

        @Override // java.lang.Runnable
        public void run() {
            requestFinishedInfoListener.onRequestFinished(requestFinishedInfo);
        }
    }

    public interface Natives {
        void addPkp(long j16, String str, byte[][] bArr, boolean z16, long j17);

        void addQuicHint(long j16, String str, int i16, int i17);

        @NativeClassQualifiedName("CronetContextAdapter")
        void configureNetworkQualityEstimatorForTesting(long j16, CronetUrlRequestContext cronetUrlRequestContext, boolean z16, boolean z17, boolean z18);

        long createRequestContextAdapter(long j16);

        long createRequestContextConfig(byte[] bArr);

        @NativeClassQualifiedName("CronetContextAdapter")
        void destroy(long j16, CronetUrlRequestContext cronetUrlRequestContext);

        @NativeClassQualifiedName("CronetContextAdapter")
        boolean getEnableTelemetry(long j16, CronetUrlRequestContext cronetUrlRequestContext);

        byte[] getHistogramDeltas();

        @NativeClassQualifiedName("CronetContextAdapter")
        void initRequestContextOnInitThread(long j16, CronetUrlRequestContext cronetUrlRequestContext);

        @NativeClassQualifiedName("CronetContextAdapter")
        void provideRTTObservations(long j16, CronetUrlRequestContext cronetUrlRequestContext, boolean z16);

        @NativeClassQualifiedName("CronetContextAdapter")
        void provideThroughputObservations(long j16, CronetUrlRequestContext cronetUrlRequestContext, boolean z16);

        @NativeClassQualifiedName("CronetContextAdapter")
        void startNetLogToDisk(long j16, CronetUrlRequestContext cronetUrlRequestContext, String str, boolean z16, int i16);

        @NativeClassQualifiedName("CronetContextAdapter")
        boolean startNetLogToFile(long j16, CronetUrlRequestContext cronetUrlRequestContext, String str, boolean z16);

        @NativeClassQualifiedName("CronetContextAdapter")
        void stopNetLog(long j16, CronetUrlRequestContext cronetUrlRequestContext);
    }

    public CronetUrlRequestContext(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        boolean enableTelemetry;
        Object obj = new Object();
        this.mLock = obj;
        this.mInitCompleted = new ConditionVariable(false);
        this.mRunningRequestCount = new AtomicInteger(0);
        this.mActiveRequestCount = new AtomicInteger(0);
        this.mNetworkQualityLock = new Object();
        this.mFinishedListenerLock = new Object();
        this.mEffectiveConnectionType = 0;
        this.mHttpRttMs = -1;
        this.mTransportRttMs = -1;
        this.mDownstreamThroughputKbps = -1;
        ObserverList<VersionSafeCallbacks.NetworkQualityRttListenerWrapper> observerList = new ObserverList<>();
        this.mRttListenerList = observerList;
        ObserverList<VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper> observerList2 = new ObserverList<>();
        this.mThroughputListenerList = observerList2;
        this.mFinishedListenerMap = new HashMap();
        this.mStopNetLogCompleted = new ConditionVariable();
        this.mNetworkHandle = -1L;
        this.mCronetEngineId = hashCode();
        observerList.disableThreadAsserts();
        observerList2.disableThreadAsserts();
        this.mNetworkQualityEstimatorEnabled = cronetEngineBuilderImpl.networkQualityEstimatorEnabled();
        CronetLibraryLoader.ensureInitialized(cronetEngineBuilderImpl.getContext(), cronetEngineBuilderImpl);
        if (cronetEngineBuilderImpl.httpCacheMode() == 1) {
            String strStoragePath = cronetEngineBuilderImpl.storagePath();
            this.mInUseStoragePath = strStoragePath;
            HashSet<String> hashSet = sInUseStoragePaths;
            synchronized (hashSet) {
                if (!hashSet.add(strStoragePath)) {
                    throw new IllegalStateException("Disk cache storage path already in use");
                }
            }
        } else {
            this.mInUseStoragePath = null;
        }
        synchronized (obj) {
            long jCreateRequestContextAdapter = CronetUrlRequestContextJni.get().createRequestContextAdapter(createNativeUrlRequestContextConfig(cronetEngineBuilderImpl));
            this.mUrlRequestContextAdapter = jCreateRequestContextAdapter;
            if (jCreateRequestContextAdapter == 0) {
                throw new NullPointerException("Context Adapter creation failed.");
            }
            enableTelemetry = CronetUrlRequestContextJni.get().getEnableTelemetry(this.mUrlRequestContextAdapter, this);
            this.mEnableTelemetry = enableTelemetry;
        }
        if (enableTelemetry) {
            this.mLogger = CronetLoggerFactory.createLogger(cronetEngineBuilderImpl.getContext(), getCronetSource());
        } else {
            this.mLogger = CronetLoggerFactory.createNoOpLogger();
        }
        try {
            this.mLogger.logCronetEngineCreation(getCronetEngineId(), new CronetLogger.CronetEngineBuilderInfo(cronetEngineBuilderImpl), buildCronetVersion(), getCronetSource());
        } catch (RuntimeException e16) {
            Log.e(LOG_TAG, "Error while trying to log CronetEngine creation: ", (Throwable) e16);
        }
        CronetLibraryLoader.postToInitThread(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequestContext.1
            public AnonymousClass1() {
            }

            @Override // java.lang.Runnable
            public void run() throws IOException {
                CronetLibraryLoader.ensureInitializedOnInitThread();
                synchronized (CronetUrlRequestContext.this.mLock) {
                    CronetUrlRequestContextJni.get().initRequestContextOnInitThread(CronetUrlRequestContext.this.mUrlRequestContextAdapter, CronetUrlRequestContext.this);
                }
            }
        });
    }

    private CronetLogger.CronetVersion buildCronetVersion() {
        return new CronetLogger.CronetVersion(getVersionString().split("/")[1].split("@")[0]);
    }

    private void checkHaveAdapter() {
        if (!haveRequestContextAdapter()) {
            throw new IllegalStateException("Engine is shut down.");
        }
    }

    private static int convertConnectionTypeToApiValue(int i16) {
        if (i16 == 0) {
            return 0;
        }
        int i17 = 1;
        if (i16 != 1) {
            i17 = 2;
            if (i16 != 2) {
                i17 = 3;
                if (i16 != 3) {
                    i17 = 4;
                    if (i16 != 4) {
                        if (i16 == 5) {
                            return 5;
                        }
                        throw new RuntimeException("Internal Error: Illegal EffectiveConnectionType value " + i16);
                    }
                }
            }
        }
        return i17;
    }

    public static long createNativeUrlRequestContextConfig(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        long jCreateRequestContextConfig = CronetUrlRequestContextJni.get().createRequestContextConfig(createRequestContextConfigOptions(cronetEngineBuilderImpl).toByteArray());
        if (jCreateRequestContextConfig == 0) {
            throw new IllegalArgumentException("Experimental options parsing failed.");
        }
        for (CronetEngineBuilderImpl.QuicHint quicHint : cronetEngineBuilderImpl.quicHints()) {
            CronetUrlRequestContextJni.get().addQuicHint(jCreateRequestContextConfig, quicHint.mHost, quicHint.mPort, quicHint.mAlternatePort);
        }
        for (CronetEngineBuilderImpl.Pkp pkp : cronetEngineBuilderImpl.publicKeyPins()) {
            CronetUrlRequestContextJni.get().addPkp(jCreateRequestContextConfig, pkp.mHost, pkp.mHashes, pkp.mIncludeSubdomains, pkp.mExpirationDate.getTime());
        }
        return jCreateRequestContextConfig;
    }

    private static RequestContextConfigOptions createRequestContextConfigOptions(CronetEngineBuilderImpl cronetEngineBuilderImpl) {
        RequestContextConfigOptions.Builder networkThreadPriority = RequestContextConfigOptions.newBuilder().setQuicEnabled(cronetEngineBuilderImpl.quicEnabled()).setHttp2Enabled(cronetEngineBuilderImpl.http2Enabled()).setBrotliEnabled(cronetEngineBuilderImpl.brotliEnabled()).setDisableCache(cronetEngineBuilderImpl.cacheDisabled()).setHttpCacheMode(cronetEngineBuilderImpl.httpCacheMode()).setHttpCacheMaxSize(cronetEngineBuilderImpl.httpCacheMaxSize()).setMockCertVerifier(cronetEngineBuilderImpl.mockCertVerifier()).setEnableNetworkQualityEstimator(cronetEngineBuilderImpl.networkQualityEstimatorEnabled()).setBypassPublicKeyPinningForLocalTrustAnchors(cronetEngineBuilderImpl.publicKeyPinningBypassForLocalTrustAnchorsEnabled()).setNetworkThreadPriority(cronetEngineBuilderImpl.threadPriority(10));
        if (cronetEngineBuilderImpl.getUserAgent() != null) {
            networkThreadPriority.setUserAgent(cronetEngineBuilderImpl.getUserAgent());
        }
        if (cronetEngineBuilderImpl.storagePath() != null) {
            networkThreadPriority.setStoragePath(cronetEngineBuilderImpl.storagePath());
        }
        if (cronetEngineBuilderImpl.getDefaultQuicUserAgentId() != null) {
            networkThreadPriority.setQuicDefaultUserAgentId(cronetEngineBuilderImpl.getDefaultQuicUserAgentId());
        }
        if (cronetEngineBuilderImpl.experimentalOptions() != null) {
            networkThreadPriority.setExperimentalOptions(cronetEngineBuilderImpl.experimentalOptions());
        }
        return (RequestContextConfigOptions) networkThreadPriority.build();
    }

    public static CronetLogger.CronetSource getCronetSource() {
        ClassLoader classLoader = CronetUrlRequest.class.getClassLoader();
        return classLoader.toString().startsWith("java.lang.BootClassLoader") ? CronetLogger.CronetSource.CRONET_SOURCE_PLATFORM : CronetEngine.class.getClassLoader().equals(classLoader) ? CronetLogger.CronetSource.CRONET_SOURCE_STATICALLY_LINKED : CronetLogger.CronetSource.CRONET_SOURCE_PLAY_SERVICES;
    }

    private boolean haveRequestContextAdapter() {
        return this.mUrlRequestContextAdapter != 0;
    }

    private void initNetworkThread() {
        this.mNetworkThread = Thread.currentThread();
        this.mInitCompleted.open();
        Thread.currentThread().setName("ChromiumNet");
    }

    public static /* synthetic */ void lambda$postObservationTaskToExecutor$0(Runnable runnable, RefCountDelegate refCountDelegate) {
        try {
            try {
                runnable.run();
                if (refCountDelegate == null) {
                    return;
                }
            } catch (Exception e16) {
                Log.e(LOG_TAG, "Exception thrown from observation task", (Throwable) e16);
                if (refCountDelegate == null) {
                    return;
                }
            }
            refCountDelegate.decrement();
        } catch (Throwable th6) {
            if (refCountDelegate != null) {
                refCountDelegate.decrement();
            }
            throw th6;
        }
    }

    private void onEffectiveConnectionTypeChanged(int i16) {
        synchronized (this.mNetworkQualityLock) {
            this.mEffectiveConnectionType = i16;
        }
    }

    private void onRTTOrThroughputEstimatesComputed(int i16, int i17, int i18) {
        synchronized (this.mNetworkQualityLock) {
            this.mHttpRttMs = i16;
            this.mTransportRttMs = i17;
            this.mDownstreamThroughputKbps = i18;
        }
    }

    private void onRttObservation(int i16, long j16, int i17) {
        synchronized (this.mNetworkQualityLock) {
            Iterator<VersionSafeCallbacks.NetworkQualityRttListenerWrapper> it = this.mRttListenerList.iterator();
            while (it.hasNext()) {
                VersionSafeCallbacks.NetworkQualityRttListenerWrapper next = it.next();
                postObservationTaskToExecutor(next.getExecutor(), new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequestContext.2
                    final /* synthetic */ VersionSafeCallbacks.NetworkQualityRttListenerWrapper val$listener;
                    final /* synthetic */ int val$rttMs;
                    final /* synthetic */ int val$source;
                    final /* synthetic */ long val$whenMs;

                    public AnonymousClass2(VersionSafeCallbacks.NetworkQualityRttListenerWrapper next2, int i162, long j162, int i172) {
                        networkQualityRttListenerWrapper = next2;
                        i = i162;
                        j = j162;
                        i = i172;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        networkQualityRttListenerWrapper.onRttObservation(i, j, i);
                    }
                });
            }
        }
    }

    private void onThroughputObservation(int i16, long j16, int i17) {
        synchronized (this.mNetworkQualityLock) {
            Iterator<VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper> it = this.mThroughputListenerList.iterator();
            while (it.hasNext()) {
                VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper next = it.next();
                postObservationTaskToExecutor(next.getExecutor(), new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequestContext.3
                    final /* synthetic */ VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper val$listener;
                    final /* synthetic */ int val$source;
                    final /* synthetic */ int val$throughputKbps;
                    final /* synthetic */ long val$whenMs;

                    public AnonymousClass3(VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper next2, int i162, long j162, int i172) {
                        networkQualityThroughputListenerWrapper = next2;
                        i = i162;
                        j = j162;
                        i = i172;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        networkQualityThroughputListenerWrapper.onThroughputObservation(i, j, i);
                    }
                });
            }
        }
    }

    private static void postObservationTaskToExecutor(Executor executor, final Runnable runnable, final RefCountDelegate refCountDelegate) {
        if (refCountDelegate != null) {
            refCountDelegate.increment();
        }
        try {
            executor.execute(new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequestContext$$a
                @Override // java.lang.Runnable
                public final void run() {
                    CronetUrlRequestContext.lambda$postObservationTaskToExecutor$0(runnable, refCountDelegate);
                }
            });
        } catch (RejectedExecutionException e16) {
            if (refCountDelegate != null) {
                refCountDelegate.decrement();
            }
            Log.e(LOG_TAG, "Exception posting task to executor", (Throwable) e16);
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void addRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        synchronized (this.mFinishedListenerLock) {
            this.mFinishedListenerMap.put(listener, new VersionSafeCallbacks.RequestFinishedInfoListener(listener));
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void addRttListener(NetworkQualityRttListener networkQualityRttListener) {
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            if (this.mRttListenerList.isEmpty()) {
                synchronized (this.mLock) {
                    checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideRTTObservations(this.mUrlRequestContextAdapter, this, true);
                }
            }
            this.mRttListenerList.addObserver(new VersionSafeCallbacks.NetworkQualityRttListenerWrapper(networkQualityRttListener));
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void addThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener) {
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            if (this.mThroughputListenerList.isEmpty()) {
                synchronized (this.mLock) {
                    checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideThroughputObservations(this.mUrlRequestContextAdapter, this, true);
                }
            }
            this.mThroughputListenerList.addObserver(new VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper(networkQualityThroughputListener));
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void bindToNetwork(long j16) {
        this.mNetworkHandle = j16;
    }

    @Override // org.chromium.net.CronetEngine
    public void configureNetworkQualityEstimatorForTesting(boolean z16, boolean z17, boolean z18) {
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mLock) {
            checkHaveAdapter();
            CronetUrlRequestContextJni.get().configureNetworkQualityEstimatorForTesting(this.mUrlRequestContextAdapter, this, z16, z17, z18);
        }
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public ExperimentalBidirectionalStream createBidirectionalStream(String str, BidirectionalStream.Callback callback, Executor executor, String str2, List<Map.Entry<String, String>> list, int i16, boolean z16, Collection<Object> collection, boolean z17, int i17, boolean z18, int i18, long j16) throws Throwable {
        long j17 = j16 == -1 ? this.mNetworkHandle : j16;
        synchronized (this.mLock) {
            try {
                try {
                    checkHaveAdapter();
                    return new CronetBidirectionalStream(this, str, i16, callback, executor, str2, list, z16, collection, z17, i17, z18, i18, j17);
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    @Override // org.chromium.net.impl.CronetEngineBase
    public UrlRequestBase createRequest(String str, UrlRequest.Callback callback, Executor executor, int i16, Collection<Object> collection, boolean z16, boolean z17, boolean z18, boolean z19, int i17, boolean z26, int i18, RequestFinishedInfo.Listener listener, int i19, long j16) throws Throwable {
        long j17 = j16 == -1 ? this.mNetworkHandle : j16;
        synchronized (this.mLock) {
            try {
                try {
                    checkHaveAdapter();
                    return new CronetUrlRequest(this, str, i16, callback, executor, collection, z16, z17, z18, z19, i17, z26, i18, listener, i19, j17);
                } catch (Throwable th6) {
                    th = th6;
                    throw th;
                }
            } catch (Throwable th7) {
                th = th7;
                throw th;
            }
        }
    }

    @Override // org.chromium.net.CronetEngine
    public URLStreamHandlerFactory createURLStreamHandlerFactory() {
        return new CronetURLStreamHandlerFactory(this);
    }

    @Override // org.chromium.net.CronetEngine
    public int getActiveRequestCount() {
        return this.mActiveRequestCount.get();
    }

    public int getCronetEngineId() {
        return this.mCronetEngineId;
    }

    public CronetLogger getCronetLogger() {
        return this.mLogger;
    }

    @Override // org.chromium.net.CronetEngine
    public int getDownstreamThroughputKbps() {
        int i16;
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            i16 = this.mDownstreamThroughputKbps;
            if (i16 == -1) {
                i16 = -1;
            }
        }
        return i16;
    }

    @Override // org.chromium.net.CronetEngine
    public int getEffectiveConnectionType() {
        int iConvertConnectionTypeToApiValue;
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            iConvertConnectionTypeToApiValue = convertConnectionTypeToApiValue(this.mEffectiveConnectionType);
        }
        return iConvertConnectionTypeToApiValue;
    }

    public boolean getEnableTelemetryForTesting() {
        return this.mEnableTelemetry;
    }

    @Override // org.chromium.net.CronetEngine
    public byte[] getGlobalMetricsDeltas() {
        return CronetUrlRequestContextJni.get().getHistogramDeltas();
    }

    @Override // org.chromium.net.CronetEngine
    public int getHttpRttMs() {
        int i16;
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            i16 = this.mHttpRttMs;
            if (i16 == -1) {
                i16 = -1;
            }
        }
        return i16;
    }

    @Override // org.chromium.net.CronetEngine
    public int getTransportRttMs() {
        int i16;
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            i16 = this.mTransportRttMs;
            if (i16 == -1) {
                i16 = -1;
            }
        }
        return i16;
    }

    public long getUrlRequestContextAdapter() {
        long j16;
        synchronized (this.mLock) {
            checkHaveAdapter();
            j16 = this.mUrlRequestContextAdapter;
        }
        return j16;
    }

    @Override // org.chromium.net.CronetEngine
    public String getVersionString() {
        return "Cronet/" + ImplVersion.getCronetVersionWithLastChange();
    }

    public boolean hasRequestFinishedListener() {
        boolean z16;
        synchronized (this.mFinishedListenerLock) {
            z16 = !this.mFinishedListenerMap.isEmpty();
        }
        return z16;
    }

    public boolean isNetworkThread(Thread thread) {
        return thread == this.mNetworkThread;
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public /* bridge */ /* synthetic */ UrlRequest.Builder newUrlRequestBuilder(String str, UrlRequest.Callback callback, Executor executor) {
        return super.newUrlRequestBuilder(str, callback, executor);
    }

    public void onRequestDestroyed() {
        this.mRunningRequestCount.decrementAndGet();
    }

    public void onRequestFinished() {
        this.mActiveRequestCount.decrementAndGet();
    }

    public void onRequestStarted() {
        this.mActiveRequestCount.incrementAndGet();
        this.mRunningRequestCount.incrementAndGet();
    }

    @Override // org.chromium.net.CronetEngine
    public URLConnection openConnection(URL url) {
        return openConnection(url, Proxy.NO_PROXY);
    }

    @Override // org.chromium.net.CronetEngine
    public void removeRequestFinishedListener(RequestFinishedInfo.Listener listener) {
        synchronized (this.mFinishedListenerLock) {
            this.mFinishedListenerMap.remove(listener);
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void removeRttListener(NetworkQualityRttListener networkQualityRttListener) {
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            if (this.mRttListenerList.removeObserver(new VersionSafeCallbacks.NetworkQualityRttListenerWrapper(networkQualityRttListener)) && this.mRttListenerList.isEmpty()) {
                synchronized (this.mLock) {
                    checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideRTTObservations(this.mUrlRequestContextAdapter, this, false);
                }
            }
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void removeThroughputListener(NetworkQualityThroughputListener networkQualityThroughputListener) {
        if (!this.mNetworkQualityEstimatorEnabled) {
            throw new IllegalStateException("Network quality estimator must be enabled");
        }
        synchronized (this.mNetworkQualityLock) {
            if (this.mThroughputListenerList.removeObserver(new VersionSafeCallbacks.NetworkQualityThroughputListenerWrapper(networkQualityThroughputListener)) && this.mThroughputListenerList.isEmpty()) {
                synchronized (this.mLock) {
                    checkHaveAdapter();
                    CronetUrlRequestContextJni.get().provideThroughputObservations(this.mUrlRequestContextAdapter, this, false);
                }
            }
        }
    }

    public void reportRequestFinished(RequestFinishedInfo requestFinishedInfo, RefCountDelegate refCountDelegate) {
        synchronized (this.mFinishedListenerLock) {
            if (this.mFinishedListenerMap.isEmpty()) {
                return;
            }
            Iterator it = new ArrayList(this.mFinishedListenerMap.values()).iterator();
            while (it.hasNext()) {
                VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener = (VersionSafeCallbacks.RequestFinishedInfoListener) it.next();
                postObservationTaskToExecutor(requestFinishedInfoListener.getExecutor(), new Runnable() { // from class: org.chromium.net.impl.CronetUrlRequestContext.4
                    final /* synthetic */ VersionSafeCallbacks.RequestFinishedInfoListener val$listener;
                    final /* synthetic */ RequestFinishedInfo val$requestInfo;

                    public AnonymousClass4(VersionSafeCallbacks.RequestFinishedInfoListener requestFinishedInfoListener2, RequestFinishedInfo requestFinishedInfo2) {
                        requestFinishedInfoListener = requestFinishedInfoListener2;
                        requestFinishedInfo = requestFinishedInfo2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        requestFinishedInfoListener.onRequestFinished(requestFinishedInfo);
                    }
                }, refCountDelegate);
            }
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void shutdown() {
        if (this.mInUseStoragePath != null) {
            HashSet<String> hashSet = sInUseStoragePaths;
            synchronized (hashSet) {
                hashSet.remove(this.mInUseStoragePath);
            }
        }
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mRunningRequestCount.get() != 0) {
                throw new IllegalStateException("Cannot shutdown with running requests.");
            }
            if (Thread.currentThread() == this.mNetworkThread) {
                throw new IllegalThreadStateException("Cannot shutdown from network thread.");
            }
        }
        this.mInitCompleted.block();
        stopNetLog();
        synchronized (this.mLock) {
            if (haveRequestContextAdapter()) {
                CronetUrlRequestContextJni.get().destroy(this.mUrlRequestContextAdapter, this);
                this.mUrlRequestContextAdapter = 0L;
            }
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void startNetLogToDisk(String str, boolean z16, int i16) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mIsLogging) {
                return;
            }
            CronetUrlRequestContextJni.get().startNetLogToDisk(this.mUrlRequestContextAdapter, this, str, z16, i16);
            this.mIsLogging = true;
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void startNetLogToFile(String str, boolean z16) {
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mIsLogging) {
                return;
            }
            if (!CronetUrlRequestContextJni.get().startNetLogToFile(this.mUrlRequestContextAdapter, this, str, z16)) {
                throw new RuntimeException("Unable to start NetLog");
            }
            this.mIsLogging = true;
        }
    }

    @Override // org.chromium.net.CronetEngine
    public void stopNetLog() {
        synchronized (this.mLock) {
            checkHaveAdapter();
            if (this.mIsLogging && !this.mIsStoppingNetLog) {
                CronetUrlRequestContextJni.get().stopNetLog(this.mUrlRequestContextAdapter, this);
                this.mIsStoppingNetLog = true;
                this.mStopNetLogCompleted.block();
                this.mStopNetLogCompleted.close();
                synchronized (this.mLock) {
                    this.mIsStoppingNetLog = false;
                    this.mIsLogging = false;
                }
            }
        }
    }

    public void stopNetLogCompleted() {
        this.mStopNetLogCompleted.open();
    }

    @Override // org.chromium.net.impl.CronetEngineBase, org.chromium.net.ExperimentalCronetEngine, org.chromium.net.CronetEngine
    public ExperimentalBidirectionalStream.Builder newBidirectionalStreamBuilder(String str, BidirectionalStream.Callback callback, Executor executor) {
        return new BidirectionalStreamBuilderImpl(str, callback, executor, this);
    }

    @Override // org.chromium.net.ExperimentalCronetEngine
    public URLConnection openConnection(URL url, Proxy proxy) {
        if (proxy.type() != Proxy.Type.DIRECT) {
            throw new UnsupportedOperationException();
        }
        String protocol = url.getProtocol();
        if ("http".equals(protocol) || "https".equals(protocol)) {
            return new CronetHttpURLConnection(url, this);
        }
        throw new UnsupportedOperationException("Unexpected protocol:" + protocol);
    }

    private static void postObservationTaskToExecutor(Executor executor, Runnable runnable) {
        postObservationTaskToExecutor(executor, runnable, null);
    }
}
