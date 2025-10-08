package pp2;

import android.util.Size;

/* loaded from: classes2.dex */
public final class o5 {

    /* renamed from: a, reason: collision with root package name */
    public final String f329527a;

    /* renamed from: b, reason: collision with root package name */
    public final int f329528b;

    /* renamed from: c, reason: collision with root package name */
    public final int f329529c;

    /* renamed from: d, reason: collision with root package name */
    public final Size f329530d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f329531e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f329532f;

    public o5(String dynamicImage, int i16, int i17, Size size, boolean z16, boolean z17) {
        kotlin.jvm.internal.o.g(dynamicImage, "dynamicImage");
        kotlin.jvm.internal.o.g(size, "size");
        this.f329527a = dynamicImage;
        this.f329528b = i16;
        this.f329529c = i17;
        this.f329530d = size;
        this.f329531e = z16;
        this.f329532f = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o5)) {
            return false;
        }
        o5 o5Var = (o5) obj;
        return kotlin.jvm.internal.o.b(this.f329527a, o5Var.f329527a) && this.f329528b == o5Var.f329528b && this.f329529c == o5Var.f329529c && kotlin.jvm.internal.o.b(this.f329530d, o5Var.f329530d) && this.f329531e == o5Var.f329531e && this.f329532f == o5Var.f329532f;
    }

    public int hashCode() {
        return (((((((((this.f329527a.hashCode() * 31) + Integer.hashCode(this.f329528b)) * 31) + Integer.hashCode(this.f329529c)) * 31) + this.f329530d.hashCode()) * 31) + Boolean.hashCode(this.f329531e)) * 31) + Boolean.hashCode(this.f329532f);
    }

    public String toString() {
        return "DynamicImage(dynamicImage=" + this.f329527a + ", lightColor=" + this.f329528b + ", darkColor=" + this.f329529c + ", size=" + this.f329530d + ", hasLightColor=" + this.f329531e + ", hasDarkColor=" + this.f329532f + ')';
    }
}
