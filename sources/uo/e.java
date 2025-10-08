package uo;

import android.graphics.Bitmap;
import android.graphics.Rect;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f374550a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f374551b;

    /* renamed from: c, reason: collision with root package name */
    public final Rect f374552c;

    public e(Bitmap bitmap, Rect sourceRect, Rect destRect) {
        o.g(sourceRect, "sourceRect");
        o.g(destRect, "destRect");
        this.f374550a = bitmap;
        this.f374551b = sourceRect;
        this.f374552c = destRect;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f374550a, eVar.f374550a) && o.b(this.f374551b, eVar.f374551b) && o.b(this.f374552c, eVar.f374552c);
    }

    public int hashCode() {
        Bitmap bitmap = this.f374550a;
        return ((((bitmap == null ? 0 : bitmap.hashCode()) * 31) + this.f374551b.hashCode()) * 31) + this.f374552c.hashCode();
    }

    public String toString() {
        return "Mask(maskBitmap=" + this.f374550a + ", sourceRect=" + this.f374551b + ", destRect=" + this.f374552c + ')';
    }
}
