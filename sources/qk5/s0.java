package qk5;

/* loaded from: classes14.dex */
public final class s0 extends v0 {

    /* renamed from: b, reason: collision with root package name */
    public final int f337841b;

    public s0(int i16) {
        super("must have exactly " + i16 + " value parameters", null);
        this.f337841b = i16;
    }

    @Override // qk5.i
    public boolean a(ti5.n0 functionDescriptor) {
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        return functionDescriptor.V().size() == this.f337841b;
    }
}
