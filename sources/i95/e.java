package i95;

/* loaded from: classes13.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final int f268584a;

    /* renamed from: b, reason: collision with root package name */
    public final int f268585b;

    /* renamed from: c, reason: collision with root package name */
    public final int f268586c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f268587d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f268588e;

    public e(int i16, int i17, int i18, boolean z16, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        z16 = (i19 & 8) != 0 ? false : z16;
        z17 = (i19 & 16) != 0 ? true : z17;
        this.f268584a = i16;
        this.f268585b = i17;
        this.f268586c = i18;
        this.f268587d = z16;
        this.f268588e = z17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return this.f268584a == eVar.f268584a && this.f268585b == eVar.f268585b && this.f268586c == eVar.f268586c && this.f268587d == eVar.f268587d && this.f268588e == eVar.f268588e;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f268584a) * 31) + Integer.hashCode(this.f268585b)) * 31) + Integer.hashCode(this.f268586c)) * 31) + Boolean.hashCode(this.f268587d)) * 31) + Boolean.hashCode(this.f268588e);
    }

    public String toString() {
        return "RenderInfo(width=" + this.f268584a + ", height=" + this.f268585b + ", rotate=" + this.f268586c + ", mirror=" + this.f268587d + ", centerCrop=" + this.f268588e + ')';
    }
}
