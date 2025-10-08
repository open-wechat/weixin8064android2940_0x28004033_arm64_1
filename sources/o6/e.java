package o6;

import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Drawable f316765a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f316766b;

    public e(Drawable drawable, boolean z16) {
        o.g(drawable, "drawable");
        this.f316765a = drawable;
        this.f316766b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f316765a, eVar.f316765a) && this.f316766b == eVar.f316766b;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = this.f316765a.hashCode() * 31;
        boolean z16 = this.f316766b;
        int i16 = z16;
        if (z16 != 0) {
            i16 = 1;
        }
        return iHashCode + i16;
    }

    public String toString() {
        return "DecodeResult(drawable=" + this.f316765a + ", isSampled=" + this.f316766b + ')';
    }
}
