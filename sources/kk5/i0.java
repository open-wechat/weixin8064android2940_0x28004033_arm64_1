package kk5;

/* loaded from: classes14.dex */
public final class i0 extends q2 {

    /* renamed from: b, reason: collision with root package name */
    public final ti5.e2[] f291164b;

    /* renamed from: c, reason: collision with root package name */
    public final l2[] f291165c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f291166d;

    public i0(ti5.e2[] parameters, l2[] arguments, boolean z16) {
        kotlin.jvm.internal.o.g(parameters, "parameters");
        kotlin.jvm.internal.o.g(arguments, "arguments");
        this.f291164b = parameters;
        this.f291165c = arguments;
        this.f291166d = z16;
    }

    @Override // kk5.q2
    public boolean b() {
        return this.f291166d;
    }

    @Override // kk5.q2
    public l2 d(o0 key) {
        kotlin.jvm.internal.o.g(key, "key");
        ti5.j jVarI = key.w0().i();
        ti5.e2 e2Var = jVarI instanceof ti5.e2 ? (ti5.e2) jVarI : null;
        if (e2Var == null) {
            return null;
        }
        int index = e2Var.getIndex();
        ti5.e2[] e2VarArr = this.f291164b;
        if (index >= e2VarArr.length || !kotlin.jvm.internal.o.b(e2VarArr[index].g(), e2Var.g())) {
            return null;
        }
        return this.f291165c[index];
    }

    @Override // kk5.q2
    public boolean e() {
        return this.f291165c.length == 0;
    }
}
