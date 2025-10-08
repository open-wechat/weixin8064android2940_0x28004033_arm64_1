package j71;

import java.security.cert.X509Certificate;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes8.dex */
public class j implements X509TrustManager {
    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
        g.p(3, "SSLUtil", "checkClientTrusted", null);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
        if (e71.a.a().f219493b) {
            int i16 = 0;
            while (i16 < x509CertificateArr.length) {
                X509Certificate x509Certificate = x509CertificateArr[i16];
                StringBuilder sb6 = new StringBuilder(" Server certificate ");
                i16++;
                sb6.append(i16);
                sb6.append(":");
                g.p(3, "SSLUtil", sb6.toString(), null);
                g.p(3, "SSLUtil", "  Subject DN: " + x509Certificate.getSubjectX500Principal(), null);
                g.p(3, "SSLUtil", "  Issuer DN: " + x509Certificate.getIssuerX500Principal(), null);
                g.p(3, "SSLUtil", "  Signature Algorithm: " + x509Certificate.getSigAlgName(), null);
                g.p(3, "SSLUtil", "  Valid from: " + x509Certificate.getNotBefore(), null);
                g.p(3, "SSLUtil", "  Valid until: " + x509Certificate.getNotAfter(), null);
                g.p(3, "SSLUtil", "  Serial #: " + x509Certificate.getSerialNumber().toString(16), null);
            }
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }
}
