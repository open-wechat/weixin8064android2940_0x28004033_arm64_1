package gj5;

import ti5.x1;

/* loaded from: classes14.dex */
public final class i0 extends wi5.z0 {

    /* renamed from: s */
    public static final /* synthetic */ ki5.v[] f247627s = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(i0.class), "binaryClasses", "getBinaryClasses$descriptors_jvm()Ljava/util/Map;")), kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(i0.class), "partToFacade", "getPartToFacade()Ljava/util/HashMap;"))};

    /* renamed from: m */
    public final jj5.r f247628m;

    /* renamed from: n */
    public final fj5.l f247629n;

    /* renamed from: o */
    public final jk5.x f247630o;

    /* renamed from: p */
    public final g f247631p;

    /* renamed from: q */
    public final jk5.x f247632q;

    /* renamed from: r */
    public final ui5.k f247633r;

    /* JADX WARN: Illegal instructions before constructor call */
    public i0(fj5.l outerContext, jj5.r jPackage) {
        kotlin.jvm.internal.o.g(outerContext, "outerContext");
        kotlin.jvm.internal.o.g(jPackage, "jPackage");
        fj5.d dVar = outerContext.f229900a;
        super(dVar.f229880o, ((zi5.h0) jPackage).f445123a);
        this.f247628m = jPackage;
        fj5.l lVarA = fj5.c.a(outerContext, this, null, 0, 6, null);
        this.f247629n = lVarA;
        kotlin.jvm.internal.o.g(dVar.f229869d.c().f248010c, "<this>");
        rj5.g gVar = rj5.g.f346667g;
        fj5.d dVar2 = lVarA.f229900a;
        this.f247630o = ((jk5.u) dVar2.f229866a).b(new f0(this));
        this.f247631p = new g(lVarA, jPackage, this);
        h0 h0Var = new h0(this);
        ph5.p0 p0Var = ph5.p0.f327427d;
        jk5.c0 c0Var = dVar2.f229866a;
        jk5.u uVar = (jk5.u) c0Var;
        uVar.getClass();
        this.f247632q = new jk5.e(uVar, uVar, h0Var, p0Var);
        this.f247633r = dVar2.f229887v.f24312c ? ui5.i.f373303a : fj5.i.a(lVarA, jPackage);
        ((jk5.u) c0Var).b(new g0(this));
    }

    @Override // ti5.d1
    public dk5.s U() {
        return this.f247631p;
    }

    @Override // ui5.b, ui5.a
    public ui5.k getAnnotations() {
        return this.f247633r;
    }

    @Override // wi5.z0, wi5.w, ti5.p
    public x1 getSource() {
        return new lj5.r0(this);
    }

    @Override // wi5.z0, wi5.v
    public String toString() {
        return "Lazy Java package fragment: " + this.f392461h + " of module " + this.f247629n.f229900a.f229880o;
    }
}
