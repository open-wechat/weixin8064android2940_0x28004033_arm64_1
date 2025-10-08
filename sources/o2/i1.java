package o2;

import androidx.compose.ui.platform.i3;

/* loaded from: classes12.dex */
public final class i1 extends i3 implements h1 {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f315986d;

    /* renamed from: e, reason: collision with root package name */
    public long f315987e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(di5.l onSizeChanged, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(onSizeChanged, "onSizeChanged");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f315986d = onSizeChanged;
        this.f315987e = i3.r.a(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    @Override // o2.h1
    public void C(long j16) {
        if (i3.q.a(this.f315987e, j16)) {
            return;
        }
        this.f315986d.invoke(new i3.q(j16));
        this.f315987e = j16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i1)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f315986d, ((i1) obj).f315986d);
    }

    public int hashCode() {
        return this.f315986d.hashCode();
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
