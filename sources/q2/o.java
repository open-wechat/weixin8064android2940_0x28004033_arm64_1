package q2;

/* loaded from: classes12.dex */
public final class o extends p0 implements s1 {

    /* renamed from: h */
    public x1.f f332447h;

    /* renamed from: i */
    public final x1.b f332448i;

    /* renamed from: m */
    public boolean f332449m;

    /* renamed from: n */
    public final di5.a f332450n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(c1 layoutNodeWrapper, x1.h modifier) {
        super(layoutNodeWrapper, modifier);
        kotlin.jvm.internal.o.g(layoutNodeWrapper, "layoutNodeWrapper");
        kotlin.jvm.internal.o.g(modifier, "modifier");
        x1.h hVar = (x1.h) this.f332454e;
        this.f332447h = hVar instanceof x1.f ? (x1.f) hVar : null;
        this.f332448i = new m(this, layoutNodeWrapper);
        this.f332449m = true;
        this.f332450n = new n(this);
    }

    @Override // q2.p0
    public void a() {
        x1.h hVar = (x1.h) this.f332454e;
        this.f332447h = hVar instanceof x1.f ? (x1.f) hVar : null;
        this.f332449m = true;
        this.f332456g = true;
    }

    public final void c(a2.u canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        c1 c1Var = this.f332453d;
        long jB = i3.r.b(c1Var.f316014f);
        x1.f fVar = this.f332447h;
        w wVar = c1Var.f332354h;
        if (fVar != null && this.f332449m) {
            q0.a(wVar).getSnapshotObserver().a(this, l.f332415d, this.f332450n);
        }
        wVar.getClass();
        o0 sharedDrawScope = q0.a(wVar).getSharedDrawScope();
        o oVar = sharedDrawScope.f332452e;
        sharedDrawScope.f332452e = this;
        o2.w0 w0VarC0 = c1Var.c0();
        i3.s layoutDirection = c1Var.c0().getLayoutDirection();
        c2.c cVar = sharedDrawScope.f332451d;
        c2.a aVar = cVar.f19073d;
        i3.f fVar2 = aVar.f19067a;
        i3.s sVar = aVar.f19068b;
        a2.u uVar = aVar.f19069c;
        long j16 = aVar.f19070d;
        kotlin.jvm.internal.o.g(w0VarC0, "<set-?>");
        aVar.f19067a = w0VarC0;
        kotlin.jvm.internal.o.g(layoutDirection, "<set-?>");
        aVar.f19068b = layoutDirection;
        aVar.f19069c = canvas;
        aVar.f19070d = jB;
        canvas.c();
        ((x1.h) this.f332454e).y(sharedDrawScope);
        canvas.b();
        c2.a aVar2 = cVar.f19073d;
        aVar2.getClass();
        kotlin.jvm.internal.o.g(fVar2, "<set-?>");
        aVar2.f19067a = fVar2;
        kotlin.jvm.internal.o.g(sVar, "<set-?>");
        aVar2.f19068b = sVar;
        kotlin.jvm.internal.o.g(uVar, "<set-?>");
        aVar2.f19069c = uVar;
        aVar2.f19070d = j16;
        sharedDrawScope.f332452e = oVar;
    }

    @Override // q2.s1
    public boolean isValid() {
        return this.f332453d.m0();
    }
}
