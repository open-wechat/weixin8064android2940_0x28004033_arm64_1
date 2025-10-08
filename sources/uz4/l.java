package uz4;

import pp2.xa;
import wq4.ns0;
import wq4.p92;

/* loaded from: classes9.dex */
public final class l implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f377245d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f377246e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f377247f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377248g;

    public l(f0 f0Var, i iVar, String str, nx4.c cVar) {
        this.f377245d = f0Var;
        this.f377246e = iVar;
        this.f377247f = str;
        this.f377248g = cVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        p92 req = (p92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        f0.c(this.f377245d, ret, this.f377246e, this.f377247f, this.f377248g);
    }
}
