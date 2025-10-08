package kk5;

/* loaded from: classes14.dex */
public abstract class y extends x {

    /* renamed from: e, reason: collision with root package name */
    public final z0 f291229e;

    public y(z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        this.f291229e = delegate;
    }

    @Override // kk5.z0
    /* renamed from: D0 */
    public z0 A0(boolean z16) {
        return z16 == x0() ? this : this.f291229e.A0(z16).C0(v0());
    }

    @Override // kk5.z0
    /* renamed from: E0 */
    public z0 C0(r1 newAttributes) {
        kotlin.jvm.internal.o.g(newAttributes, "newAttributes");
        return newAttributes != v0() ? new b1(this, newAttributes) : this;
    }

    @Override // kk5.x
    public z0 F0() {
        return this.f291229e;
    }
}
