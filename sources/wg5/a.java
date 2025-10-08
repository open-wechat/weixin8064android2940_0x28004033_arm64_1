package wg5;

import android.net.http.X509TrustManagerExtensions;
import android.text.TextUtils;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.regex.Pattern;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import javax.security.auth.x500.X500Principal;

/* loaded from: classes8.dex */
public final class a implements X509TrustManager {

    /* renamed from: a, reason: collision with root package name */
    public final X509TrustManager f391933a;

    /* renamed from: b, reason: collision with root package name */
    public final X509TrustManagerExtensions f391934b;

    /* renamed from: c, reason: collision with root package name */
    public final String f391935c;

    public a(String str) throws NoSuchAlgorithmException, KeyStoreException {
        this.f391934b = null;
        this.f391935c = str;
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 0) {
            throw new NoSuchAlgorithmException("no trust manager found");
        }
        X509TrustManager x509TrustManager = (X509TrustManager) trustManagers[0];
        this.f391933a = x509TrustManager;
        this.f391934b = new X509TrustManagerExtensions(x509TrustManager);
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        X509TrustManager x509TrustManager = this.f391933a;
        if (x509TrustManager != null) {
            x509TrustManager.checkClientTrusted(x509CertificateArr, str);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        boolean z16;
        String str2 = this.f391935c;
        X509TrustManagerExtensions x509TrustManagerExtensions = this.f391934b;
        if (x509TrustManagerExtensions != null) {
            x509TrustManagerExtensions.checkServerTrusted(x509CertificateArr, str, "");
        } else {
            X509TrustManager x509TrustManager = this.f391933a;
            if (x509TrustManager != null) {
                x509TrustManager.checkServerTrusted(x509CertificateArr, str);
            }
        }
        boolean z17 = false;
        try {
            X500Principal issuerX500Principal = x509CertificateArr[0].getIssuerX500Principal();
            ArrayList arrayList = new ArrayList(0);
            arrayList.add(".*(GeoTrust|VeriSign|Symantec|GlobalSign|Entrust|Thawte|DigiCert).*");
            if (!TextUtils.isEmpty(str2)) {
                arrayList.add(str2);
            }
            int i16 = 0;
            while (true) {
                if (i16 >= arrayList.size()) {
                    z16 = false;
                    break;
                } else {
                    if (Pattern.compile((String) arrayList.get(i16), 2).matcher(issuerX500Principal.getName()).matches()) {
                        z16 = true;
                        break;
                    }
                    i16++;
                }
            }
            if (!z16) {
                throw new CertificateException();
            }
            X500Principal subjectX500Principal = x509CertificateArr[0].getSubjectX500Principal();
            ArrayList arrayList2 = new ArrayList(0);
            arrayList2.add(".*CN=.*(\\.95516\\.com|\\.chinaunionpay\\.com|\\.unionpay\\.com|\\.unionpaysecure\\.com|\\.95516\\.net)(,.*|$)");
            int i17 = 0;
            while (true) {
                if (i17 >= arrayList2.size()) {
                    break;
                }
                if (Pattern.compile((String) arrayList2.get(i17), 2).matcher(subjectX500Principal.getName()).matches()) {
                    z17 = true;
                    break;
                }
                i17++;
            }
            if (!z17) {
                throw new CertificateException();
            }
        } catch (Exception unused) {
            throw new CertificateException();
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public final X509Certificate[] getAcceptedIssuers() {
        return this.f391933a.getAcceptedIssuers();
    }
}
