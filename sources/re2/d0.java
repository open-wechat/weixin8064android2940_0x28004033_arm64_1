package re2;

/* loaded from: classes3.dex */
public final class d0 {

    /* renamed from: a, reason: collision with root package name */
    public boolean f344576a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f344577b;

    /* renamed from: c, reason: collision with root package name */
    public int f344578c;

    /* renamed from: d, reason: collision with root package name */
    public int f344579d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f344580e;

    public d0(boolean z16, boolean z17, int i16, int i17, boolean z18, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 1) != 0 ? false : z16;
        z17 = (i18 & 2) != 0 ? false : z17;
        i16 = (i18 & 4) != 0 ? 0 : i16;
        i17 = (i18 & 8) != 0 ? 0 : i17;
        z18 = (i18 & 16) != 0 ? false : z18;
        this.f344576a = z16;
        this.f344577b = z17;
        this.f344578c = i16;
        this.f344579d = i17;
        this.f344580e = z18;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return this.f344576a == d0Var.f344576a && this.f344577b == d0Var.f344577b && this.f344578c == d0Var.f344578c && this.f344579d == d0Var.f344579d && this.f344580e == d0Var.f344580e;
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.f344576a) * 31) + Boolean.hashCode(this.f344577b)) * 31) + Integer.hashCode(this.f344578c)) * 31) + Integer.hashCode(this.f344579d)) * 31) + Boolean.hashCode(this.f344580e);
    }

    public String toString() {
        return "LotteryUpdateStatus localStatus:" + this.f344578c + ",lotteryStatus:" + this.f344579d + ",statusChange:" + this.f344576a + ",newLottery:" + this.f344577b + ",resumeState:" + this.f344580e;
    }
}
