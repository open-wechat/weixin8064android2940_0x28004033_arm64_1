package ut1;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class g0 {

    /* renamed from: a, reason: collision with root package name */
    public final long f375589a;

    /* renamed from: b, reason: collision with root package name */
    public Bitmap f375590b;

    public g0(long j16, Bitmap bitmap, int i16, kotlin.jvm.internal.i iVar) {
        bitmap = (i16 & 2) != 0 ? null : bitmap;
        this.f375589a = j16;
        this.f375590b = bitmap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g0)) {
            return false;
        }
        g0 g0Var = (g0) obj;
        return this.f375589a == g0Var.f375589a && kotlin.jvm.internal.o.b(this.f375590b, g0Var.f375590b);
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f375589a) * 31;
        Bitmap bitmap = this.f375590b;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "Frame(time=" + this.f375589a + ", bitmap=" + this.f375590b + ')';
    }
}
