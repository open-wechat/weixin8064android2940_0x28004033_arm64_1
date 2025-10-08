package xd2;

import wq4.x60;

/* loaded from: classes3.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final String f422671a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422672b;

    /* renamed from: c, reason: collision with root package name */
    public final long f422673c;

    /* renamed from: d, reason: collision with root package name */
    public final int f422674d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f422675e;

    /* renamed from: f, reason: collision with root package name */
    public x60 f422676f;

    /* renamed from: g, reason: collision with root package name */
    public long f422677g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f422678h;

    /* renamed from: i, reason: collision with root package name */
    public final long f422679i;

    /* renamed from: j, reason: collision with root package name */
    public final String f422680j;

    /* renamed from: k, reason: collision with root package name */
    public final int f422681k;

    public k(String str, String str2, long j16, int i16, boolean z16, x60 x60Var, long j17, boolean z17, long j18, String str3, int i17) {
        this.f422671a = str;
        this.f422672b = str2;
        this.f422673c = j16;
        this.f422674d = i16;
        this.f422675e = z16;
        this.f422676f = x60Var;
        this.f422677g = j17;
        this.f422678h = z17;
        this.f422679i = j18;
        this.f422680j = str3;
        this.f422681k = i17;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        return kotlin.jvm.internal.o.b(this.f422671a, kVar.f422671a) && kotlin.jvm.internal.o.b(this.f422672b, kVar.f422672b) && this.f422673c == kVar.f422673c && this.f422674d == kVar.f422674d && this.f422675e == kVar.f422675e && kotlin.jvm.internal.o.b(this.f422676f, kVar.f422676f) && this.f422677g == kVar.f422677g && this.f422678h == kVar.f422678h && this.f422679i == kVar.f422679i && kotlin.jvm.internal.o.b(this.f422680j, kVar.f422680j) && this.f422681k == kVar.f422681k;
    }

    public int hashCode() {
        String str = this.f422671a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f422672b;
        int iHashCode2 = (((((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + Long.hashCode(this.f422673c)) * 31) + Integer.hashCode(this.f422674d)) * 31) + Boolean.hashCode(this.f422675e)) * 31;
        x60 x60Var = this.f422676f;
        int iHashCode3 = (((((((iHashCode2 + (x60Var == null ? 0 : x60Var.hashCode())) * 31) + Long.hashCode(this.f422677g)) * 31) + Boolean.hashCode(this.f422678h)) * 31) + Long.hashCode(this.f422679i)) * 31;
        String str3 = this.f422680j;
        return ((iHashCode3 + (str3 != null ? str3.hashCode() : 0)) * 31) + Integer.hashCode(this.f422681k);
    }

    public String toString() {
        return "FinderLiveBattlePlayerInfo(username=" + this.f422671a + ", userSdkId=" + this.f422672b + ", wecoinHot=" + this.f422673c + ", winningStreakCount=" + this.f422674d + ", isAccepted=" + this.f422675e + ", critQuestInfo=" + this.f422676f + ", extraRewardWecoin=" + this.f422677g + ", isApplicant=" + this.f422678h + ", count=" + this.f422679i + ", boardKey=" + this.f422680j + ", boardType=" + this.f422681k + ')';
    }

    public /* synthetic */ k(String str, String str2, long j16, int i16, boolean z16, x60 x60Var, long j17, boolean z17, long j18, String str3, int i17, int i18, kotlin.jvm.internal.i iVar) {
        this(str, (i18 & 2) != 0 ? "" : str2, (i18 & 4) != 0 ? 0L : j16, (i18 & 8) != 0 ? 0 : i16, (i18 & 16) != 0 ? false : z16, (i18 & 32) != 0 ? null : x60Var, (i18 & 64) != 0 ? 0L : j17, (i18 & 128) != 0 ? false : z17, (i18 & 256) == 0 ? j18 : 0L, (i18 & 512) == 0 ? str3 : null, (i18 & 1024) == 0 ? i17 : 0);
    }
}
