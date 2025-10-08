package qk5;

/* loaded from: classes14.dex */
public final class r0 extends v0 {

    /* renamed from: b, reason: collision with root package name */
    public final int f337839b;

    public r0(int i16) {
        StringBuilder sb6 = new StringBuilder("must have at least ");
        sb6.append(i16);
        sb6.append(" value parameter");
        sb6.append(i16 > 1 ? "s" : "");
        super(sb6.toString(), null);
        this.f337839b = i16;
    }

    @Override // qk5.i
    public boolean a(ti5.n0 functionDescriptor) {
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        return functionDescriptor.V().size() >= this.f337839b;
    }
}
