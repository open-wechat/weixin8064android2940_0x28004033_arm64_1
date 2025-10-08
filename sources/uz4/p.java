package uz4;

import pp2.xa;
import wq4.ns0;
import wq4.z92;

/* loaded from: classes9.dex */
public final class p implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f377259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f377260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f377261f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377262g;

    public p(f0 f0Var, i iVar, String str, nx4.c cVar) {
        this.f377259d = f0Var;
        this.f377260e = iVar;
        this.f377261f = str;
        this.f377262g = cVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        z92 req = (z92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        f0.b(this.f377259d, ret, this.f377260e, this.f377261f, this.f377262g);
    }
}
