package ud2;

import android.graphics.Bitmap;

/* loaded from: classes3.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f372404a;

    /* renamed from: b, reason: collision with root package name */
    public final int f372405b;

    /* renamed from: c, reason: collision with root package name */
    public final Bitmap f372406c;

    /* renamed from: d, reason: collision with root package name */
    public final Bitmap f372407d;

    /* renamed from: e, reason: collision with root package name */
    public final Bitmap f372408e;

    /* renamed from: f, reason: collision with root package name */
    public final Bitmap f372409f;

    /* renamed from: g, reason: collision with root package name */
    public final int f372410g;

    public z1(int i16, int i17, Bitmap swipeBitmap, Bitmap topLightBitmap, Bitmap bottomLightBitmap, Bitmap bitmap, int i18) {
        kotlin.jvm.internal.o.g(swipeBitmap, "swipeBitmap");
        kotlin.jvm.internal.o.g(topLightBitmap, "topLightBitmap");
        kotlin.jvm.internal.o.g(bottomLightBitmap, "bottomLightBitmap");
        this.f372404a = i16;
        this.f372405b = i17;
        this.f372406c = swipeBitmap;
        this.f372407d = topLightBitmap;
        this.f372408e = bottomLightBitmap;
        this.f372409f = bitmap;
        this.f372410g = i18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z1)) {
            return false;
        }
        z1 z1Var = (z1) obj;
        return this.f372404a == z1Var.f372404a && this.f372405b == z1Var.f372405b && kotlin.jvm.internal.o.b(this.f372406c, z1Var.f372406c) && kotlin.jvm.internal.o.b(this.f372407d, z1Var.f372407d) && kotlin.jvm.internal.o.b(this.f372408e, z1Var.f372408e) && kotlin.jvm.internal.o.b(this.f372409f, z1Var.f372409f) && this.f372410g == z1Var.f372410g;
    }

    public int hashCode() {
        int iHashCode = ((((((((Integer.hashCode(this.f372404a) * 31) + Integer.hashCode(this.f372405b)) * 31) + this.f372406c.hashCode()) * 31) + this.f372407d.hashCode()) * 31) + this.f372408e.hashCode()) * 31;
        Bitmap bitmap = this.f372409f;
        return ((iHashCode + (bitmap == null ? 0 : bitmap.hashCode())) * 31) + Integer.hashCode(this.f372410g);
    }

    public String toString() {
        return "FgParams(animtionTime=" + this.f372404a + ", animationInterval=" + this.f372405b + ", swipeBitmap=" + this.f372406c + ", topLightBitmap=" + this.f372407d + ", bottomLightBitmap=" + this.f372408e + ", lightBitmap=" + this.f372409f + ", lightAnimLevel=" + this.f372410g + ')';
    }
}
