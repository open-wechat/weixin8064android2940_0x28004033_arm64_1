package vj5;

/* loaded from: classes14.dex */
public final class e0 extends gi5.b {

    /* renamed from: b */
    public final /* synthetic */ g0 f383585b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e0(Object obj, g0 g0Var) {
        super(obj);
        this.f383585b = g0Var;
    }

    @Override // gi5.b
    public boolean c(ki5.v property, Object obj, Object obj2) {
        kotlin.jvm.internal.o.g(property, "property");
        if (this.f383585b.f383590a) {
            throw new IllegalStateException("Cannot modify readonly DescriptorRendererOptions");
        }
        return true;
    }
}
