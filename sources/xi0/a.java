package xi0;

import java.util.Arrays;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f423933a;

    /* renamed from: b, reason: collision with root package name */
    public final String f423934b;

    /* renamed from: c, reason: collision with root package name */
    public final String f423935c;

    /* renamed from: d, reason: collision with root package name */
    public final int f423936d;

    /* renamed from: e, reason: collision with root package name */
    public final int f423937e;

    /* renamed from: f, reason: collision with root package name */
    public final int f423938f;

    /* renamed from: g, reason: collision with root package name */
    public final String f423939g;

    /* renamed from: h, reason: collision with root package name */
    public final String f423940h;

    /* renamed from: i, reason: collision with root package name */
    public final long f423941i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f423942j;

    /* renamed from: k, reason: collision with root package name */
    public final Integer f423943k;

    /* renamed from: l, reason: collision with root package name */
    public final long f423944l;

    /* renamed from: m, reason: collision with root package name */
    public final String f423945m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f423946n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f423947o;

    public a(long j16, String str, String str2, int i16, int i17, int i18, String str3, String str4, long j17, byte[] bArr, Integer num, long j18, String str5, boolean z16, boolean z17, int i19, kotlin.jvm.internal.i iVar) {
        Integer num2 = (i19 & 1024) != 0 ? 0 : num;
        long j19 = (i19 & 2048) != 0 ? 0L : j18;
        String str6 = (i19 & 4096) != 0 ? null : str5;
        boolean z18 = (i19 & 8192) != 0 ? false : z16;
        boolean z19 = (i19 & 16384) == 0 ? z17 : false;
        this.f423933a = j16;
        this.f423934b = str;
        this.f423935c = str2;
        this.f423936d = i16;
        this.f423937e = i17;
        this.f423938f = i18;
        this.f423939g = str3;
        this.f423940h = str4;
        this.f423941i = j17;
        this.f423942j = bArr;
        this.f423943k = num2;
        this.f423944l = j19;
        this.f423945m = str6;
        this.f423946n = z18;
        this.f423947o = z19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f423933a == aVar.f423933a && kotlin.jvm.internal.o.b(this.f423934b, aVar.f423934b) && kotlin.jvm.internal.o.b(this.f423935c, aVar.f423935c) && this.f423936d == aVar.f423936d && this.f423937e == aVar.f423937e && this.f423938f == aVar.f423938f && kotlin.jvm.internal.o.b(this.f423939g, aVar.f423939g) && kotlin.jvm.internal.o.b(this.f423940h, aVar.f423940h) && this.f423941i == aVar.f423941i && kotlin.jvm.internal.o.b(this.f423942j, aVar.f423942j) && kotlin.jvm.internal.o.b(this.f423943k, aVar.f423943k) && this.f423944l == aVar.f423944l && kotlin.jvm.internal.o.b(this.f423945m, aVar.f423945m) && this.f423946n == aVar.f423946n && this.f423947o == aVar.f423947o;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.f423933a) * 31;
        String str = this.f423934b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.f423935c;
        int iHashCode3 = (((((((iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31) + Integer.hashCode(this.f423936d)) * 31) + Integer.hashCode(this.f423937e)) * 31) + Integer.hashCode(this.f423938f)) * 31;
        String str3 = this.f423939g;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f423940h;
        int iHashCode5 = (((iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31) + Long.hashCode(this.f423941i)) * 31;
        byte[] bArr = this.f423942j;
        int iHashCode6 = (iHashCode5 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        Integer num = this.f423943k;
        int iHashCode7 = (((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + Long.hashCode(this.f423944l)) * 31;
        String str5 = this.f423945m;
        return ((((iHashCode7 + (str5 != null ? str5.hashCode() : 0)) * 31) + Boolean.hashCode(this.f423946n)) * 31) + Boolean.hashCode(this.f423947o);
    }

    public String toString() {
        return "AcceptLiveMicInfo(liveId=" + this.f423933a + ", micId=" + this.f423934b + ", userId=" + this.f423935c + ", sdkAppId=" + this.f423936d + ", roleId=" + this.f423937e + ", sdkLiveId=" + this.f423938f + ", userSig=" + this.f423939g + ", privateMapKey=" + this.f423940h + ", expireForPmk=" + this.f423941i + ", sdkParam=" + Arrays.toString(this.f423942j) + ", micType=" + this.f423943k + ", seq=" + this.f423944l + ", pkSign=" + this.f423945m + ", isAnchorPk=" + this.f423946n + ", isRandomMatch=" + this.f423947o + ')';
    }
}
