package kk5;

/* loaded from: classes14.dex */
public final class a0 extends q2 {

    /* renamed from: b, reason: collision with root package name */
    public final q2 f291112b;

    /* renamed from: c, reason: collision with root package name */
    public final q2 f291113c;

    public a0(q2 q2Var, q2 q2Var2, kotlin.jvm.internal.i iVar) {
        this.f291112b = q2Var;
        this.f291113c = q2Var2;
    }

    @Override // kk5.q2
    public boolean a() {
        return this.f291112b.a() || this.f291113c.a();
    }

    @Override // kk5.q2
    public boolean b() {
        return this.f291112b.b() || this.f291113c.b();
    }

    @Override // kk5.q2
    public ui5.k c(ui5.k annotations) {
        kotlin.jvm.internal.o.g(annotations, "annotations");
        return this.f291113c.c(this.f291112b.c(annotations));
    }

    @Override // kk5.q2
    public l2 d(o0 key) {
        kotlin.jvm.internal.o.g(key, "key");
        l2 l2VarD = this.f291112b.d(key);
        return l2VarD == null ? this.f291113c.d(key) : l2VarD;
    }

    @Override // kk5.q2
    public o0 f(o0 topLevelType, d3 position) {
        kotlin.jvm.internal.o.g(topLevelType, "topLevelType");
        kotlin.jvm.internal.o.g(position, "position");
        return this.f291113c.f(this.f291112b.f(topLevelType, position), position);
    }
}
