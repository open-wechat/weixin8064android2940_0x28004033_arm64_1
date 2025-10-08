package o2;

import androidx.compose.ui.platform.i3;

/* loaded from: classes12.dex */
public final class i0 extends i3 implements h0 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.q f315985d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(di5.q measureBlock, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(measureBlock, "measureBlock");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f315985d = measureBlock;
    }

    @Override // o2.h0
    public int B(u uVar, t tVar, int i16) {
        return g0.d(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int L(u uVar, t tVar, int i16) {
        return g0.b(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int e(u uVar, t tVar, int i16) {
        return g0.a(this, uVar, tVar, i16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        i0 i0Var = obj instanceof i0 ? (i0) obj : null;
        if (i0Var == null) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f315985d, i0Var.f315985d);
    }

    @Override // o2.h0
    public int g(u uVar, t tVar, int i16) {
        return g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return this.f315985d.hashCode();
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

    @Override // o2.h0
    public t0 q(w0 measure, q0 measurable, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        return (t0) this.f315985d.invoke(measure, measurable, new i3.c(j16));
    }

    public String toString() {
        return "LayoutModifierImpl(measureBlock=" + this.f315985d + ')';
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
