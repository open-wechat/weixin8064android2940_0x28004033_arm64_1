package pl5;

import com.tencent.mm.plugin.appbrand.jsapi.u5;
import java.net.InetSocketAddress;
import java.net.Proxy;

/* loaded from: classes14.dex */
public final class d1 {

    /* renamed from: a, reason: collision with root package name */
    public final a f328450a;

    /* renamed from: b, reason: collision with root package name */
    public final Proxy f328451b;

    /* renamed from: c, reason: collision with root package name */
    public final InetSocketAddress f328452c;

    public d1(a aVar, Proxy proxy, InetSocketAddress inetSocketAddress) {
        if (aVar == null) {
            throw new NullPointerException("address == null");
        }
        if (proxy == null) {
            throw new NullPointerException("proxy == null");
        }
        if (inetSocketAddress == null) {
            throw new NullPointerException("inetSocketAddress == null");
        }
        this.f328450a = aVar;
        this.f328451b = proxy;
        this.f328452c = inetSocketAddress;
    }

    public boolean equals(Object obj) {
        if (obj instanceof d1) {
            d1 d1Var = (d1) obj;
            if (d1Var.f328450a.equals(this.f328450a) && d1Var.f328451b.equals(this.f328451b) && d1Var.f328452c.equals(this.f328452c)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return ((((u5.CTRL_INDEX + this.f328450a.hashCode()) * 31) + this.f328451b.hashCode()) * 31) + this.f328452c.hashCode();
    }

    public String toString() {
        return "Route{" + this.f328452c + "}";
    }
}
