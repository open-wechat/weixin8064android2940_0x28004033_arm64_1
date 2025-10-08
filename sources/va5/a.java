package va5;

import android.graphics.Bitmap;

/* loaded from: classes7.dex */
public class a implements p {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f380698a;

    public a(Bitmap bitmap) {
        kotlin.jvm.internal.o.g(bitmap, "bitmap");
        this.f380698a = bitmap;
        bitmap.getWidth();
        bitmap.getHeight();
        bitmap.getByteCount();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        return kotlin.jvm.internal.o.b(this.f380698a, ((a) obj).f380698a);
    }

    public int hashCode() {
        return this.f380698a.hashCode();
    }

    public String toString() {
        return "BitmapTileImage(bitmap=" + o.a(this.f380698a) + ')';
    }
}
