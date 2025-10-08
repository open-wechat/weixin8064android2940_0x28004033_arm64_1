package l81;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.c0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.io.BufferedInputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.security.NoSuchAlgorithmException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* loaded from: classes6.dex */
public abstract class f {

    /* renamed from: a, reason: collision with root package name */
    public static final ConcurrentMap f296575a = new ConcurrentHashMap();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f296576b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final String f296577c;

    static {
        String strD = vj0.b.D();
        if (!strD.endsWith("/")) {
            strD = strD.concat("/");
        }
        String str = strD + "wxacache/";
        f296577c = str;
        w6.v(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1 */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r5v3 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r5v8 */
    /* JADX WARN: Type inference failed for: r5v9, types: [java.io.BufferedInputStream, java.io.InputStream] */
    public static void a(String str, r6 r6Var) {
        HttpURLConnection httpURLConnection;
        OutputStream outputStreamI;
        ?? bufferedInputStream;
        String message;
        Closeable closeable;
        Closeable closeable2;
        try {
            httpURLConnection = (HttpURLConnection) new URL(str).openConnection();
            try {
                InputStream inputStream = httpURLConnection.getInputStream();
                outputStreamI = w6.I(r6Var);
                try {
                    bufferedInputStream = new BufferedInputStream(inputStream);
                } catch (Exception e16) {
                    e = e16;
                    bufferedInputStream = 0;
                } catch (Throwable th6) {
                    th = th6;
                    bufferedInputStream = 0;
                    try {
                        httpURLConnection.getInputStream().close();
                    } catch (Exception e17) {
                        m2.e("MicroMsg.AppBrandLiveFileLoadHelper", e17.getMessage(), null);
                    }
                    x8.v1(outputStreamI);
                    x8.v1(bufferedInputStream);
                    httpURLConnection.disconnect();
                    throw th;
                }
            } catch (Exception e18) {
                e = e18;
                outputStreamI = null;
                bufferedInputStream = outputStreamI;
                r6Var.l();
                m2.n("MicroMsg.AppBrandLiveFileLoadHelper", e, "download file url %s ", str);
                try {
                    httpURLConnection.getInputStream().close();
                    closeable2 = bufferedInputStream;
                } catch (Exception e19) {
                    message = e19.getMessage();
                    closeable = bufferedInputStream;
                    m2.e("MicroMsg.AppBrandLiveFileLoadHelper", message, null);
                    closeable2 = closeable;
                    x8.v1(outputStreamI);
                    x8.v1(closeable2);
                    httpURLConnection.disconnect();
                }
                x8.v1(outputStreamI);
                x8.v1(closeable2);
                httpURLConnection.disconnect();
            } catch (Throwable th7) {
                th = th7;
                outputStreamI = null;
                bufferedInputStream = outputStreamI;
                httpURLConnection.getInputStream().close();
                x8.v1(outputStreamI);
                x8.v1(bufferedInputStream);
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (Exception e26) {
            e = e26;
            httpURLConnection = null;
            outputStreamI = null;
        } catch (Throwable th8) {
            th = th8;
            httpURLConnection = null;
            outputStreamI = null;
        }
        try {
            try {
                byte[] bArr = new byte[16384];
                while (true) {
                    int i16 = bufferedInputStream.read(bArr, 0, 16384);
                    if (i16 == -1) {
                        break;
                    } else {
                        outputStreamI.write(bArr, 0, i16);
                    }
                }
                outputStreamI.flush();
                try {
                    httpURLConnection.getInputStream().close();
                    closeable2 = bufferedInputStream;
                } catch (Exception e27) {
                    message = e27.getMessage();
                    closeable = bufferedInputStream;
                    m2.e("MicroMsg.AppBrandLiveFileLoadHelper", message, null);
                    closeable2 = closeable;
                    x8.v1(outputStreamI);
                    x8.v1(closeable2);
                    httpURLConnection.disconnect();
                }
            } catch (Throwable th9) {
                th = th9;
                httpURLConnection.getInputStream().close();
                x8.v1(outputStreamI);
                x8.v1(bufferedInputStream);
                httpURLConnection.disconnect();
                throw th;
            }
        } catch (Exception e28) {
            e = e28;
            r6Var.l();
            m2.n("MicroMsg.AppBrandLiveFileLoadHelper", e, "download file url %s ", str);
            httpURLConnection.getInputStream().close();
            closeable2 = bufferedInputStream;
            x8.v1(outputStreamI);
            x8.v1(closeable2);
            httpURLConnection.disconnect();
        }
        x8.v1(outputStreamI);
        x8.v1(closeable2);
        httpURLConnection.disconnect();
    }

    public static AppBrandRuntime b(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        if (lVar == null) {
            m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "getRuntime, component is null", null);
            return null;
        }
        if (!(lVar instanceof c0)) {
            m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "getRuntime, can not get runtime from component", null);
            return null;
        }
        AppBrandRuntime runtime = ((c0) lVar).getRuntime();
        if (runtime == null) {
            m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "getRuntime, runtime is null", null);
        }
        return runtime;
    }

    public static boolean c(String str, InputStream inputStream) throws NoSuchAlgorithmException, IOException {
        if (x8.K0(str)) {
            m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "isMd5Valid target nil, no check", null);
            return true;
        }
        String strC = rj.k.c(inputStream, 4096);
        m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "isMd5Valid file:%s target:%s", strC, str);
        return str.equals(strC);
    }

    public static boolean d(String str, String str2) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "isMd5Valid target nil, no check", null);
            return true;
        }
        String strE = rj.k.e(str2);
        m2.j("MicroMsg.AppBrandLiveFileLoadHelper", "isMd5Valid file:%s target:%s", strE, str);
        return str.equals(strE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0079, code lost:
    
        if (r0 == null) goto L165;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0267 A[Catch: all -> 0x0275, Exception -> 0x0277, TryCatch #7 {Exception -> 0x0277, blocks: (B:119:0x01fe, B:122:0x0205, B:124:0x020b, B:125:0x0212, B:127:0x0218, B:130:0x0225, B:132:0x022b, B:141:0x0256, B:143:0x025c, B:144:0x0266, B:138:0x0245, B:140:0x024b, B:145:0x0267, B:146:0x026d), top: B:174:0x01fe, outer: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:154:0x0289  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:185:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0163 A[PHI: r12
  0x0163: PHI (r12v10 java.io.Closeable) = (r12v11 java.io.Closeable), (r12v12 java.io.Closeable), (r12v13 java.io.Closeable) binds: [B:95:0x0161, B:73:0x0110, B:92:0x014f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r12v4, types: [java.io.Closeable, java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r12v5 */
    /* JADX WARN: Type inference failed for: r12v8 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static void e(com.tencent.mm.plugin.appbrand.jsapi.l r19, java.lang.String r20, boolean r21, java.lang.String r22, l81.e r23) {
        /*
            Method dump skipped, instructions count: 698
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: l81.f.e(com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.String, boolean, java.lang.String, l81.e):void");
    }

    public static String f(String str) {
        if (x8.K0(str)) {
            return null;
        }
        return rj.k.g(str.getBytes());
    }
}
