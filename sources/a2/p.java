package a2;

import androidx.compose.ui.platform.i3;
import o2.m1;

/* loaded from: classes12.dex */
public final class p extends i3 implements o2.h0 {

    /* renamed from: d */
    public final di5.l f742d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(di5.l layerBlock, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(layerBlock, "layerBlock");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f742d = layerBlock;
    }

    @Override // o2.h0
    public int B(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.d(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int L(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.b(this, uVar, tVar, i16);
    }

    @Override // o2.h0
    public int e(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.a(this, uVar, tVar, i16);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof p)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f742d, ((p) obj).f742d);
    }

    @Override // o2.h0
    public int g(o2.u uVar, o2.t tVar, int i16) {
        return o2.g0.c(this, uVar, tVar, i16);
    }

    public int hashCode() {
        return this.f742d.hashCode();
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
    public o2.t0 q(o2.w0 measure, o2.q0 measurable, long j16) {
        kotlin.jvm.internal.o.g(measure, "$this$measure");
        kotlin.jvm.internal.o.g(measurable, "measurable");
        m1 m1VarP = measurable.p(j16);
        return o2.u0.b(measure, m1VarP.f316012d, m1VarP.f316013e, null, new o(m1VarP, this), 4, null);
    }

    public String toString() {
        return "BlockGraphicsLayerModifier(block=" + this.f742d + ')';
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
