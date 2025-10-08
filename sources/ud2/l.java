package ud2;

import android.graphics.drawable.BitmapDrawable;

/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    public BitmapDrawable f372299a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372300b;

    /* renamed from: c, reason: collision with root package name */
    public int f372301c;

    public l(BitmapDrawable bitmapDrawable, int i16, int i17, int i18, kotlin.jvm.internal.i iVar) {
        bitmapDrawable = (i18 & 1) != 0 ? null : bitmapDrawable;
        i16 = (i18 & 2) != 0 ? 0 : i16;
        i17 = (i18 & 4) != 0 ? 0 : i17;
        this.f372299a = bitmapDrawable;
        this.f372300b = i16;
        this.f372301c = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return kotlin.jvm.internal.o.b(this.f372299a, lVar.f372299a) && this.f372300b == lVar.f372300b && this.f372301c == lVar.f372301c;
    }

    public int hashCode() {
        BitmapDrawable bitmapDrawable = this.f372299a;
        return ((((bitmapDrawable == null ? 0 : bitmapDrawable.hashCode()) * 31) + Integer.hashCode(this.f372300b)) * 31) + Integer.hashCode(this.f372301c);
    }

    public String toString() {
        return "ImageSpanParams(bitmapDrawable=" + this.f372299a + ", leftMargin=" + this.f372300b + ", rightMargin=" + this.f372301c + ')';
    }
}
