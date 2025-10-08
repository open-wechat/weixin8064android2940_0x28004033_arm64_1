package uz4;

import pp2.xa;
import wq4.ns0;
import wq4.p92;

/* loaded from: classes9.dex */
public final class o implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f377255d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f377256e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f377257f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377258g;

    public o(f0 f0Var, i iVar, String str, nx4.c cVar) {
        this.f377255d = f0Var;
        this.f377256e = iVar;
        this.f377257f = str;
        this.f377258g = cVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        p92 req = (p92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        f0.b(this.f377255d, ret, this.f377256e, this.f377257f, this.f377258g);
    }
}
