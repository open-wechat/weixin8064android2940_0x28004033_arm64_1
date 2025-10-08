package c72;

import android.graphics.Point;
import android.util.Size;

/* loaded from: classes13.dex */
public final class r2 {

    /* renamed from: a, reason: collision with root package name */
    public final Point f20153a;

    /* renamed from: b, reason: collision with root package name */
    public final Size f20154b;

    public r2(Point pos, Size size) {
        kotlin.jvm.internal.o.g(pos, "pos");
        kotlin.jvm.internal.o.g(size, "size");
        this.f20153a = pos;
        this.f20154b = size;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r2)) {
            return false;
        }
        r2 r2Var = (r2) obj;
        return kotlin.jvm.internal.o.b(this.f20153a, r2Var.f20153a) && kotlin.jvm.internal.o.b(this.f20154b, r2Var.f20154b);
    }

    public int hashCode() {
        return (this.f20153a.hashCode() * 31) + this.f20154b.hashCode();
    }

    public String toString() {
        return "LocationInfo(pos=" + this.f20153a + ", size=" + this.f20154b + ')';
    }
}
