package ut1;

import android.graphics.Rect;

/* loaded from: classes10.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final String f375618a;

    /* renamed from: b, reason: collision with root package name */
    public final x f375619b;

    /* renamed from: c, reason: collision with root package name */
    public final int f375620c;

    /* renamed from: d, reason: collision with root package name */
    public final Rect f375621d;

    /* renamed from: e, reason: collision with root package name */
    public final float f375622e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f375623f;

    /* renamed from: g, reason: collision with root package name */
    public float f375624g;

    /* renamed from: h, reason: collision with root package name */
    public float f375625h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f375626i;

    public t(String text, x style, int i16, Rect bounds, float f16, Rect viewBounds, float f17, float f18, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        f16 = (i17 & 16) != 0 ? -1.0f : f16;
        viewBounds = (i17 & 32) != 0 ? new Rect() : viewBounds;
        f17 = (i17 & 64) != 0 ? 1.0f : f17;
        f18 = (i17 & 128) != 0 ? 0.0f : f18;
        z16 = (i17 & 256) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(text, "text");
        kotlin.jvm.internal.o.g(style, "style");
        kotlin.jvm.internal.o.g(bounds, "bounds");
        kotlin.jvm.internal.o.g(viewBounds, "viewBounds");
        this.f375618a = text;
        this.f375619b = style;
        this.f375620c = i16;
        this.f375621d = bounds;
        this.f375622e = f16;
        this.f375623f = viewBounds;
        this.f375624g = f17;
        this.f375625h = f18;
        this.f375626i = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f375618a, tVar.f375618a) && kotlin.jvm.internal.o.b(this.f375619b, tVar.f375619b) && this.f375620c == tVar.f375620c && kotlin.jvm.internal.o.b(this.f375621d, tVar.f375621d) && Float.compare(this.f375622e, tVar.f375622e) == 0 && kotlin.jvm.internal.o.b(this.f375623f, tVar.f375623f) && Float.compare(this.f375624g, tVar.f375624g) == 0 && Float.compare(this.f375625h, tVar.f375625h) == 0 && this.f375626i == tVar.f375626i;
    }

    public int hashCode() {
        return (((((((((((((((this.f375618a.hashCode() * 31) + this.f375619b.hashCode()) * 31) + Integer.hashCode(this.f375620c)) * 31) + this.f375621d.hashCode()) * 31) + Float.hashCode(this.f375622e)) * 31) + this.f375623f.hashCode()) * 31) + Float.hashCode(this.f375624g)) * 31) + Float.hashCode(this.f375625h)) * 31) + Boolean.hashCode(this.f375626i);
    }

    public String toString() {
        return "TextDecoration(text=" + this.f375618a + ", style=" + this.f375619b + ", color=" + this.f375620c + ", bounds=" + this.f375621d + ", viewRatio=" + this.f375622e + ", viewBounds=" + this.f375623f + ", scale=" + this.f375624g + ", rotation=" + this.f375625h + ", positioned=" + this.f375626i + ')';
    }
}
