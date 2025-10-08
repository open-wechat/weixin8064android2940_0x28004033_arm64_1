package h25;

import b45.u5;
import java.util.List;
import nt0.u6;
import p53.s1;
import rd5.t0;
import wq4.zk0;

/* loaded from: classes3.dex */
public final class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f258569d;

    /* renamed from: e */
    public final /* synthetic */ zk0 f258570e;

    /* renamed from: f */
    public final /* synthetic */ e25.c f258571f;

    /* renamed from: g */
    public final /* synthetic */ g f258572g;

    /* renamed from: h */
    public final /* synthetic */ l43.k f258573h;

    /* renamed from: i */
    public final /* synthetic */ String f258574i;

    /* renamed from: m */
    public final /* synthetic */ Runnable f258575m;

    public d(List list, zk0 zk0Var, e25.c cVar, g gVar, l43.k kVar, String str, Runnable runnable) {
        this.f258569d = list;
        this.f258570e = zk0Var;
        this.f258571f = cVar;
        this.f258572g = gVar;
        this.f258573h = kVar;
        this.f258574i = str;
        this.f258575m = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (String str : this.f258569d) {
            u6 u6Var = new u6();
            u6Var.f314490e = this.f258570e.f416086h2;
            e25.c cVar = this.f258571f;
            u6Var.f314487b = cVar.f218075b;
            u6Var.f314488c = cVar.f218076c;
            ((u5) s1.a()).ya(this.f258572g.getActivity(), str, this.f258573h.f(), 0, "", "", u6Var);
            ((u5) s1.a()).ma(this.f258574i, str);
        }
        ((t0) t0.f344539d).B(new c(this.f258575m, this.f258572g));
    }
}
