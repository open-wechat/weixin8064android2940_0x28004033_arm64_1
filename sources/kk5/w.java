package kk5;

/* loaded from: classes14.dex */
public abstract class w extends q2 {

    /* renamed from: b, reason: collision with root package name */
    public final q2 f291224b;

    public w(q2 substitution) {
        kotlin.jvm.internal.o.g(substitution, "substitution");
        this.f291224b = substitution;
    }

    @Override // kk5.q2
    public boolean a() {
        return this.f291224b.a();
    }

    @Override // kk5.q2
    public ui5.k c(ui5.k annotations) {
        kotlin.jvm.internal.o.g(annotations, "annotations");
        return this.f291224b.c(annotations);
    }

    @Override // kk5.q2
    public boolean e() {
        return this.f291224b.e();
    }

    @Override // kk5.q2
    public o0 f(o0 topLevelType, d3 position) {
        kotlin.jvm.internal.o.g(topLevelType, "topLevelType");
        kotlin.jvm.internal.o.g(position, "position");
        return this.f291224b.f(topLevelType, position);
    }
}
