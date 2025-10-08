package wi5;

import ti5.x1;

/* loaded from: classes14.dex */
public abstract class z0 extends w implements ti5.d1 {

    /* renamed from: h, reason: collision with root package name */
    public final sj5.c f392461h;

    /* renamed from: i, reason: collision with root package name */
    public final String f392462i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(ti5.v0 module, sj5.c fqName) {
        super(module, ui5.i.f373303a, fqName.g(), x1.f364928a);
        kotlin.jvm.internal.o.g(module, "module");
        kotlin.jvm.internal.o.g(fqName, "fqName");
        int i16 = ui5.k.Z0;
        this.f392461h = fqName;
        this.f392462i = "package " + fqName + " of " + module;
    }

    @Override // ti5.m
    public Object D(ti5.o visitor, Object obj) {
        kotlin.jvm.internal.o.g(visitor, "visitor");
        return visitor.d(this, obj);
    }

    @Override // wi5.w, ti5.p
    public x1 getSource() {
        return x1.f364928a;
    }

    @Override // wi5.w, ti5.m
    /* renamed from: s0, reason: merged with bridge method [inline-methods] */
    public ti5.v0 e() {
        ti5.m mVarE = super.e();
        kotlin.jvm.internal.o.e(mVarE, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ModuleDescriptor");
        return (ti5.v0) mVarE;
    }

    @Override // wi5.v
    public String toString() {
        return this.f392462i;
    }
}
