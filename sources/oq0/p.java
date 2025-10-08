package oq0;

import android.graphics.Bitmap;

/* loaded from: classes5.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f321409a;

    /* renamed from: b, reason: collision with root package name */
    public final int f321410b;

    public p(Bitmap bitmap, int i16) {
        this.f321409a = bitmap;
        this.f321410b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f321409a, pVar.f321409a) && this.f321410b == pVar.f321410b;
    }

    public int hashCode() {
        Bitmap bitmap = this.f321409a;
        return ((bitmap == null ? 0 : bitmap.hashCode()) * 31) + Integer.hashCode(this.f321410b);
    }

    public String toString() {
        return "ThumbnailBitmapInfo(thumbnail=" + this.f321409a + ", orinentation=" + this.f321410b + ')';
    }
}
