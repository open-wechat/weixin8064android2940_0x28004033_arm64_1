package u0;

/* loaded from: classes12.dex */
public abstract class f1 implements o2.h0 {
    @Override // o2.h0
    public final int B(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.m(i16);
    }

    @Override // o2.h0
    public final int L(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.o(i16);
    }

    @Override // o2.h0
    public final int e(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.h(i16);
    }

    @Override // o2.h0
    public final int g(o2.u uVar, o2.t measurable, int i16) {
        kotlin.jvm.internal.o.g(uVar, "<this>");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return measurable.j(i16);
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
}
