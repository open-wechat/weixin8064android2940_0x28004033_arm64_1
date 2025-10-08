package f94;

import android.graphics.Bitmap;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f227536a;

    /* renamed from: b, reason: collision with root package name */
    public final int f227537b;

    public d(Bitmap bitmap, int i16) {
        this.f227536a = bitmap;
        this.f227537b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f227536a, dVar.f227536a) && this.f227537b == dVar.f227537b;
    }

    public int hashCode() {
        Bitmap bitmap = this.f227536a;
        return ((bitmap == null ? 0 : bitmap.hashCode()) * 31) + Integer.hashCode(this.f227537b);
    }

    public String toString() {
        return "PagCoverBitmap(coverBitmap=" + this.f227536a + ", index=" + this.f227537b + ')';
    }
}
