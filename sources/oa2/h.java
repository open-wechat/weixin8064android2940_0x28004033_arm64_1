package oa2;

import android.graphics.PointF;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final PointF f317508a;

    /* renamed from: b, reason: collision with root package name */
    public final PointF f317509b;

    public h(PointF startPointF, PointF endPointF) {
        o.g(startPointF, "startPointF");
        o.g(endPointF, "endPointF");
        this.f317508a = startPointF;
        this.f317509b = endPointF;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return o.b(this.f317508a, hVar.f317508a) && o.b(this.f317509b, hVar.f317509b);
    }

    public int hashCode() {
        return (this.f317508a.hashCode() * 31) + this.f317509b.hashCode();
    }

    public String toString() {
        return "LinePoint(startPointF=" + this.f317508a + ", endPointF=" + this.f317509b + ')';
    }
}
