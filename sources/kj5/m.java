package kj5;

import kk5.b3;
import kk5.c3;
import kk5.r1;
import kk5.z2;

/* loaded from: classes14.dex */
public final class m extends kk5.x implements kk5.w0 {

    /* renamed from: e, reason: collision with root package name */
    public final kk5.z0 f290761e;

    public m(kk5.z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f290761e = delegate;
    }

    @Override // kk5.z0, kk5.c3
    public c3 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return new m(this.f290761e.C0(newAttributes));
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public kk5.z0 A0(boolean z16) {
        return z16 ? this.f290761e.A0(true) : this;
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public kk5.z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return new m(this.f290761e.C0(newAttributes));
    }

    @Override // kk5.x
    public kk5.z0 F0() {
        return this.f290761e;
    }

    @Override // kk5.x
    public kk5.x H0(kk5.z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        return new m(delegate);
    }

    public final kk5.z0 I0(kk5.z0 z0Var) {
        kk5.z0 z0VarA0 = z0Var.A0(false);
        return !z2.g(z0Var) ? z0VarA0 : new m(z0VarA0);
    }

    @Override // kk5.s
    public boolean s0() {
        return true;
    }

    @Override // kk5.s
    public kk5.o0 v(kk5.o0 replacement) {
        kotlin.jvm.internal.o.g(replacement, "replacement");
        c3 c3VarZ0 = replacement.z0();
        kotlin.jvm.internal.o.g(c3VarZ0, "<this>");
        if (!z2.g(c3VarZ0) && !z2.f(c3VarZ0)) {
            return c3VarZ0;
        }
        if (c3VarZ0 instanceof kk5.z0) {
            return I0((kk5.z0) c3VarZ0);
        }
        if (c3VarZ0 instanceof kk5.e0) {
            kk5.e0 e0Var = (kk5.e0) c3VarZ0;
            return b3.c(kk5.r0.a(I0(e0Var.f291144e), I0(e0Var.f291145f)), b3.a(c3VarZ0));
        }
        throw new IllegalStateException(("Incorrect type: " + c3VarZ0).toString());
    }

    @Override // kk5.x, kk5.o0
    public boolean x0() {
        return false;
    }
}
