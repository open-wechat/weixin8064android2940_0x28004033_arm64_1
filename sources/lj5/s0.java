package lj5;

import ti5.z1;

/* loaded from: classes14.dex */
public final class s0 implements ik5.z {

    /* renamed from: b, reason: collision with root package name */
    public final q0 f298478b;

    public s0(q0 binaryClass, gk5.f0 f0Var, boolean z16, ik5.y abiStability) {
        kotlin.jvm.internal.o.g(binaryClass, "binaryClass");
        kotlin.jvm.internal.o.g(abiStability, "abiStability");
        this.f298478b = binaryClass;
    }

    @Override // ik5.z
    public String a() {
        return "Class '" + ((yi5.g) this.f298478b).a().b().b() + '\'';
    }

    @Override // ti5.x1
    public z1 b() {
        return z1.f364937a;
    }

    public String toString() {
        return s0.class.getSimpleName() + ": " + this.f298478b;
    }
}
