package qk5;

/* loaded from: classes14.dex */
public final class u0 extends v0 {

    /* renamed from: b, reason: collision with root package name */
    public static final u0 f337845b = new u0();

    public u0() {
        super("must have a single value parameter", null);
    }

    @Override // qk5.i
    public boolean a(ti5.n0 functionDescriptor) {
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        return functionDescriptor.V().size() == 1;
    }
}
