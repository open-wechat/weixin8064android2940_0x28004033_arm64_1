package kk5;

import java.util.List;

/* loaded from: classes14.dex */
public final class a1 extends z0 {

    /* renamed from: e, reason: collision with root package name */
    public final c2 f291114e;

    /* renamed from: f, reason: collision with root package name */
    public final List f291115f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f291116g;

    /* renamed from: h, reason: collision with root package name */
    public final dk5.s f291117h;

    /* renamed from: i, reason: collision with root package name */
    public final di5.l f291118i;

    public a1(c2 constructor, List arguments, boolean z16, dk5.s memberScope, di5.l refinedTypeFactory) {
        kotlin.jvm.internal.o.g(constructor, "constructor");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        kotlin.jvm.internal.o.g(memberScope, "memberScope");
        kotlin.jvm.internal.o.g(refinedTypeFactory, "refinedTypeFactory");
        this.f291114e = constructor;
        this.f291115f = arguments;
        this.f291116g = z16;
        this.f291117h = memberScope;
        this.f291118i = refinedTypeFactory;
        if (!(memberScope instanceof mk5.h) || (memberScope instanceof mk5.n)) {
            return;
        }
        throw new IllegalStateException("SimpleTypeImpl should not be created for error type: " + memberScope + '\n' + constructor);
    }

    @Override // kk5.c3
    /* renamed from: B0 */
    public c3 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        z0 z0Var = (z0) this.f291118i.invoke(kotlinTypeRefiner);
        return z0Var == null ? this : z0Var;
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        return z16 == this.f291116g ? this : z16 ? new x0(this) : new v0(this);
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return newAttributes.isEmpty() ? this : new b1(this, newAttributes);
    }

    @Override // kk5.o0
    public dk5.s U() {
        return this.f291117h;
    }

    @Override // kk5.o0
    public List u0() {
        return this.f291115f;
    }

    @Override // kk5.o0
    public r1 v0() {
        r1.f291205e.getClass();
        return r1.f291206f;
    }

    @Override // kk5.o0
    public c2 w0() {
        return this.f291114e;
    }

    @Override // kk5.o0
    public boolean x0() {
        return this.f291116g;
    }

    @Override // kk5.o0
    public o0 y0(lk5.l kotlinTypeRefiner) {
        kotlin.jvm.internal.o.g(kotlinTypeRefiner, "kotlinTypeRefiner");
        z0 z0Var = (z0) this.f291118i.invoke(kotlinTypeRefiner);
        return z0Var == null ? this : z0Var;
    }
}
