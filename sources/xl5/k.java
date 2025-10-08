package xl5;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.X509TrustManager;
import pl5.r0;

/* loaded from: classes14.dex */
public class k {

    /* renamed from: a, reason: collision with root package name */
    public static final k f424770a;

    /* renamed from: b, reason: collision with root package name */
    public static final Logger f424771b;

    /* JADX WARN: Removed duplicated region for block: B:14:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007c A[Catch: ClassNotFoundException -> 0x009c, TRY_ENTER, TryCatch #6 {ClassNotFoundException -> 0x009c, blocks: (B:23:0x004f, B:30:0x007c, B:32:0x0095, B:22:0x0048, B:20:0x0042), top: B:62:0x0042, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0093  */
    static {
        /*
            Method dump skipped, instructions count: 333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: xl5.k.<clinit>():void");
    }

    public static List b(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            r0 r0Var = (r0) list.get(i16);
            if (r0Var != r0.HTTP_1_0) {
                arrayList.add(r0Var.f328610d);
            }
        }
        return arrayList;
    }

    public void a(SSLSocket sSLSocket) {
    }

    public zl5.c c(X509TrustManager x509TrustManager) {
        return new zl5.a(d(x509TrustManager));
    }

    public zl5.e d(X509TrustManager x509TrustManager) {
        return new zl5.b(x509TrustManager.getAcceptedIssuers());
    }

    public void e(SSLSocketFactory sSLSocketFactory) {
    }

    public void f(SSLSocket sSLSocket, String str, List list) {
    }

    public void g(Socket socket, InetSocketAddress inetSocketAddress, int i16) throws IOException {
        socket.connect(inetSocketAddress, i16);
    }

    public SSLContext h() {
        if ("1.7".equals(System.getProperty("java.specification.version"))) {
            try {
                return SSLContext.getInstance("TLSv1.2");
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        try {
            return SSLContext.getInstance("TLS");
        } catch (NoSuchAlgorithmException e16) {
            throw new IllegalStateException("No TLS provider", e16);
        }
    }

    public String i(SSLSocket sSLSocket) {
        return null;
    }

    public Object j(String str) {
        if (f424771b.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean k(String str) {
        return true;
    }

    public void l(int i16, String str, Throwable th6) {
        f424771b.log(i16 == 5 ? Level.WARNING : Level.INFO, str, th6);
    }

    public void m(String str, Object obj) {
        if (obj == null) {
            str = str + " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);";
        }
        l(5, str, (Throwable) obj);
    }

    public String toString() {
        return getClass().getSimpleName();
    }
}
