package v0;

import j1.p4;

/* loaded from: classes12.dex */
public final class a extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f377352d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ q f377353e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f377354f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f377355g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(d dVar, q qVar, di5.l lVar, kotlin.jvm.internal.c0 c0Var) {
        super(1);
        this.f377352d = dVar;
        this.f377353e = qVar;
        this.f377354f = lVar;
        this.f377355g = c0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        n animate = (n) obj;
        kotlin.jvm.internal.o.g(animate, "$this$animate");
        d dVar = this.f377352d;
        y1.f(animate, dVar.f377403c);
        Object objA = d.a(dVar, animate.b());
        boolean zB = kotlin.jvm.internal.o.b(objA, animate.b());
        di5.l lVar = this.f377354f;
        if (!zB) {
            ((p4) dVar.f377403c.f377582e).setValue(objA);
            ((p4) this.f377353e.f377582e).setValue(objA);
            if (lVar != null) {
                lVar.invoke(dVar);
            }
            animate.a();
            this.f377355g.f292771d = true;
        } else if (lVar != null) {
            lVar.invoke(dVar);
        }
        return oh5.f0.f319900a;
    }
}
