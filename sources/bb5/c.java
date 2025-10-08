package bb5;

import android.content.res.Resources;

/* loaded from: classes11.dex */
public final class c {

    /* renamed from: d, reason: collision with root package name */
    public static final c f14096d = new c(-1299675000, Resources.getSystem().getDisplayMetrics().density * 3.0f, Resources.getSystem().getDisplayMetrics().density * 6.0f);

    /* renamed from: a, reason: collision with root package name */
    public final int f14097a;

    /* renamed from: b, reason: collision with root package name */
    public final float f14098b;

    /* renamed from: c, reason: collision with root package name */
    public final float f14099c;

    public c(int i16, float f16, float f17) {
        this.f14097a = i16;
        this.f14098b = f16;
        this.f14099c = f17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f14097a == cVar.f14097a && Float.compare(this.f14098b, cVar.f14098b) == 0 && Float.compare(this.f14099c, cVar.f14099c) == 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f14097a) * 31) + Float.hashCode(this.f14098b)) * 31) + Float.hashCode(this.f14099c);
    }

    public String toString() {
        return "ScrollBarSpec(color=" + this.f14097a + ", size=" + this.f14098b + ", margin=" + this.f14099c + ')';
    }
}
