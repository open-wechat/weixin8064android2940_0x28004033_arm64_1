package v61;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public final int f379249a;

    /* renamed from: b, reason: collision with root package name */
    public final Bitmap f379250b;

    public l(int i16, Bitmap bitmap) {
        this.f379249a = i16;
        this.f379250b = bitmap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f379249a == lVar.f379249a && kotlin.jvm.internal.o.b(this.f379250b, lVar.f379250b);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.f379249a) * 31;
        Bitmap bitmap = this.f379250b;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "ScreenshotBitmapDescriptor(top=" + this.f379249a + ", bitmap=" + this.f379250b + ')';
    }
}
