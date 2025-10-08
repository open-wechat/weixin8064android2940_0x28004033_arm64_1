package pl5;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* loaded from: classes14.dex */
public final class a {

    /* renamed from: a */
    public final k0 f328419a;

    /* renamed from: b */
    public final b0 f328420b;

    /* renamed from: c */
    public final SocketFactory f328421c;

    /* renamed from: d */
    public final c f328422d;

    /* renamed from: e */
    public final List f328423e;

    /* renamed from: f */
    public final List f328424f;

    /* renamed from: g */
    public final ProxySelector f328425g;

    /* renamed from: h */
    public final Proxy f328426h;

    /* renamed from: i */
    public final SSLSocketFactory f328427i;

    /* renamed from: j */
    public final HostnameVerifier f328428j;

    /* renamed from: k */
    public final p f328429k;

    public a(String str, int i16, b0 b0Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, p pVar, c cVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        j0 j0Var = new j0();
        String str2 = sSLSocketFactory != null ? "https" : "http";
        if (str2.equalsIgnoreCase("http")) {
            j0Var.f328493a = "http";
        } else {
            if (!str2.equalsIgnoreCase("https")) {
                throw new IllegalArgumentException("unexpected scheme: ".concat(str2));
            }
            j0Var.f328493a = "https";
        }
        if (str == null) {
            throw new NullPointerException("host == null");
        }
        String strB = ql5.e.b(k0.j(str, 0, str.length(), false));
        if (strB == null) {
            throw new IllegalArgumentException("unexpected host: ".concat(str));
        }
        j0Var.f328496d = strB;
        if (i16 <= 0 || i16 > 65535) {
            throw new IllegalArgumentException("unexpected port: " + i16);
        }
        j0Var.f328497e = i16;
        this.f328419a = j0Var.a();
        if (b0Var == null) {
            throw new NullPointerException("dns == null");
        }
        this.f328420b = b0Var;
        if (socketFactory == null) {
            throw new NullPointerException("socketFactory == null");
        }
        this.f328421c = socketFactory;
        if (cVar == null) {
            throw new NullPointerException("proxyAuthenticator == null");
        }
        this.f328422d = cVar;
        if (list == null) {
            throw new NullPointerException("protocols == null");
        }
        this.f328423e = ql5.e.l(list);
        if (list2 == null) {
            throw new NullPointerException("connectionSpecs == null");
        }
        this.f328424f = ql5.e.l(list2);
        if (proxySelector == null) {
            throw new NullPointerException("proxySelector == null");
        }
        this.f328425g = proxySelector;
        this.f328426h = proxy;
        this.f328427i = sSLSocketFactory;
        this.f328428j = hostnameVerifier;
        this.f328429k = pVar;
    }

    public boolean a(a aVar) {
        return this.f328420b.equals(aVar.f328420b) && this.f328422d.equals(aVar.f328422d) && this.f328423e.equals(aVar.f328423e) && this.f328424f.equals(aVar.f328424f) && this.f328425g.equals(aVar.f328425g) && ql5.e.i(this.f328426h, aVar.f328426h) && ql5.e.i(this.f328427i, aVar.f328427i) && ql5.e.i(this.f328428j, aVar.f328428j) && ql5.e.i(this.f328429k, aVar.f328429k) && this.f328419a.f328510e == aVar.f328419a.f328510e;
    }

    public boolean equals(Object obj) {
        if (obj instanceof a) {
            a aVar = (a) obj;
            if (this.f328419a.equals(aVar.f328419a) && a(aVar)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = (((((((((((u5.CTRL_INDEX + this.f328419a.hashCode()) * 31) + this.f328420b.hashCode()) * 31) + this.f328422d.hashCode()) * 31) + this.f328423e.hashCode()) * 31) + this.f328424f.hashCode()) * 31) + this.f328425g.hashCode()) * 31;
        Proxy proxy = this.f328426h;
        int iHashCode2 = (iHashCode + (proxy != null ? proxy.hashCode() : 0)) * 31;
        SSLSocketFactory sSLSocketFactory = this.f328427i;
        int iHashCode3 = (iHashCode2 + (sSLSocketFactory != null ? sSLSocketFactory.hashCode() : 0)) * 31;
        HostnameVerifier hostnameVerifier = this.f328428j;
        int iHashCode4 = (iHashCode3 + (hostnameVerifier != null ? hostnameVerifier.hashCode() : 0)) * 31;
        p pVar = this.f328429k;
        return iHashCode4 + (pVar != null ? pVar.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("Address{");
        k0 k0Var = this.f328419a;
        sb6.append(k0Var.f328509d);
        sb6.append(":");
        sb6.append(k0Var.f328510e);
        Proxy proxy = this.f328426h;
        if (proxy != null) {
            sb6.append(", proxy=");
            sb6.append(proxy);
        } else {
            sb6.append(", proxySelector=");
            sb6.append(this.f328425g);
        }
        sb6.append("}");
        return sb6.toString();
    }
}
