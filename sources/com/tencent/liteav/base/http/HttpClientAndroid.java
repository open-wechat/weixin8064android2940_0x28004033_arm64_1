package com.tencent.liteav.base.http;

import android.net.ConnectivityManager;
import android.net.Network;
import android.net.NetworkRequest;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.ilink.auth.FaceExtVerifyType;
import com.tencent.liteav.base.ContextUtils;
import com.tencent.liteav.base.Log;
import com.tencent.liteav.base.annotations.JNINamespace;
import com.tencent.liteav.base.system.LiteavSystemInfo;
import com.tencent.liteav.base.util.HttpDnsUtil;
import com.tencent.liteav.base.util.LiteavLog;
import com.tencent.thumbplayer.tplayer.plugins.ITPEventID;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.EOFException;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Authenticator;
import java.net.ConnectException;
import java.net.HttpURLConnection;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.PasswordAuthentication;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.URL;
import java.net.UnknownHostException;
import java.nio.ByteBuffer;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLException;

@JNINamespace("liteav")
/* loaded from: classes14.dex */
public class HttpClientAndroid {
    private static final int ERROR_CODE_INVALID_REQUEST = 0;
    private static final String HTTPS_PREFIX = "https://";
    private static final String HTTP_PREFIX = "http://";
    private static final String METHOD_GET = "GET";
    private static final String METHOD_POST = "POST";
    private static final String METHOD_PUT = "PUT";
    private static final int READ_STREAM_SIZE = 1388;
    private static final int REDIRECT_REQUEST_MAX = 3;
    private static final String TAG = "HttpClientAndroid";
    private static final Object mLock = new Object();
    private HttpURLConnection mConnection;
    private b mHttpConfig;
    private final Handler mHttpHandler;
    private String mLastRequestURL;
    private long mNativeHttpClientAndroidJni;
    private final ConcurrentHashMap<Long, e> mRunningRequestMap = new ConcurrentHashMap<>();
    private final Object mLocker = new Object();
    private volatile c mInternalState = c.NONE;
    private long mTotalReadBytes = 0;
    private long mStartReadTime = 0;
    byte[] mReadDataBytes = new byte[READ_STREAM_SIZE];
    private boolean mPausedRepeatDownloading = false;
    private d mReallyNetworkChannel = d.DEFAULT;
    private ConnectivityManager.NetworkCallback mNetworkCallback = null;
    private h mRepeatDownloadingStatusCode = h.kUnknownError;

    public static class a extends Authenticator {

        /* renamed from: a, reason: collision with root package name */
        String f27839a;

        /* renamed from: b, reason: collision with root package name */
        String f27840b;

        public a(String str, String str2) {
            this.f27839a = str;
            this.f27840b = str2;
        }

        @Override // java.net.Authenticator
        public final PasswordAuthentication getPasswordAuthentication() {
            return new PasswordAuthentication(this.f27839a, this.f27840b.toCharArray());
        }
    }

    public static class b {

        /* renamed from: a, reason: collision with root package name */
        int f27841a;

        /* renamed from: b, reason: collision with root package name */
        int f27842b;

        /* renamed from: c, reason: collision with root package name */
        int f27843c;

        /* renamed from: d, reason: collision with root package name */
        boolean f27844d;

        /* renamed from: e, reason: collision with root package name */
        int f27845e;

        /* renamed from: f, reason: collision with root package name */
        int f27846f;

        /* renamed from: g, reason: collision with root package name */
        String f27847g;

        /* renamed from: h, reason: collision with root package name */
        String f27848h;

        /* renamed from: i, reason: collision with root package name */
        String f27849i;

        /* renamed from: j, reason: collision with root package name */
        d f27850j;

        public b(int i16, int i17, int i18, boolean z16, int i19, int i26, String str, String str2, String str3, d dVar) {
            this.f27841a = i16;
            this.f27842b = i17;
            this.f27843c = i18;
            this.f27844d = z16;
            this.f27845e = i19;
            this.f27846f = i26;
            this.f27847g = str;
            this.f27848h = str2;
            this.f27849i = str3;
            this.f27850j = dVar;
        }
    }

    public enum c {
        NONE,
        RUNNING_REPEAT,
        RUNNING_ONCE
    }

    public enum d {
        DEFAULT(0),
        WIFI(1),
        CELLULAR(2);

        int nativeValue;

        d(int i16) {
            this.nativeValue = i16;
        }

        public static d a(int i16) {
            for (d dVar : values()) {
                if (dVar.nativeValue == i16) {
                    return dVar;
                }
            }
            LiteavLog.i(HttpClientAndroid.TAG, "Invalid value:".concat(String.valueOf(i16)));
            return DEFAULT;
        }
    }

    public static class e {

        /* renamed from: a, reason: collision with root package name */
        long f27859a;

        /* renamed from: b, reason: collision with root package name */
        String f27860b;

        /* renamed from: c, reason: collision with root package name */
        String f27861c;

        /* renamed from: d, reason: collision with root package name */
        byte[] f27862d;

        /* renamed from: e, reason: collision with root package name */
        Map<String, String> f27863e;

        /* renamed from: f, reason: collision with root package name */
        int f27864f;

        /* renamed from: g, reason: collision with root package name */
        String f27865g;

        /* renamed from: h, reason: collision with root package name */
        boolean f27866h;

        /* renamed from: i, reason: collision with root package name */
        String f27867i;

        /* renamed from: j, reason: collision with root package name */
        byte[] f27868j;

        /* renamed from: k, reason: collision with root package name */
        byte[] f27869k;

        public e(String str, String str2, byte[] bArr, Map<String, String> map, boolean z16) {
            this(str, str2, bArr, map, z16, "", null, null);
        }

        public final boolean a() {
            if (TextUtils.isEmpty(this.f27860b)) {
                return false;
            }
            return this.f27860b.startsWith(HttpClientAndroid.HTTP_PREFIX) || this.f27860b.startsWith(HttpClientAndroid.HTTPS_PREFIX);
        }

        public final boolean b() {
            byte[] bArr = this.f27862d;
            return bArr != null && bArr.length > 0;
        }

        public final boolean c() {
            return HttpClientAndroid.METHOD_POST.equals(d()) || HttpClientAndroid.METHOD_PUT.equals(d());
        }

        public final String d() {
            return TextUtils.isEmpty(this.f27861c) ? "" : HttpClientAndroid.METHOD_POST.equalsIgnoreCase(this.f27861c) ? HttpClientAndroid.METHOD_POST : HttpClientAndroid.METHOD_GET.equalsIgnoreCase(this.f27861c) ? HttpClientAndroid.METHOD_GET : HttpClientAndroid.METHOD_PUT.equalsIgnoreCase(this.f27861c) ? HttpClientAndroid.METHOD_PUT : "";
        }

        public final String toString() {
            StringBuilder sb6 = new StringBuilder("Request{requestId=");
            sb6.append(this.f27859a);
            sb6.append(", url='");
            sb6.append(this.f27860b);
            sb6.append("', method='");
            sb6.append(this.f27861c);
            sb6.append("', body.size=");
            sb6.append(b() ? this.f27862d.length : 0);
            sb6.append(", headers=");
            sb6.append(this.f27863e);
            sb6.append(", autoRedirect=");
            sb6.append(this.f27866h);
            sb6.append('}');
            return sb6.toString();
        }

        public e(String str, String str2, byte[] bArr, Map<String, String> map, boolean z16, String str3, byte[] bArr2, byte[] bArr3) {
            this.f27860b = str;
            this.f27861c = str2;
            this.f27862d = bArr;
            this.f27863e = map;
            this.f27864f = 0;
            this.f27865g = "";
            this.f27866h = z16;
            this.f27867i = str3;
            this.f27868j = bArr2;
            this.f27869k = bArr3;
        }
    }

    public static class f {

        /* renamed from: c, reason: collision with root package name */
        ByteBuffer f27872c;

        /* renamed from: a, reason: collision with root package name */
        h f27870a = h.kUnknownError;

        /* renamed from: b, reason: collision with root package name */
        String f27871b = "";

        /* renamed from: d, reason: collision with root package name */
        int f27873d = 0;

        /* renamed from: e, reason: collision with root package name */
        String f27874e = "";

        /* renamed from: f, reason: collision with root package name */
        Map<String, String> f27875f = null;

        /* renamed from: g, reason: collision with root package name */
        int f27876g = 0;

        /* renamed from: h, reason: collision with root package name */
        int f27877h = 0;

        /* renamed from: i, reason: collision with root package name */
        String f27878i = "";
    }

    public enum g {
        CONNECTED(0),
        DISCONNECTED(1),
        FINISHED(2);

        int nativeValue;

        g(int i16) {
            this.nativeValue = i16;
        }
    }

    public enum h {
        kHTTP200OK(200),
        kHTTP204NoContent(204),
        kHTTP206PartialContent(206),
        kHTTP301MovedPermanently(301),
        kHTTP302Found(302),
        kHTTP303SeeOther(303),
        kHTTP304NotModified(304),
        kHTTP307TemporaryRedirect(ITPEventID.RICH_MEDIA_SYNCHRONIZER_RELEASE),
        kHTTP308PermanentRedirect(ITPEventID.RICH_MEDIA_SYNCHRONIZER_ON_ERROR),
        kHTTP403Forbidden(403),
        kHTTP404NotFound(404),
        kHTTP405MethodNotAllowed(405),
        kHTTP503ServiceUnavailable(503),
        kSystemFileOpenFailed(1001),
        kSystemFileWriteFailed(1002),
        kSystemUnknownHost(1003),
        kSystemConnectHostFailed(1004),
        kSystemCreateSocketFailed(1005),
        kSystemNetworkDisabled(1006),
        kSystemConnectTimeout(1007),
        kSystemConnectRefused(1008),
        kSystemProtocolError(1009),
        kSystemSSLError(1010),
        kUnknownError(FaceExtVerifyType.kFaceExtVerifyType_WxPay_End_VALUE);

        final int nativeValue;

        h(int i16) {
            this.nativeValue = i16;
        }
    }

    public HttpClientAndroid(int i16, int i17, int i18, boolean z16, int i19, int i26, String str, String str2, String str3, int i27, long j16) {
        this.mHttpConfig = new b(i16, i17, i18, z16, i19, i26, str, str2, str3, d.a(i27));
        this.mNativeHttpClientAndroidJni = j16;
        HandlerThread handlerThread = new HandlerThread("HttpClient_" + hashCode());
        handlerThread.start();
        LiteavLog.i(TAG, "Create http client(" + hashCode() + "). [ThreadName:" + handlerThread.getName() + "][ThreadId:" + handlerThread.getId() + "]");
        this.mHttpHandler = new Handler(handlerThread.getLooper());
    }

    private boolean checkNativeValid() {
        boolean z16;
        synchronized (this.mLocker) {
            z16 = this.mNativeHttpClientAndroidJni != -1;
        }
        return z16;
    }

    private boolean checkRequestValid(long j16) {
        return this.mRunningRequestMap.containsKey(Long.valueOf(j16));
    }

    private void closeConnectionSafely(HttpURLConnection httpURLConnection) {
        if (this.mNetworkCallback != null && LiteavSystemInfo.getSystemOSVersionInt() >= 23) {
            try {
                try {
                    ((ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity")).unregisterNetworkCallback(this.mNetworkCallback);
                } catch (Exception e16) {
                    LiteavLog.w(TAG, "(" + hashCode() + ")" + Log.getStackTraceString(e16));
                }
            } finally {
                this.mNetworkCallback = null;
            }
        }
        if (httpURLConnection != null) {
            try {
                try {
                    closeIO(httpURLConnection.getInputStream());
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused) {
                    }
                } catch (Exception unused2) {
                    httpURLConnection.disconnect();
                } catch (Throwable th6) {
                    try {
                        httpURLConnection.disconnect();
                    } catch (Exception unused3) {
                    }
                    throw th6;
                }
            } catch (Exception unused4) {
            }
        }
    }

    private void closeIO(Closeable closeable) throws IOException {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (Exception unused) {
            }
        }
    }

    private HttpURLConnection createConnection(e eVar) throws ProtocolException, InterruptedException {
        Proxy proxy;
        HttpURLConnection httpURLConnectionCreateConnection;
        String strReplace = eVar.f27860b.replace(" ", "%20");
        URL url = new URL(strReplace);
        if (TextUtils.isEmpty(this.mHttpConfig.f27847g) || this.mHttpConfig.f27846f <= 0) {
            proxy = ("127.0.0.1".equals(url.getHost()) || "localhost".equals(url.getHost())) ? Proxy.NO_PROXY : null;
        } else {
            Proxy.Type type = Proxy.Type.SOCKS;
            b bVar = this.mHttpConfig;
            proxy = new Proxy(type, new InetSocketAddress(bVar.f27847g, bVar.f27846f));
            b bVar2 = this.mHttpConfig;
            Authenticator.setDefault(new a(bVar2.f27848h, bVar2.f27849i));
        }
        if (proxy != null) {
            httpURLConnectionCreateConnection = createConnection(url, proxy);
        } else if (HttpDnsUtil.verifyCustomHttpDNS(url.getHost())) {
            try {
                String strConvertHttpDNSURL = HttpDnsUtil.convertHttpDNSURL(strReplace, url.getHost());
                if (TextUtils.isEmpty(strConvertHttpDNSURL)) {
                    httpURLConnectionCreateConnection = createConnection(new URL(strReplace), null);
                } else {
                    httpURLConnectionCreateConnection = createConnection(new URL(strConvertHttpDNSURL), null);
                    httpURLConnectionCreateConnection.setRequestProperty("Host", url.getHost());
                    HttpDnsUtil.applySniForHttpsConnection(httpURLConnectionCreateConnection, url.getHost());
                }
            } catch (Exception e16) {
                LiteavLog.w(TAG, "(" + hashCode() + ")createConnectionUseCustomHttpDNS failed. error: " + Log.getStackTraceString(e16));
            }
        } else {
            httpURLConnectionCreateConnection = createConnection(url, null);
        }
        httpURLConnectionCreateConnection.setInstanceFollowRedirects(false);
        httpURLConnectionCreateConnection.setConnectTimeout(this.mHttpConfig.f27841a);
        httpURLConnectionCreateConnection.setReadTimeout(this.mHttpConfig.f27842b);
        httpURLConnectionCreateConnection.setRequestProperty("Accept-Encoding", "identity");
        httpURLConnectionCreateConnection.setRequestMethod(eVar.d());
        if (eVar.c()) {
            httpURLConnectionCreateConnection.setDoOutput(true);
        }
        if (this.mHttpConfig.f27844d) {
            httpURLConnectionCreateConnection.setRequestProperty("Connection", "Keep-Alive");
        } else {
            httpURLConnectionCreateConnection.setRequestProperty("Connection", "close");
        }
        Map<String, String> map = eVar.f27863e;
        if (map != null && !map.isEmpty()) {
            for (Map.Entry<String, String> entry : eVar.f27863e.entrySet()) {
                httpURLConnectionCreateConnection.setRequestProperty(entry.getKey(), entry.getValue());
            }
        }
        return httpURLConnectionCreateConnection;
    }

    private HttpURLConnection createConnectionByNetworkType(final URL url, final Proxy proxy) throws InterruptedException {
        int i16;
        d dVar = this.mHttpConfig.f27850j;
        if (dVar == d.WIFI) {
            i16 = 1;
        } else {
            if (dVar != d.CELLULAR) {
                return null;
            }
            i16 = 0;
        }
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        final HttpURLConnection[] httpURLConnectionArr = {null};
        NetworkRequest networkRequestBuild = new NetworkRequest.Builder().addCapability(12).addTransportType(i16).build();
        ConnectivityManager connectivityManager = (ConnectivityManager) ContextUtils.getApplicationContext().getSystemService("connectivity");
        ConnectivityManager.NetworkCallback networkCallback = new ConnectivityManager.NetworkCallback() { // from class: com.tencent.liteav.base.http.HttpClientAndroid.2
            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onAvailable(Network network) {
                HttpClientAndroid httpClientAndroid = HttpClientAndroid.this;
                httpClientAndroid.mReallyNetworkChannel = httpClientAndroid.mHttpConfig.f27850j;
                LiteavLog.i(HttpClientAndroid.TAG, "(" + HttpClientAndroid.this.hashCode() + ")createConnectionSpecifyNetwork onAvailable.");
                try {
                    try {
                        Proxy proxy2 = proxy;
                        if (proxy2 == null) {
                            httpURLConnectionArr[0] = (HttpURLConnection) network.openConnection(url);
                        } else {
                            httpURLConnectionArr[0] = (HttpURLConnection) network.openConnection(url, proxy2);
                        }
                    } catch (IOException e16) {
                        LiteavLog.w(HttpClientAndroid.TAG, "(" + HttpClientAndroid.this.hashCode() + ")createConnectionSpecifyNetwork failed. error: " + Log.getStackTraceString(e16));
                    }
                } finally {
                    countDownLatch.countDown();
                }
            }

            @Override // android.net.ConnectivityManager.NetworkCallback
            public final void onLost(Network network) {
                LiteavLog.w(HttpClientAndroid.TAG, "(" + HttpClientAndroid.this.hashCode() + ")createConnectionSpecifyNetwork onLost.");
                countDownLatch.countDown();
            }
        };
        this.mNetworkCallback = networkCallback;
        connectivityManager.requestNetwork(networkRequestBuild, networkCallback);
        try {
            countDownLatch.await(2L, TimeUnit.SECONDS);
        } catch (InterruptedException unused) {
            LiteavLog.w(TAG, "(" + hashCode() + ")createConnectionSpecifyNetwork timeout.");
        }
        if (httpURLConnectionArr[0] != null) {
            LiteavLog.i(TAG, "(" + hashCode() + ")createConnectionSpecifyNetwork success.");
        } else {
            LiteavLog.w(TAG, "(" + hashCode() + ")createConnectionSpecifyNetwork lost or timeout.");
        }
        return httpURLConnectionArr[0];
    }

    private void doCallbackAndResetState(g gVar, long j16, f fVar, boolean z16) {
        synchronized (this.mLocker) {
            boolean z17 = checkNativeValid() && checkRequestValid(j16) && fVar != null;
            boolean z18 = c.RUNNING_REPEAT == this.mInternalState;
            this.mRunningRequestMap.remove(Long.valueOf(j16));
            if (this.mRunningRequestMap.size() == 0) {
                this.mInternalState = c.NONE;
            }
            if (z17) {
                nativeOnCallback(this.mNativeHttpClientAndroidJni, z18, gVar.nativeValue, j16, fVar.f27870a.nativeValue, fVar.f27871b, fVar.f27876g, fVar.f27872c, fVar.f27874e, fVar.f27875f, fVar.f27873d, fVar.f27877h, fVar.f27878i, this.mReallyNetworkChannel.nativeValue);
            }
        }
        if (z16) {
            closeConnectionSafely(this.mConnection);
            this.mConnection = null;
        }
    }

    private boolean doOnCallback(g gVar, long j16, f fVar) {
        synchronized (this.mLocker) {
            if (!checkNativeValid() || !checkRequestValid(j16) || fVar == null) {
                return false;
            }
            return nativeOnCallback(this.mNativeHttpClientAndroidJni, c.RUNNING_REPEAT == this.mInternalState, gVar.nativeValue, j16, fVar.f27870a.nativeValue, fVar.f27871b, fVar.f27876g, fVar.f27872c, fVar.f27874e, fVar.f27875f, fVar.f27873d, fVar.f27877h, fVar.f27878i, this.mReallyNetworkChannel.nativeValue);
        }
    }

    private void doReadData(long j16, f fVar) throws IOException {
        boolean z16;
        int i16;
        long jElapsedRealtime;
        if (!checkRequestValid(j16)) {
            closeConnectionSafely(this.mConnection);
            LiteavLog.w(TAG, "(" + hashCode() + ")Do read data failed. Invalid request id. id:" + j16);
            return;
        }
        try {
            InputStream inputStream = this.mConnection.getInputStream();
            synchronized (this.mLocker) {
                z16 = this.mInternalState == c.RUNNING_ONCE;
            }
            long j17 = 0;
            if (z16) {
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    do {
                        i16 = inputStream.read(this.mReadDataBytes);
                        if (i16 > 0) {
                            byteArrayOutputStream.write(this.mReadDataBytes, 0, i16);
                        }
                    } while (i16 > 0 && checkRequestValid(j16));
                    int size = byteArrayOutputStream.size();
                    if (size > 0) {
                        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(size);
                        fVar.f27872c = byteBufferAllocateDirect;
                        byteBufferAllocateDirect.put(byteArrayOutputStream.toByteArray(), 0, size);
                        fVar.f27873d = size;
                    }
                    jElapsedRealtime = 0;
                } catch (Throwable th6) {
                    LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Catch error when reading.");
                    fVar.f27870a = getStatusCode(th6);
                    fVar.f27871b = th6.toString();
                    doCallbackAndResetState(g.DISCONNECTED, j16, fVar, true);
                    return;
                }
            } else {
                try {
                    int i17 = inputStream.read(this.mReadDataBytes);
                    this.mTotalReadBytes += i17;
                    jElapsedRealtime = SystemClock.elapsedRealtime();
                    if (i17 > 0) {
                        ByteBuffer byteBufferAllocateDirect2 = ByteBuffer.allocateDirect(i17);
                        fVar.f27872c = byteBufferAllocateDirect2;
                        byteBufferAllocateDirect2.put(this.mReadDataBytes, 0, i17);
                        fVar.f27873d = i17;
                    }
                } catch (Exception e16) {
                    LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Catch error when reading.");
                    fVar.f27870a = getStatusCode(e16);
                    fVar.f27871b = e16.toString();
                    doCallbackAndResetState(g.DISCONNECTED, j16, fVar, true);
                    return;
                }
            }
            if (fVar.f27873d == 0 && !z16) {
                LiteavLog.w(TAG, "(" + hashCode() + ")Do read data failed. Rsp size is 0.");
                doCallbackAndResetState(g.FINISHED, j16, fVar, this.mHttpConfig.f27844d ^ true);
                return;
            }
            if (z16) {
                doCallbackAndResetState(g.FINISHED, j16, fVar, !this.mHttpConfig.f27844d);
                return;
            }
            boolean zDoOnCallback = doOnCallback(g.CONNECTED, j16, fVar);
            this.mPausedRepeatDownloading = zDoOnCallback;
            this.mRepeatDownloadingStatusCode = fVar.f27870a;
            if (zDoOnCallback) {
                return;
            }
            int i18 = this.mHttpConfig.f27845e;
            if (i18 > 0) {
                long j18 = this.mStartReadTime;
                long j19 = jElapsedRealtime - j18 == 0 ? 1L : jElapsedRealtime - j18;
                long j26 = this.mTotalReadBytes;
                if (j26 / j19 > i18 / 1000) {
                    j17 = ((j26 * 1000) / i18) - j19;
                }
            }
            this.mHttpHandler.postDelayed(com.tencent.liteav.base.http.f.a(this, fVar, j16), j17);
        } catch (Exception e17) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Do read data failed. Fail to get InputStream.");
            fVar.f27870a = getStatusCode(e17);
            fVar.f27871b = e17.toString();
            doCallbackAndResetState(g.DISCONNECTED, j16, fVar, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void doRequest(e eVar) throws IOException {
        h hVar;
        f fVarInternalRequest = null;
        for (int i16 = 0; i16 < 4; i16++) {
            fVarInternalRequest = internalRequest(eVar);
            if (fVarInternalRequest == null) {
                return;
            }
            if (!eVar.f27866h || ((hVar = fVarInternalRequest.f27870a) != h.kHTTP301MovedPermanently && hVar != h.kHTTP302Found)) {
                break;
            }
            String headerField = this.mConnection.getHeaderField("Location");
            eVar.f27860b = headerField;
            eVar.f27864f++;
            eVar.f27865g = headerField;
        }
        this.mTotalReadBytes = 0L;
        this.mStartReadTime = SystemClock.elapsedRealtime();
        doReadData(eVar.f27859a, fVarInternalRequest);
    }

    public static HashMap getJavaHashMap(String[] strArr, String[] strArr2) {
        if (strArr == null || strArr.length == 0 || strArr2 == null || strArr2.length == 0) {
            return new HashMap();
        }
        if (strArr.length != strArr2.length) {
            LiteavLog.w(TAG, "Invalid parameter, keys and values do not match.");
            return new HashMap();
        }
        HashMap map = new HashMap();
        for (int i16 = 0; i16 < strArr.length; i16++) {
            map.put(strArr[i16], strArr2[i16]);
        }
        return map;
    }

    public static String[] getMapKeys(Map<String, String> map) {
        if (map == null || map.isEmpty()) {
            return new String[0];
        }
        Set<String> setKeySet = map.keySet();
        return (String[]) setKeySet.toArray(new String[setKeySet.size()]);
    }

    public static String[] getMapValue(Map<String, String> map, String[] strArr) {
        if (map == null || map.isEmpty() || strArr == null || strArr.length == 0) {
            return new String[0];
        }
        String[] strArr2 = new String[strArr.length];
        for (int i16 = 0; i16 < strArr.length; i16++) {
            strArr2[i16] = map.get(strArr[i16]);
        }
        return strArr2;
    }

    private Map<String, String> getResponseHeaders(Map<String, List<String>> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, List<String>> entry : map.entrySet()) {
            if (!TextUtils.isEmpty(entry.getKey())) {
                map2.put(entry.getKey(), entry.getValue().get(0));
            }
        }
        return map2;
    }

    private h getStatusCode(int i16) {
        h hVar = h.kUnknownError;
        if (i16 == 200) {
            return h.kHTTP200OK;
        }
        if (i16 == 204) {
            return h.kHTTP204NoContent;
        }
        if (i16 == 206) {
            return h.kHTTP206PartialContent;
        }
        if (i16 == 301) {
            return h.kHTTP301MovedPermanently;
        }
        if (i16 == 302) {
            return h.kHTTP302Found;
        }
        if (i16 == 303) {
            return h.kHTTP303SeeOther;
        }
        if (i16 == 304) {
            return h.kHTTP304NotModified;
        }
        if (i16 == 307) {
            return h.kHTTP307TemporaryRedirect;
        }
        if (i16 == 308) {
            return h.kHTTP308PermanentRedirect;
        }
        if (i16 == 403) {
            return h.kHTTP403Forbidden;
        }
        if (i16 == 404) {
            return h.kHTTP404NotFound;
        }
        if (i16 == 405) {
            return h.kHTTP405MethodNotAllowed;
        }
        if (i16 == 503) {
            return h.kHTTP503ServiceUnavailable;
        }
        Log.w(TAG, "(" + hashCode() + ")Failed to convert status code\uff1a" + i16, new Object[0]);
        return hVar;
    }

    private f internalRequest(e eVar) throws IOException {
        boolean z16;
        if (!eVar.a()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid request url(" + eVar.f27860b + ").");
            return null;
        }
        if (!checkRequestValid(eVar.f27859a)) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Do send failed. ignore request when cancelled. request:" + eVar);
            return null;
        }
        f fVar = new f();
        fVar.f27877h = eVar.f27864f;
        fVar.f27878i = eVar.f27865g;
        synchronized (this.mLocker) {
            z16 = this.mInternalState == c.RUNNING_ONCE;
        }
        if (z16 && this.mConnection != null && !eVar.f27860b.equals(this.mLastRequestURL)) {
            closeConnectionSafely(this.mConnection);
            this.mConnection = null;
        }
        this.mLastRequestURL = eVar.f27860b;
        try {
            this.mConnection = createConnection(eVar);
            writeRequestBody(eVar);
            try {
                fVar.f27870a = getStatusCode(this.mConnection.getResponseCode());
                fVar.f27871b = this.mConnection.getResponseMessage();
                fVar.f27874e = parseHostAddress(this.mConnection.getURL().getHost());
                fVar.f27876g = this.mConnection.getURL().getPort();
                fVar.f27875f = getResponseHeaders(this.mConnection.getHeaderFields());
                if (checkRequestValid(eVar.f27859a)) {
                    return fVar;
                }
                closeConnectionSafely(this.mConnection);
                LiteavLog.w(TAG, "(" + hashCode() + ")Do send failed. Invalid request, abort request.");
                return null;
            } catch (Exception e16) {
                LiteavLog.e(TAG, "(" + hashCode() + ")Do send failed. Catch error. ex= " + Log.getStackTraceString(e16));
                fVar.f27870a = getStatusCode(e16);
                fVar.f27871b = e16.toString();
                doCallbackAndResetState(g.DISCONNECTED, eVar.f27859a, fVar, true);
                return null;
            }
        } catch (Exception e17) {
            LiteavLog.e(TAG, "(" + hashCode() + ")Do send failed. Fail to create http connection. ex= " + Log.getStackTraceString(e17));
            fVar.f27870a = getStatusCode(e17);
            fVar.f27871b = e17.toString();
            doCallbackAndResetState(g.DISCONNECTED, eVar.f27859a, fVar, true);
            return null;
        }
    }

    public static /* synthetic */ void lambda$cancelAll$1(HttpClientAndroid httpClientAndroid) {
        httpClientAndroid.closeConnectionSafely(httpClientAndroid.mConnection);
        httpClientAndroid.mConnection = null;
    }

    public static /* synthetic */ void lambda$destroy$4(HttpClientAndroid httpClientAndroid) {
        httpClientAndroid.closeConnectionSafely(httpClientAndroid.mConnection);
        httpClientAndroid.mConnection = null;
        if (LiteavSystemInfo.getSystemOSVersionInt() >= 18) {
            httpClientAndroid.mHttpHandler.getLooper().quitSafely();
        } else {
            httpClientAndroid.mHttpHandler.getLooper().quit();
        }
    }

    public static /* synthetic */ void lambda$doReadData$5(HttpClientAndroid httpClientAndroid, f fVar, long j16) throws IOException {
        f fVar2 = new f();
        fVar2.f27870a = fVar.f27870a;
        httpClientAndroid.doReadData(j16, fVar2);
    }

    public static /* synthetic */ void lambda$resumeRepeatDownload$2(HttpClientAndroid httpClientAndroid, Long l16) throws IOException {
        f fVar = new f();
        fVar.f27870a = httpClientAndroid.mRepeatDownloadingStatusCode;
        httpClientAndroid.doReadData(l16.longValue(), fVar);
    }

    public static /* synthetic */ void lambda$resumeRepeatDownload$3(HttpClientAndroid httpClientAndroid, long j16) throws IOException {
        f fVar = new f();
        fVar.f27870a = httpClientAndroid.mRepeatDownloadingStatusCode;
        httpClientAndroid.doReadData(j16, fVar);
    }

    private static native boolean nativeOnCallback(long j16, boolean z16, int i16, long j17, int i17, String str, int i18, ByteBuffer byteBuffer, String str2, Map map, int i19, int i26, String str3, int i27);

    private static native void nativeOnUploadProgress(long j16, long j17, long j18, long j19);

    private HttpURLConnection openConnection(URL url, Proxy proxy) {
        return proxy != null ? (HttpURLConnection) url.openConnection(proxy) : (HttpURLConnection) url.openConnection();
    }

    private String parseHostAddress(String str) {
        try {
            return InetAddress.getByName(str).getHostAddress();
        } catch (Exception unused) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Parse host error. host:" + str);
            return "";
        }
    }

    private long sendInternal(long j16, e eVar, boolean z16) {
        if (eVar == null || !eVar.a()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Invalid request url(" + eVar.f27860b + ").");
            return 0L;
        }
        boolean z17 = true;
        if (!(!TextUtils.isEmpty(eVar.d()))) {
            LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Request method(" + eVar.f27861c + ") is not supported.");
            return 0L;
        }
        synchronized (this.mLocker) {
            if (this.mInternalState == c.NONE) {
                this.mInternalState = z16 ? c.RUNNING_REPEAT : c.RUNNING_ONCE;
            } else if (this.mInternalState != c.RUNNING_ONCE) {
                z17 = false;
            }
            if (z17) {
                eVar.f27859a = j16;
                this.mRunningRequestMap.put(Long.valueOf(j16), eVar);
                this.mHttpHandler.post(com.tencent.liteav.base.http.a.a(this, eVar));
                return eVar.f27859a;
            }
            LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid state:" + this.mInternalState);
            return 0L;
        }
    }

    private void uploadFileByPath(e eVar, OutputStream outputStream) throws Throwable {
        File file;
        FileInputStream fileInputStream;
        if (TextUtils.isEmpty(eVar.f27867i)) {
            return;
        }
        Closeable closeable = null;
        try {
            file = new File(eVar.f27867i);
            fileInputStream = new FileInputStream(file);
        } catch (Throwable th6) {
            th = th6;
        }
        try {
            byte[] bArr = new byte[524288];
            long length = file.length();
            long j16 = 0;
            while (true) {
                int i16 = fileInputStream.read(bArr);
                if (i16 == -1) {
                    closeIO(fileInputStream);
                    return;
                }
                long j17 = j16 + i16;
                outputStream.write(bArr, 0, i16);
                nativeOnUploadProgress(this.mNativeHttpClientAndroidJni, eVar.f27859a, j17, length);
                j16 = j17;
            }
        } catch (Throwable th7) {
            th = th7;
            closeable = fileInputStream;
            closeIO(closeable);
            throw th;
        }
    }

    private void writeRequestBody(e eVar) throws IOException {
        OutputStream outputStream = null;
        try {
            if (eVar.c() && eVar.b()) {
                outputStream = this.mConnection.getOutputStream();
                outputStream.write(eVar.f27862d);
                outputStream.flush();
            } else if (eVar.c() && (!TextUtils.isEmpty(eVar.f27867i))) {
                outputStream = this.mConnection.getOutputStream();
                byte[] bArr = eVar.f27868j;
                if (bArr != null && bArr.length > 0) {
                    outputStream.write(bArr);
                }
                uploadFileByPath(eVar, outputStream);
                byte[] bArr2 = eVar.f27869k;
                if (bArr2 != null && bArr2.length > 0) {
                    outputStream.write(bArr2);
                }
                outputStream.flush();
            }
        } catch (Exception unused) {
            LiteavLog.w(TAG, "(" + hashCode() + ")Do write request body failed.");
        } finally {
            closeIO(null);
        }
    }

    public void cancel(long j16) {
        synchronized (this.mLocker) {
            if (!checkNativeValid()) {
                LiteavLog.e(TAG, "(" + hashCode() + ")Cancel request failed. Invalid native handle.");
                return;
            }
            if (this.mRunningRequestMap.size() == 0) {
                return;
            }
            LiteavLog.i(TAG, "(" + hashCode() + ")Cancel request. request:" + this.mRunningRequestMap.remove(Long.valueOf(j16)));
            if (this.mRunningRequestMap.size() == 0) {
                this.mInternalState = c.NONE;
            }
        }
    }

    public void cancelAll() {
        synchronized (this.mLocker) {
            if (!checkNativeValid()) {
                LiteavLog.e(TAG, "(" + hashCode() + ")Cancel all request failed. Invalid native handle.");
                return;
            }
            c cVar = this.mInternalState;
            c cVar2 = c.NONE;
            if (cVar == cVar2) {
                return;
            }
            this.mInternalState = cVar2;
            LiteavLog.i(TAG, "(" + hashCode() + ")Cancel all. size:" + this.mRunningRequestMap.size());
            this.mRunningRequestMap.clear();
            this.mHttpHandler.post(com.tencent.liteav.base.http.b.a(this));
        }
    }

    public void destroy() {
        synchronized (this.mLocker) {
            this.mRunningRequestMap.clear();
            this.mNativeHttpClientAndroidJni = -1L;
            this.mHttpHandler.post(com.tencent.liteav.base.http.e.a(this));
        }
    }

    public void resumeRepeatDownload(long j16) {
        synchronized (this.mLocker) {
            if (!checkNativeValid()) {
                LiteavLog.e(TAG, "(" + hashCode() + ")Cancel request failed. Invalid native handle.");
                return;
            }
            if (this.mRunningRequestMap.size() == 0) {
                return;
            }
            if (this.mInternalState == c.RUNNING_REPEAT && this.mPausedRepeatDownloading) {
                this.mPausedRepeatDownloading = false;
                if (j16 == 0) {
                    Iterator<Long> it = this.mRunningRequestMap.keySet().iterator();
                    while (it.hasNext()) {
                        this.mHttpHandler.post(com.tencent.liteav.base.http.c.a(this, it.next()));
                    }
                } else if (checkRequestValid(j16)) {
                    if (this.mRunningRequestMap.get(Long.valueOf(j16)) == null) {
                    } else {
                        this.mHttpHandler.post(com.tencent.liteav.base.http.d.a(this, j16));
                    }
                }
            }
        }
    }

    public long send(long j16, String str, String str2, byte[] bArr, Map<String, String> map, boolean z16, boolean z17) {
        if (checkNativeValid()) {
            return sendInternal(j16, new e(str, str2, bArr, map, z17), z16);
        }
        LiteavLog.e(TAG, "(" + hashCode() + ")Send request failed. Invalid native handle.");
        return 0L;
    }

    public void updateConfig(final int i16, final int i17, final int i18, final boolean z16, final int i19, final int i26, final String str, final String str2, final String str3, final int i27, long j16) {
        this.mHttpHandler.post(new Runnable() { // from class: com.tencent.liteav.base.http.HttpClientAndroid.1
            @Override // java.lang.Runnable
            public final void run() {
                HttpClientAndroid.this.mHttpConfig = new b(i16, i17, i18, z16, i19, i26, str, str2, str3, d.a(i27));
                HttpClientAndroid.this.mReallyNetworkChannel = d.DEFAULT;
                if (i19 > 0) {
                    HttpClientAndroid.this.mTotalReadBytes = 0L;
                    HttpClientAndroid.this.mStartReadTime = SystemClock.elapsedRealtime();
                }
            }
        });
    }

    public long uploadFile(long j16, String str, String str2, byte[] bArr, Map<String, String> map, boolean z16, boolean z17, String str3, byte[] bArr2, byte[] bArr3) {
        if (!checkNativeValid()) {
            LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Invalid native handle.");
            return 0L;
        }
        if (!str3.isEmpty()) {
            return sendInternal(j16, new e(str, str2, bArr, map, z17, str3, bArr2, bArr3), z16);
        }
        LiteavLog.e(TAG, "(" + hashCode() + ")upload file failed. Invalid file path(" + str3 + ").");
        return 0L;
    }

    private h getStatusCode(Throwable th6) {
        h hVar = h.kUnknownError;
        if (th6 instanceof FileNotFoundException) {
            return h.kSystemFileOpenFailed;
        }
        if (th6 instanceof EOFException) {
            return h.kSystemFileWriteFailed;
        }
        if (th6 instanceof UnknownHostException) {
            return h.kSystemUnknownHost;
        }
        if (th6 instanceof NoRouteToHostException) {
            return h.kSystemConnectHostFailed;
        }
        if (!(th6 instanceof SocketException) && !(th6 instanceof MalformedURLException)) {
            if (th6 instanceof SocketTimeoutException) {
                return h.kSystemConnectTimeout;
            }
            if (th6 instanceof ConnectException) {
                return h.kSystemConnectRefused;
            }
            if (th6 instanceof ProtocolException) {
                return h.kSystemProtocolError;
            }
            if (th6 instanceof SSLException) {
                return h.kSystemSSLError;
            }
            Log.w(TAG, "(" + hashCode() + ")Failed to convert status code, exception\uff1a", th6.toString());
            return hVar;
        }
        return h.kSystemCreateSocketFailed;
    }

    private HttpURLConnection createConnection(URL url, Proxy proxy) throws InterruptedException {
        if (LiteavSystemInfo.getSystemOSVersionInt() < 23) {
            return openConnection(url, proxy);
        }
        if (this.mHttpConfig.f27850j == d.DEFAULT) {
            return openConnection(url, proxy);
        }
        HttpURLConnection httpURLConnectionCreateConnectionByNetworkType = createConnectionByNetworkType(url, proxy);
        return httpURLConnectionCreateConnectionByNetworkType != null ? httpURLConnectionCreateConnectionByNetworkType : openConnection(url, proxy);
    }
}
