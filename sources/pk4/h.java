package pk4;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f328015a;

    /* renamed from: b, reason: collision with root package name */
    public final int f328016b;

    /* renamed from: c, reason: collision with root package name */
    public final Bitmap f328017c;

    public h(int i16, int i17, Bitmap bitmap) {
        this.f328015a = i16;
        this.f328016b = i17;
        this.f328017c = bitmap;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f328015a == hVar.f328015a && this.f328016b == hVar.f328016b && kotlin.jvm.internal.o.b(this.f328017c, hVar.f328017c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f328015a) * 31) + Integer.hashCode(this.f328016b)) * 31;
        Bitmap bitmap = this.f328017c;
        return iHashCode + (bitmap == null ? 0 : bitmap.hashCode());
    }

    public String toString() {
        return "ScreenshotBitmapDescriptor(top=" + this.f328015a + ", bitmapHeight=" + this.f328016b + ", bitmap=" + this.f328017c + ')';
    }
}
