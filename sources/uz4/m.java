package uz4;

import pp2.xa;
import wq4.ns0;
import wq4.z92;

/* loaded from: classes9.dex */
public final class m implements xa {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f377249d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i f377250e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f377251f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ nx4.c f377252g;

    public m(f0 f0Var, i iVar, String str, nx4.c cVar) {
        this.f377249d = f0Var;
        this.f377250e = iVar;
        this.f377251f = str;
        this.f377252g = cVar;
    }

    @Override // pp2.xa
    public void i5(Object obj, ns0 ret) {
        z92 req = (z92) obj;
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(ret, "ret");
        f0.c(this.f377249d, ret, this.f377250e, this.f377251f, this.f377252g);
    }
}
