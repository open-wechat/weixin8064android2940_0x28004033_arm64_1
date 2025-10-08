package kk5;

/* loaded from: classes14.dex */
public final class b1 extends y {

    /* renamed from: f */
    public final r1 f291119f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b1(z0 delegate, r1 attributes) {
        super(delegate);
        kotlin.jvm.internal.o.g(delegate, "delegate");
        kotlin.jvm.internal.o.g(attributes, "attributes");
        this.f291119f = attributes;
    }

    @Override // kk5.x
    public x H0(z0 delegate) {
        kotlin.jvm.internal.o.g(delegate, "delegate");
        return new b1(delegate, this.f291119f);
    }

    @Override // kk5.x, kk5.o0
    public r1 v0() {
        return this.f291119f;
    }
}
