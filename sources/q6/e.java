package q6;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;

/* loaded from: classes12.dex */
public final class e extends f {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f333439a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f333440b;

    /* renamed from: c, reason: collision with root package name */
    public final o6.d f333441c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(Drawable drawable, boolean z16, o6.d dataSource) {
        super(null);
        o.g(drawable, "drawable");
        o.g(dataSource, "dataSource");
        this.f333439a = drawable;
        this.f333440b = z16;
        this.f333441c = dataSource;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f333439a, eVar.f333439a) && this.f333440b == eVar.f333440b && this.f333441c == eVar.f333441c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.f333439a.hashCode() * 31;
        boolean z16 = this.f333440b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        return ((iHashCode + i16) * 31) + this.f333441c.hashCode();
    }

    public String toString() {
        return "DrawableResult(drawable=" + this.f333439a + ", isSampled=" + this.f333440b + ", dataSource=" + this.f333441c + ')';
    }
}
