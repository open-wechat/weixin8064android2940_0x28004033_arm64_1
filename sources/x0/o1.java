package x0;

/* loaded from: classes12.dex */
public final class o1 extends androidx.compose.ui.platform.i3 implements x1.h {

    /* renamed from: d, reason: collision with root package name */
    public final c2 f418895d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o1(c2 overScrollController, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(overScrollController, "overScrollController");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f418895d = overScrollController;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o1)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f418895d, ((o1) obj).f418895d);
    }

    public int hashCode() {
        return this.f418895d.hashCode();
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

    public String toString() {
        return "DrawOverScrollModifier(overScrollController=" + this.f418895d + ')';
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
        ((q2.o0) fVar).b();
        this.f418895d.c(fVar);
    }
}
