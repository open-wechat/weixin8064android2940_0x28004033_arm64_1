package ia1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes8.dex */
public class y0 implements X509TrustManager {

    /* renamed from: c, reason: collision with root package name */
    public final KeyStore f268888c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f268889d;

    /* renamed from: g, reason: collision with root package name */
    public X509Certificate[] f268892g;

    /* renamed from: e, reason: collision with root package name */
    public List f268890e = null;

    /* renamed from: f, reason: collision with root package name */
    public KeyStore f268891f = null;

    /* renamed from: a, reason: collision with root package name */
    public final LinkedList f268886a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public final LinkedList f268887b = new LinkedList();

    public y0(boolean z16) throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException {
        this.f268889d = z16;
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            this.f268888c = keyStore;
            keyStore.load(null, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandX509TrustManager", e16, "Exception: Local KeyStore init failed", new Object[0]);
        }
    }

    public void a() throws NoSuchAlgorithmException, KeyStoreException {
        LinkedList linkedList = this.f268886a;
        boolean z16 = x8.f182599a;
        System.currentTimeMillis();
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init((KeyStore) null);
            TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
            int i16 = 0;
            while (trustManagers != null) {
                if (i16 >= trustManagers.length) {
                    break;
                }
                linkedList.add((X509TrustManager) trustManagers[i16]);
                i16++;
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AppBrandX509TrustManager", e16, "Exception: init SystemTrustManager", new Object[0]);
        }
        LinkedList linkedList2 = this.f268887b;
        KeyStore keyStore = this.f268888c;
        if (keyStore != null) {
            try {
                TrustManagerFactory trustManagerFactory2 = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory2.init(keyStore);
                TrustManager[] trustManagers2 = trustManagerFactory2.getTrustManagers();
                int i17 = 0;
                while (trustManagers2 != null) {
                    if (i17 >= trustManagers2.length) {
                        break;
                    }
                    linkedList2.add((X509TrustManager) trustManagers2[i17]);
                    i17++;
                }
            } catch (Exception e17) {
                m2.n("MicroMsg.AppBrandX509TrustManager", e17, "Exception: init LocalTrustManager", new Object[0]);
            }
        }
        ArrayList arrayList = new ArrayList();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            X509Certificate[] acceptedIssuers = ((X509TrustManager) it.next()).getAcceptedIssuers();
            if (acceptedIssuers != null) {
                arrayList.addAll(Arrays.asList(acceptedIssuers));
            }
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        Iterator it5 = linkedList2.iterator();
        while (it5.hasNext()) {
            X509Certificate[] acceptedIssuers2 = ((X509TrustManager) it5.next()).getAcceptedIssuers();
            if (acceptedIssuers2 != null) {
                arrayList.addAll(Arrays.asList(acceptedIssuers2));
            }
        }
        long jCurrentTimeMillis3 = System.currentTimeMillis();
        X509Certificate[] x509CertificateArr = new X509Certificate[arrayList.size()];
        this.f268892g = x509CertificateArr;
        this.f268892g = (X509Certificate[]) arrayList.toArray(x509CertificateArr);
        m2.j("MicroMsg.AppBrandX509TrustManager", "initAcceptedIssuers: %d, %d, %d", Long.valueOf(jCurrentTimeMillis2 - jCurrentTimeMillis), Long.valueOf(jCurrentTimeMillis3 - jCurrentTimeMillis2), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis3));
        System.currentTimeMillis();
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        throw new CertificateException("Client Certification not supported");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0303  */
    /* JADX WARN: Type inference failed for: r8v26, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v8, types: [java.util.Iterator] */
    @Override // javax.net.ssl.X509TrustManager
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void checkServerTrusted(java.security.cert.X509Certificate[] r25, java.lang.String r26) {
        /*
            Method dump skipped, instructions count: 823
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ia1.y0.checkServerTrusted(java.security.cert.X509Certificate[], java.lang.String):void");
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return this.f268892g;
    }
}
