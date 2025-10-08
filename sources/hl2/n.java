package hl2;

/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final int f263173a;

    /* renamed from: b, reason: collision with root package name */
    public final long f263174b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f263175c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f263176d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f263177e;

    /* renamed from: f, reason: collision with root package name */
    public final Float f263178f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f263179g;

    /* renamed from: h, reason: collision with root package name */
    public final String f263180h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f263181i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f263182j;

    public n(int i16, long j16, Integer num, Integer num2, Integer num3, Float f16, Integer num4, String str, Integer num5, Integer num6, int i17, kotlin.jvm.internal.i iVar) {
        i16 = (i17 & 1) != 0 ? 0 : i16;
        j16 = (i17 & 2) != 0 ? 0L : j16;
        num = (i17 & 4) != 0 ? null : num;
        num2 = (i17 & 8) != 0 ? null : num2;
        num3 = (i17 & 16) != 0 ? null : num3;
        f16 = (i17 & 32) != 0 ? null : f16;
        num4 = (i17 & 64) != 0 ? null : num4;
        str = (i17 & 128) != 0 ? null : str;
        num5 = (i17 & 256) != 0 ? null : num5;
        num6 = (i17 & 512) != 0 ? null : num6;
        this.f263173a = i16;
        this.f263174b = j16;
        this.f263175c = num;
        this.f263176d = num2;
        this.f263177e = num3;
        this.f263178f = f16;
        this.f263179g = num4;
        this.f263180h = str;
        this.f263181i = num5;
        this.f263182j = num6;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f263173a == nVar.f263173a && this.f263174b == nVar.f263174b && kotlin.jvm.internal.o.b(this.f263175c, nVar.f263175c) && kotlin.jvm.internal.o.b(this.f263176d, nVar.f263176d) && kotlin.jvm.internal.o.b(this.f263177e, nVar.f263177e) && kotlin.jvm.internal.o.b(this.f263178f, nVar.f263178f) && kotlin.jvm.internal.o.b(this.f263179g, nVar.f263179g) && kotlin.jvm.internal.o.b(this.f263180h, nVar.f263180h) && kotlin.jvm.internal.o.b(this.f263181i, nVar.f263181i) && kotlin.jvm.internal.o.b(this.f263182j, nVar.f263182j);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f263173a) * 31) + Long.hashCode(this.f263174b)) * 31;
        Integer num = this.f263175c;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.f263176d;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.f263177e;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Float f16 = this.f263178f;
        int iHashCode5 = (iHashCode4 + (f16 == null ? 0 : f16.hashCode())) * 31;
        Integer num4 = this.f263179g;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str = this.f263180h;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num5 = this.f263181i;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.f263182j;
        return iHashCode8 + (num6 != null ? num6.hashCode() : 0);
    }

    public String toString() {
        return "FinderThanksButtonConfig(iconType=" + this.f263173a + ", magicEmojiId=" + this.f263174b + ", backgroundColor=" + this.f263175c + ", titleTextColor=" + this.f263176d + ", thankedTitleTextColor=" + this.f263177e + ", titleTextSize=" + this.f263178f + ", titleTextWeight=" + this.f263179g + ", defaultTitleStr=" + this.f263180h + ", defaultThankImgColor=" + this.f263181i + ", defaultThankImgResId=" + this.f263182j + ')';
    }
}
