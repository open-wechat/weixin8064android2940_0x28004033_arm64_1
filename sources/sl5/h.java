package sl5;

import java.io.IOException;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import pl5.d1;
import pl5.f0;
import pl5.k0;
import pl5.n;

/* loaded from: classes14.dex */
public final class h {

    /* renamed from: a */
    public final pl5.a f357294a;

    /* renamed from: b */
    public final e f357295b;

    /* renamed from: c */
    public final f0 f357296c;

    /* renamed from: d */
    public List f357297d;

    /* renamed from: e */
    public int f357298e;

    /* renamed from: f */
    public List f357299f = Collections.emptyList();

    /* renamed from: g */
    public final List f357300g = new ArrayList();

    public h(pl5.a aVar, e eVar, n nVar, f0 f0Var) {
        this.f357297d = Collections.emptyList();
        this.f357294a = aVar;
        this.f357295b = eVar;
        this.f357296c = f0Var;
        k0 k0Var = aVar.f328419a;
        Proxy proxy = aVar.f328426h;
        if (proxy != null) {
            this.f357297d = Collections.singletonList(proxy);
        } else {
            List<Proxy> listSelect = aVar.f328425g.select(k0Var.o());
            this.f357297d = (listSelect == null || listSelect.isEmpty()) ? ql5.e.m(Proxy.NO_PROXY) : ql5.e.l(listSelect);
        }
        this.f357298e = 0;
    }

    public void a(d1 d1Var, IOException iOException) {
        pl5.a aVar;
        ProxySelector proxySelector;
        if (d1Var.f328451b.type() != Proxy.Type.DIRECT && (proxySelector = (aVar = this.f357294a).f328425g) != null) {
            proxySelector.connectFailed(aVar.f328419a.o(), d1Var.f328451b.address(), iOException);
        }
        e eVar = this.f357295b;
        synchronized (eVar) {
            eVar.f357289a.add(d1Var);
        }
    }
}
