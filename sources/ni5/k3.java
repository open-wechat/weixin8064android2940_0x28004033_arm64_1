package ni5;

/* loaded from: classes14.dex */
public abstract class k3 extends h3 implements ki5.q {

    /* renamed from: o */
    public static final /* synthetic */ ki5.v[] f311703o = {kotlin.jvm.internal.i0.e(new kotlin.jvm.internal.a0(kotlin.jvm.internal.i0.a(k3.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;"))};

    /* renamed from: m */
    public final c4 f311704m = f4.a(new j3(this));

    /* renamed from: n */
    public final oh5.g f311705n = oh5.h.b(oh5.i.f319904e, new i3(this));

    public boolean equals(Object obj) {
        return (obj instanceof k3) && kotlin.jvm.internal.o.b(q(), ((k3) obj).q());
    }

    @Override // ki5.c
    public String getName() {
        return "<get-" + q().f311752n + '>';
    }

    public int hashCode() {
        return q().hashCode();
    }

    @Override // ni5.k0
    public oi5.k i() {
        return (oi5.k) this.f311705n.getValue();
    }

    @Override // ni5.k0
    public ti5.d l() {
        ki5.v vVar = f311703o[0];
        Object objInvoke = this.f311704m.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return (ti5.p1) objInvoke;
    }

    @Override // ni5.h3
    public ti5.n1 p() {
        ki5.v vVar = f311703o[0];
        Object objInvoke = this.f311704m.invoke();
        kotlin.jvm.internal.o.f(objInvoke, "getValue(...)");
        return (ti5.p1) objInvoke;
    }

    public String toString() {
        return "getter of " + q();
    }
}
