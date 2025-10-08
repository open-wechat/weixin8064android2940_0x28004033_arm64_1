package ud2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class w1 {

    /* renamed from: a, reason: collision with root package name */
    public final Bitmap f372373a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372374b;

    /* renamed from: c, reason: collision with root package name */
    public final int f372375c;

    /* renamed from: d, reason: collision with root package name */
    public final int f372376d;

    /* renamed from: e, reason: collision with root package name */
    public final int f372377e;

    /* renamed from: f, reason: collision with root package name */
    public final int f372378f;

    /* renamed from: g, reason: collision with root package name */
    public final float f372379g;

    /* renamed from: h, reason: collision with root package name */
    public final int f372380h;

    /* renamed from: i, reason: collision with root package name */
    public final int f372381i;

    public w1(Bitmap swipeBitmap, int i16, int i17, int i18, int i19, int i26, float f16, int i27, int i28) {
        kotlin.jvm.internal.o.g(swipeBitmap, "swipeBitmap");
        this.f372373a = swipeBitmap;
        this.f372374b = i16;
        this.f372375c = i17;
        this.f372376d = i18;
        this.f372377e = i19;
        this.f372378f = i26;
        this.f372379g = f16;
        this.f372380h = i27;
        this.f372381i = i28;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w1)) {
            return false;
        }
        w1 w1Var = (w1) obj;
        return kotlin.jvm.internal.o.b(this.f372373a, w1Var.f372373a) && this.f372374b == w1Var.f372374b && this.f372375c == w1Var.f372375c && this.f372376d == w1Var.f372376d && this.f372377e == w1Var.f372377e && this.f372378f == w1Var.f372378f && Float.compare(this.f372379g, w1Var.f372379g) == 0 && this.f372380h == w1Var.f372380h && this.f372381i == w1Var.f372381i;
    }

    public int hashCode() {
        return (((((((((((((((this.f372373a.hashCode() * 31) + Integer.hashCode(this.f372374b)) * 31) + Integer.hashCode(this.f372375c)) * 31) + Integer.hashCode(this.f372376d)) * 31) + Integer.hashCode(this.f372377e)) * 31) + Integer.hashCode(this.f372378f)) * 31) + Float.hashCode(this.f372379g)) * 31) + Integer.hashCode(this.f372380h)) * 31) + Integer.hashCode(this.f372381i);
    }

    public String toString() {
        return "HightLevelAnimParam(swipeBitmap=" + this.f372373a + ", bg1Light=" + this.f372374b + ", bg2Light=" + this.f372375c + ", bg1Dark=" + this.f372376d + ", bg2Dark=" + this.f372377e + ", borderColor=" + this.f372378f + ", borderWidth=" + this.f372379g + ", lightBgMask=" + this.f372380h + ", darkBgMask=" + this.f372381i + ')';
    }
}
