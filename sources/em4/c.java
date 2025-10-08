package em4;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.concurrent.Future;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;

/* loaded from: classes6.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final k f222122d;

    /* renamed from: e, reason: collision with root package name */
    public Future f222123e;

    /* renamed from: f, reason: collision with root package name */
    public HttpURLConnection f222124f;

    /* renamed from: g, reason: collision with root package name */
    public int f222125g;

    /* renamed from: i, reason: collision with root package name */
    public String f222127i;

    /* renamed from: m, reason: collision with root package name */
    public String f222128m;

    /* renamed from: n, reason: collision with root package name */
    public String f222129n;

    /* renamed from: o, reason: collision with root package name */
    public String f222130o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f222131p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f222132q;

    /* renamed from: h, reason: collision with root package name */
    public int f222126h = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f222133r = false;

    public c(k kVar) {
        this.f222122d = kVar;
    }

    public static long e(String str) {
        if (TextUtils.isEmpty(str)) {
            return -1L;
        }
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public final void a(int i16, HttpsURLConnection httpsURLConnection) throws NoSuchAlgorithmException, KeyManagementException {
        SSLContext sSLContext;
        try {
            sSLContext = SSLContext.getInstance("TLSv1.2");
        } catch (Exception unused) {
            sSLContext = null;
        }
        if (sSLContext == null) {
            try {
                sSLContext = SSLContext.getInstance("TLSv1");
            } catch (Exception unused2) {
                sSLContext = null;
            }
            if (sSLContext == null) {
                try {
                    sSLContext = SSLContext.getDefault();
                } catch (Exception unused3) {
                }
            }
        }
        if (sSLContext != null) {
            try {
                sSLContext.init(null, null, new SecureRandom());
                httpsURLConnection.setSSLSocketFactory(sSLContext.getSocketFactory());
                return;
            } catch (Exception unused4) {
            }
        }
        httpsURLConnection.setSSLSocketFactory(SSLCertificateSocketFactory.getDefault(i16, new SSLSessionCache(a3.f181960a)));
    }

    public final boolean b() {
        k kVar = this.f222122d;
        long jF = up4.a.f(kVar.f222152g);
        m2.j("MicroMsg.Wepkg.WePkgDownloadTask", "%s: RangeOffset = %d", kVar.f222146a, Long.valueOf(jF));
        if (jF == 0) {
            return false;
        }
        this.f222124f.addRequestProperty("Range", "bytes=" + jF + "-");
        return true;
    }

    public final OutputStream c(String str, String str2, boolean z16) throws FileNotFoundException {
        if (x8.K0(str)) {
            throw new FileNotFoundException(String.format("%s filePath is null or nil", str2));
        }
        return new BufferedOutputStream(w6.L(str, z16));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b1 A[Catch: all -> 0x01b0, Exception -> 0x01b4, TRY_ENTER, TryCatch #6 {Exception -> 0x01b4, all -> 0x01b0, blocks: (B:3:0x000b, B:7:0x002f, B:8:0x0033, B:17:0x0074, B:20:0x007c, B:35:0x00ce, B:37:0x00f5, B:39:0x00fc, B:41:0x0127, B:43:0x0131, B:44:0x013c, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a0, B:32:0x00b1, B:33:0x00c2, B:11:0x0067, B:13:0x006b), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00f5 A[Catch: all -> 0x01b0, Exception -> 0x01b4, TryCatch #6 {Exception -> 0x01b4, all -> 0x01b0, blocks: (B:3:0x000b, B:7:0x002f, B:8:0x0033, B:17:0x0074, B:20:0x007c, B:35:0x00ce, B:37:0x00f5, B:39:0x00fc, B:41:0x0127, B:43:0x0131, B:44:0x013c, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a0, B:32:0x00b1, B:33:0x00c2, B:11:0x0067, B:13:0x006b), top: B:107:0x000b }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00fc A[Catch: all -> 0x01b0, Exception -> 0x01b4, TryCatch #6 {Exception -> 0x01b4, all -> 0x01b0, blocks: (B:3:0x000b, B:7:0x002f, B:8:0x0033, B:17:0x0074, B:20:0x007c, B:35:0x00ce, B:37:0x00f5, B:39:0x00fc, B:41:0x0127, B:43:0x0131, B:44:0x013c, B:21:0x008d, B:23:0x0095, B:25:0x009d, B:27:0x00a0, B:32:0x00b1, B:33:0x00c2, B:11:0x0067, B:13:0x006b), top: B:107:0x000b }] */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v12 */
    /* JADX WARN: Type inference failed for: r9v6, types: [java.io.InputStream] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 543
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: em4.c.d():void");
    }

    public final void f() {
        this.f222124f.setRequestProperty("Accept-Encoding", "gzip, deflate");
        String property = System.getProperty("http.agent");
        if (x8.K0(property)) {
            return;
        }
        this.f222124f.setRequestProperty("User-agent", property);
    }

    /* JADX WARN: Code restructure failed: missing block: B:65:0x013d, code lost:
    
        if (r6.f222151f.startsWith("https") == false) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0141, code lost:
    
        if (r19.f222126h != 1013) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x0143, code lost:
    
        if (r14 < 2) goto L81;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x0145, code lost:
    
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Wepkg.WePkgDownloadTask", "change https to http request", null);
        r6.f222151f = r6.f222151f.replaceFirst("https", "http");
        r19.f222126h = 0;
        r19.f222133r = false;
        r12 = -1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:109:0x018f A[EDGE_INSN: B:109:0x018f->B:81:0x018f BREAK  A[LOOP:0: B:9:0x0019->B:86:0x01a7], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01a7 A[LOOP:0: B:9:0x0019->B:86:0x01a7, LOOP_END] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void run() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: em4.c.run():void");
    }
}
