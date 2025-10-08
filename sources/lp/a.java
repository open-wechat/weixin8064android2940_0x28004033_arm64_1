package lp;

/* loaded from: classes9.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f298946a;

    /* renamed from: b, reason: collision with root package name */
    public final int f298947b;

    /* renamed from: c, reason: collision with root package name */
    public final int f298948c;

    /* renamed from: d, reason: collision with root package name */
    public final int f298949d;

    /* renamed from: e, reason: collision with root package name */
    public final int f298950e;

    public a(int i16, int i17, int i18, int i19, int i26) {
        this.f298946a = i16;
        this.f298947b = i17;
        this.f298948c = i18;
        this.f298949d = i19;
        this.f298950e = i26;
    }

    public boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof a) {
                a aVar = (a) obj;
                if (this.f298946a == aVar.f298946a) {
                    if (this.f298947b == aVar.f298947b) {
                        if (this.f298948c == aVar.f298948c) {
                            if (this.f298949d == aVar.f298949d) {
                                if (this.f298950e == aVar.f298950e) {
                                }
                            }
                        }
                    }
                }
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        return (((((((this.f298946a * 31) + this.f298947b) * 31) + this.f298948c) * 31) + this.f298949d) * 31) + this.f298950e;
    }

    public String toString() {
        return "ColorInfo(particleColor1=" + this.f298946a + ", particleColor2=" + this.f298947b + ", particleColor3=" + this.f298948c + ", bgColor1=" + this.f298949d + ", bgColor2=" + this.f298950e + ")";
    }
}
