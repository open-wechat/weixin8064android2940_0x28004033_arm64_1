package pl5;

import java.net.Proxy;
import java.net.ProxySelector;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* loaded from: classes14.dex */
public class q0 implements Cloneable, m {
    public static final List I = ql5.e.m(r0.HTTP_2, r0.HTTP_1_1);

    /* renamed from: J */
    public static final List f328561J = ql5.e.m(v.f328633e, v.f328634f);
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final int D;
    public final int E;
    public final int F;
    public final int G;
    public final int H;

    /* renamed from: d */
    public final z f328562d;

    /* renamed from: e */
    public final Proxy f328563e;

    /* renamed from: f */
    public final List f328564f;

    /* renamed from: g */
    public final List f328565g;

    /* renamed from: h */
    public final List f328566h;

    /* renamed from: i */
    public final List f328567i;

    /* renamed from: m */
    public final e0 f328568m;

    /* renamed from: n */
    public final ProxySelector f328569n;

    /* renamed from: o */
    public final y f328570o;

    /* renamed from: p */
    public final j f328571p;

    /* renamed from: q */
    public final rl5.m f328572q;

    /* renamed from: r */
    public final SocketFactory f328573r;

    /* renamed from: s */
    public final SSLSocketFactory f328574s;

    /* renamed from: t */
    public final zl5.c f328575t;

    /* renamed from: u */
    public final HostnameVerifier f328576u;

    /* renamed from: v */
    public final p f328577v;

    /* renamed from: w */
    public final c f328578w;

    /* renamed from: x */
    public final c f328579x;

    /* renamed from: y */
    public final t f328580y;

    /* renamed from: z */
    public final b0 f328581z;

    static {
        ql5.a.f338032a = new o0();
    }

    public q0(p0 p0Var) throws NoSuchAlgorithmException, KeyStoreException, KeyManagementException {
        boolean z16;
        this.f328562d = p0Var.f328535a;
        this.f328563e = p0Var.f328536b;
        this.f328564f = p0Var.f328537c;
        List list = p0Var.f328538d;
        this.f328565g = list;
        this.f328566h = ql5.e.l(p0Var.f328539e);
        this.f328567i = ql5.e.l(p0Var.f328540f);
        this.f328568m = p0Var.f328541g;
        this.f328569n = p0Var.f328542h;
        this.f328570o = p0Var.f328543i;
        this.f328571p = p0Var.f328544j;
        this.f328572q = p0Var.f328545k;
        this.f328573r = p0Var.f328546l;
        Iterator it = list.iterator();
        loop0: while (true) {
            z16 = false;
            while (it.hasNext()) {
                z16 = (z16 || ((v) it.next()).f328635a) ? true : z16;
            }
        }
        SSLSocketFactory sSLSocketFactory = p0Var.f328547m;
        if (sSLSocketFactory == null && z16) {
            try {
                TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
                trustManagerFactory.init((KeyStore) null);
                TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
                if (trustManagers.length == 1) {
                    TrustManager trustManager = trustManagers[0];
                    if (trustManager instanceof X509TrustManager) {
                        X509TrustManager x509TrustManager = (X509TrustManager) trustManager;
                        try {
                            xl5.k kVar = xl5.k.f424770a;
                            SSLContext sSLContextH = kVar.h();
                            sSLContextH.init(null, new TrustManager[]{x509TrustManager}, null);
                            this.f328574s = sSLContextH.getSocketFactory();
                            this.f328575t = kVar.c(x509TrustManager);
                        } catch (GeneralSecurityException e16) {
                            throw ql5.e.a("No System TLS", e16);
                        }
                    }
                }
                throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
            } catch (GeneralSecurityException e17) {
                throw ql5.e.a("No System TLS", e17);
            }
        }
        this.f328574s = sSLSocketFactory;
        this.f328575t = p0Var.f328548n;
        SSLSocketFactory sSLSocketFactory2 = this.f328574s;
        if (sSLSocketFactory2 != null) {
            xl5.k.f424770a.e(sSLSocketFactory2);
        }
        this.f328576u = p0Var.f328549o;
        zl5.c cVar = this.f328575t;
        p pVar = p0Var.f328550p;
        this.f328577v = ql5.e.i(pVar.f328534b, cVar) ? pVar : new p(pVar.f328533a, cVar);
        this.f328578w = p0Var.f328551q;
        this.f328579x = p0Var.f328552r;
        this.f328580y = p0Var.f328553s;
        this.f328581z = p0Var.f328554t;
        this.A = p0Var.f328555u;
        this.B = p0Var.f328556v;
        this.C = p0Var.f328557w;
        this.D = p0Var.f328558x;
        this.E = p0Var.f328559y;
        this.F = p0Var.f328560z;
        this.G = p0Var.A;
        this.H = p0Var.B;
        if (this.f328566h.contains(null)) {
            throw new IllegalStateException("Null interceptor: " + this.f328566h);
        }
        if (this.f328567i.contains(null)) {
            throw new IllegalStateException("Null network interceptor: " + this.f328567i);
        }
    }

    @Override // pl5.m
    public n a(w0 w0Var) {
        u0 u0Var = new u0(this, w0Var, false);
        u0Var.f328629g = ((d0) this.f328568m).f328449a;
        return u0Var;
    }
}
