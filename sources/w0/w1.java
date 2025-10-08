package w0;

/* loaded from: classes12.dex */
public final class w1 implements x1.h {

    /* renamed from: d, reason: collision with root package name */
    public final s1 f388082d;

    public w1(s1 indicationInstance) {
        kotlin.jvm.internal.o.g(indicationInstance, "indicationInstance");
        this.f388082d = indicationInstance;
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public v1.t p(v1.t other) {
        kotlin.jvm.internal.o.g(other, "other");
        return v1.q.a(this, other);
    }

    @Override // v1.t
    public Object w(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(this, obj);
    }

    @Override // v1.t
    public Object x(Object obj, di5.p operation) {
        kotlin.jvm.internal.o.g(operation, "operation");
        return operation.invoke(obj, this);
    }

    @Override // x1.h
    public void y(c2.f fVar) {
        kotlin.jvm.internal.o.g(fVar, "<this>");
        this.f388082d.b(fVar);
    }
}
