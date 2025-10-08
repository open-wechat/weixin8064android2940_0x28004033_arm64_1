package x1;

import androidx.compose.ui.platform.i3;
import q2.o0;
import v1.t;

/* loaded from: classes12.dex */
public final class e extends i3 implements h {

    /* renamed from: d, reason: collision with root package name */
    public final di5.l f419337d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(di5.l onDraw, di5.l inspectorInfo) {
        super(inspectorInfo);
        kotlin.jvm.internal.o.g(onDraw, "onDraw");
        kotlin.jvm.internal.o.g(inspectorInfo, "inspectorInfo");
        this.f419337d = onDraw;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f419337d, ((e) obj).f419337d);
    }

    public int hashCode() {
        return this.f419337d.hashCode();
    }

    @Override // v1.t
    public boolean m(di5.l predicate) {
        kotlin.jvm.internal.o.g(predicate, "predicate");
        return v1.r.a(this, predicate);
    }

    @Override // v1.t
    public t p(t other) {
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
        this.f419337d.invoke(fVar);
        ((o0) fVar).b();
    }
}
