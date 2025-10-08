package qk5;

/* loaded from: classes14.dex */
public abstract class o0 implements i {

    /* renamed from: a, reason: collision with root package name */
    public final di5.l f337828a;

    /* renamed from: b, reason: collision with root package name */
    public final String f337829b;

    public o0(String str, di5.l lVar, kotlin.jvm.internal.i iVar) {
        this.f337828a = lVar;
        this.f337829b = "must return " + str;
    }

    @Override // qk5.i
    public boolean a(ti5.n0 functionDescriptor) {
        kotlin.jvm.internal.o.g(functionDescriptor, "functionDescriptor");
        return kotlin.jvm.internal.o.b(functionDescriptor.getReturnType(), this.f337828a.invoke(ak5.f.e(functionDescriptor)));
    }

    @Override // qk5.i
    public String b(ti5.n0 n0Var) {
        return h.a(this, n0Var);
    }

    @Override // qk5.i
    public String getDescription() {
        return this.f337829b;
    }
}
