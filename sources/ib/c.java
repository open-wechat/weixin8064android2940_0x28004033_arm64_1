package ib;

import android.os.Message;
import com.tencent.midas.comm.APLog;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.security.cert.CertificateExpiredException;
import java.security.cert.CertificateNotYetValidException;
import java.util.HashMap;

/* loaded from: classes14.dex */
public abstract class c extends Thread {

    /* renamed from: d */
    public final b f269047d;

    /* renamed from: e */
    public i f269048e;

    /* renamed from: f */
    public HttpURLConnection f269049f;

    /* renamed from: g */
    public byte[] f269050g;

    public c() {
        b bVar = new b();
        this.f269047d = bVar;
        bVar.f269043g = new HashMap();
        bVar.f269040d = kb.b.b();
    }

    public final void a(InputStream inputStream, OutputStream outputStream) throws IOException {
        if (inputStream != null) {
            try {
                inputStream.close();
            } catch (Exception unused) {
                return;
            }
        }
        if (outputStream != null) {
            outputStream.flush();
            outputStream.close();
        }
        this.f269049f.disconnect();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0308  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:389:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:410:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:462:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r8v10, types: [javax.net.ssl.KeyManager[], javax.net.ssl.TrustManager[]] */
    /* JADX WARN: Type inference failed for: r8v11, types: [javax.net.ssl.KeyManager[], javax.net.ssl.TrustManager[]] */
    /* JADX WARN: Type inference failed for: r8v13, types: [javax.net.ssl.KeyManager[], javax.net.ssl.TrustManager[]] */
    /* JADX WARN: Type inference failed for: r8v2 */
    /* JADX WARN: Type inference failed for: r8v25, types: [javax.net.ssl.KeyManager[], javax.net.ssl.TrustManager[]] */
    /* JADX WARN: Type inference failed for: r8v3 */
    /* JADX WARN: Type inference failed for: r8v4 */
    /* JADX WARN: Type inference failed for: r8v5 */
    /* JADX WARN: Type inference failed for: r8v56 */
    /* JADX WARN: Type inference failed for: r8v57 */
    /* JADX WARN: Type inference failed for: r8v66 */
    /* JADX WARN: Type inference failed for: r8v67 */
    /* JADX WARN: Type inference failed for: r8v68 */
    /* JADX WARN: Type inference failed for: r8v69 */
    /* JADX WARN: Type inference failed for: r8v70 */
    /* JADX WARN: Type inference failed for: r8v71 */
    /* JADX WARN: Type inference failed for: r8v72 */
    /* JADX WARN: Type inference failed for: r8v73 */
    /* JADX WARN: Type inference failed for: r8v8, types: [javax.net.ssl.KeyManager[], javax.net.ssl.TrustManager[]] */
    /* JADX WARN: Type inference failed for: r8v84 */
    /* JADX WARN: Type inference failed for: r8v85 */
    /* JADX WARN: Type inference failed for: r8v9, types: [javax.net.ssl.KeyManager[], javax.net.ssl.TrustManager[]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void b() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1047
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ib.c.b():void");
    }

    public final void c(int i16, int i17, Exception exc, String str) throws Throwable {
        b bVar = this.f269047d;
        bVar.f269041e.endsWith("log_data");
        APLog.i("APBaseHttpReq", getClass().getName() + " tryAgain reqTimes = " + bVar.f269045i + " tryTimes = " + bVar.f269046j);
        try {
            if (bVar.f269045i < bVar.f269046j) {
                bVar.a();
                b();
                return;
            }
            if (bVar.f269037a.equals("https://")) {
                for (Throwable cause = exc; cause != null; cause = cause.getCause()) {
                    if (!(cause instanceof CertificateExpiredException) && !(cause instanceof CertificateNotYetValidException)) {
                    }
                    APLog.e("APBaseHttpReq", "\u60a8\u7684\u8bbe\u5907\u7cfb\u7edf\u65f6\u95f4\u4e0d\u6b63\u786e\uff0c\u8bf7\u66f4\u6539");
                    a aVar = (a) this.f269048e;
                    aVar.f269036c.remove(aVar.f269034a);
                    aVar.a(this);
                    Message message = new Message();
                    message.what = 4;
                    message.obj = aVar;
                    aVar.f269035b.sendMessage(message);
                    return;
                }
            }
            a aVar2 = (a) this.f269048e;
            aVar2.f269036c.remove(aVar2.f269034a);
            aVar2.a(this);
            Message message2 = new Message();
            message2.what = 4;
            message2.obj = aVar2;
            aVar2.f269035b.sendMessage(message2);
            APLog.i("APBaseHttpReq", str);
            exc.getClass();
        } catch (Exception unused) {
        }
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() throws Throwable {
        b();
        super.run();
    }
}
