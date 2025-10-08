package xd2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import wq4.iz3;
import wq4.th1;

/* loaded from: classes3.dex */
public final class p {
    public String A;
    public int B;
    public final long C;
    public final FinderItem D;
    public String E;
    public final String F;
    public boolean G;
    public a0 H;
    public int I;

    /* renamed from: J */
    public long f422718J;

    /* renamed from: a */
    public String f422719a;

    /* renamed from: b */
    public String f422720b;

    /* renamed from: c */
    public String f422721c;

    /* renamed from: d */
    public String f422722d;

    /* renamed from: e */
    public final int f422723e;

    /* renamed from: f */
    public final String f422724f;

    /* renamed from: g */
    public final com.tencent.mm.protobuf.g f422725g;

    /* renamed from: h */
    public final boolean f422726h;

    /* renamed from: i */
    public int f422727i;

    /* renamed from: j */
    public final FinderAuthInfo f422728j;

    /* renamed from: k */
    public final String f422729k;

    /* renamed from: l */
    public int f422730l;

    /* renamed from: m */
    public final int f422731m;

    /* renamed from: n */
    public boolean f422732n;

    /* renamed from: o */
    public final String f422733o;

    /* renamed from: p */
    public boolean f422734p;

    /* renamed from: q */
    public final long f422735q;

    /* renamed from: r */
    public th1 f422736r;

    /* renamed from: s */
    public final boolean f422737s;

    /* renamed from: t */
    public Boolean f422738t;

    /* renamed from: u */
    public iz3 f422739u;

    /* renamed from: v */
    public int f422740v;

    /* renamed from: w */
    public int f422741w;

    /* renamed from: x */
    public String f422742x;

    /* renamed from: y */
    public final com.tencent.mm.protobuf.g f422743y;

    /* renamed from: z */
    public long f422744z;

    public p(String str, String str2, String str3, String str4, int i16, String str5, com.tencent.mm.protobuf.g gVar, boolean z16, int i17, FinderAuthInfo finderAuthInfo, String str6, int i18, int i19, boolean z17, String str7, boolean z18, long j16, th1 th1Var, boolean z19, Boolean bool, iz3 iz3Var, int i26, int i27, String str8, com.tencent.mm.protobuf.g gVar2, long j17, String str9, int i28, long j18, FinderItem finderItem, String str10, int i29, kotlin.jvm.internal.i iVar) {
        com.tencent.mm.protobuf.g gVar3 = (i29 & 64) != 0 ? null : gVar;
        boolean z26 = (i29 & 128) != 0 ? false : z16;
        int i36 = (i29 & 256) != 0 ? 0 : i17;
        FinderAuthInfo finderAuthInfo2 = (i29 & 512) != 0 ? null : finderAuthInfo;
        String str11 = (i29 & 1024) != 0 ? null : str6;
        int i37 = (i29 & 2048) != 0 ? 0 : i18;
        int i38 = (i29 & 4096) != 0 ? 0 : i19;
        boolean z27 = (i29 & 8192) != 0 ? false : z17;
        String str12 = (i29 & 16384) != 0 ? null : str7;
        boolean z28 = (32768 & i29) != 0 ? false : z18;
        long j19 = (65536 & i29) != 0 ? 0L : j16;
        th1 th1Var2 = (131072 & i29) != 0 ? null : th1Var;
        boolean z29 = (i29 & 262144) != 0 ? false : z19;
        Boolean bool2 = (i29 & 524288) != 0 ? null : bool;
        iz3 iz3Var2 = (i29 & 1048576) != 0 ? null : iz3Var;
        int i39 = (i29 & 2097152) != 0 ? 0 : i26;
        int i46 = (i29 & 4194304) != 0 ? 0 : i27;
        String str13 = (i29 & 8388608) != 0 ? null : str8;
        com.tencent.mm.protobuf.g gVar4 = (i29 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? null : gVar2;
        long j26 = (i29 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0L : j17;
        String str14 = (i29 & 67108864) != 0 ? null : str9;
        int i47 = (i29 & 134217728) != 0 ? 0 : i28;
        long j27 = (i29 & 268435456) != 0 ? 0L : j18;
        FinderItem finderItem2 = (i29 & 536870912) != 0 ? null : finderItem;
        String str15 = (i29 & 1073741824) != 0 ? null : str10;
        this.f422719a = str;
        this.f422720b = str2;
        this.f422721c = str3;
        this.f422722d = str4;
        this.f422723e = i16;
        this.f422724f = str5;
        this.f422725g = gVar3;
        this.f422726h = z26;
        this.f422727i = i36;
        this.f422728j = finderAuthInfo2;
        this.f422729k = str11;
        this.f422730l = i37;
        this.f422731m = i38;
        this.f422732n = z27;
        this.f422733o = str12;
        this.f422734p = z28;
        this.f422735q = j19;
        this.f422736r = th1Var2;
        this.f422737s = z29;
        this.f422738t = bool2;
        this.f422739u = iz3Var2;
        this.f422740v = i39;
        this.f422741w = i46;
        this.f422742x = str13;
        this.f422743y = gVar4;
        this.f422744z = j26;
        this.A = str14;
        this.B = i47;
        this.C = j27;
        this.D = finderItem2;
        this.E = str15;
        this.F = "MicUser_" + this.f422722d;
    }

    public final boolean a() {
        return this.f422734p;
    }

    public final th1 b() {
        return this.f422736r;
    }

    public final int c() {
        return this.f422723e;
    }

    public final boolean d() {
        return this.f422732n;
    }

    public final int e() {
        return this.I;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        return kotlin.jvm.internal.o.b(this.f422719a, pVar.f422719a) && kotlin.jvm.internal.o.b(this.f422720b, pVar.f422720b) && kotlin.jvm.internal.o.b(this.f422721c, pVar.f422721c) && kotlin.jvm.internal.o.b(this.f422722d, pVar.f422722d) && this.f422723e == pVar.f422723e && kotlin.jvm.internal.o.b(this.f422724f, pVar.f422724f) && kotlin.jvm.internal.o.b(this.f422725g, pVar.f422725g) && this.f422726h == pVar.f422726h && this.f422727i == pVar.f422727i && kotlin.jvm.internal.o.b(this.f422728j, pVar.f422728j) && kotlin.jvm.internal.o.b(this.f422729k, pVar.f422729k) && this.f422730l == pVar.f422730l && this.f422731m == pVar.f422731m && this.f422732n == pVar.f422732n && kotlin.jvm.internal.o.b(this.f422733o, pVar.f422733o) && this.f422734p == pVar.f422734p && this.f422735q == pVar.f422735q && kotlin.jvm.internal.o.b(this.f422736r, pVar.f422736r) && this.f422737s == pVar.f422737s && kotlin.jvm.internal.o.b(this.f422738t, pVar.f422738t) && kotlin.jvm.internal.o.b(this.f422739u, pVar.f422739u) && this.f422740v == pVar.f422740v && this.f422741w == pVar.f422741w && kotlin.jvm.internal.o.b(this.f422742x, pVar.f422742x) && kotlin.jvm.internal.o.b(this.f422743y, pVar.f422743y) && this.f422744z == pVar.f422744z && kotlin.jvm.internal.o.b(this.A, pVar.A) && this.B == pVar.B && this.C == pVar.C && kotlin.jvm.internal.o.b(this.D, pVar.D) && kotlin.jvm.internal.o.b(this.E, pVar.E);
    }

    public final long f() {
        return this.f422718J;
    }

    public final a0 g() {
        return this.H;
    }

    public final String h() {
        return this.f422719a;
    }

    public int hashCode() {
        String str = this.f422719a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.f422720b;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.f422721c;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.f422722d;
        int iHashCode4 = (((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Integer.hashCode(this.f422723e)) * 31;
        String str5 = this.f422724f;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        com.tencent.mm.protobuf.g gVar = this.f422725g;
        int iHashCode6 = (((((iHashCode5 + (gVar == null ? 0 : gVar.hashCode())) * 31) + Boolean.hashCode(this.f422726h)) * 31) + Integer.hashCode(this.f422727i)) * 31;
        FinderAuthInfo finderAuthInfo = this.f422728j;
        int iHashCode7 = (iHashCode6 + (finderAuthInfo == null ? 0 : finderAuthInfo.hashCode())) * 31;
        String str6 = this.f422729k;
        int iHashCode8 = (((((((iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31) + Integer.hashCode(this.f422730l)) * 31) + Integer.hashCode(this.f422731m)) * 31) + Boolean.hashCode(this.f422732n)) * 31;
        String str7 = this.f422733o;
        int iHashCode9 = (((((iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31) + Boolean.hashCode(this.f422734p)) * 31) + Long.hashCode(this.f422735q)) * 31;
        th1 th1Var = this.f422736r;
        int iHashCode10 = (((iHashCode9 + (th1Var == null ? 0 : th1Var.hashCode())) * 31) + Boolean.hashCode(this.f422737s)) * 31;
        Boolean bool = this.f422738t;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        iz3 iz3Var = this.f422739u;
        int iHashCode12 = (((((iHashCode11 + (iz3Var == null ? 0 : iz3Var.hashCode())) * 31) + Integer.hashCode(this.f422740v)) * 31) + Integer.hashCode(this.f422741w)) * 31;
        String str8 = this.f422742x;
        int iHashCode13 = (iHashCode12 + (str8 == null ? 0 : str8.hashCode())) * 31;
        com.tencent.mm.protobuf.g gVar2 = this.f422743y;
        int iHashCode14 = (((iHashCode13 + (gVar2 == null ? 0 : gVar2.hashCode())) * 31) + Long.hashCode(this.f422744z)) * 31;
        String str9 = this.A;
        int iHashCode15 = (((((iHashCode14 + (str9 == null ? 0 : str9.hashCode())) * 31) + Integer.hashCode(this.B)) * 31) + Long.hashCode(this.C)) * 31;
        FinderItem finderItem = this.D;
        int iHashCode16 = (iHashCode15 + (finderItem == null ? 0 : finderItem.hashCode())) * 31;
        String str10 = this.E;
        return iHashCode16 + (str10 != null ? str10.hashCode() : 0);
    }

    public final int i() {
        return this.f422741w;
    }

    public final String j() {
        return this.f422724f;
    }

    public final String k() {
        return this.f422721c;
    }

    public final boolean l() {
        int i16 = this.f422730l;
        return i16 == 1 || i16 == 2;
    }

    public final boolean m() {
        int i16 = this.f422730l;
        return i16 == 4 || i16 == 3;
    }

    public final boolean n() {
        return this.f422730l == 6;
    }

    public final Boolean o() {
        return this.f422738t;
    }

    public final boolean p() {
        return this.f422726h;
    }

    public final void q(boolean z16) {
        this.f422734p = z16;
    }

    public final void r(boolean z16) {
        this.f422732n = z16;
    }

    public final void s(Boolean bool) {
        this.f422738t = bool;
    }

    public final void t(long j16) {
        this.f422718J = j16;
    }

    public String toString() {
        return "FinderLiveLinkMicUser(sdkUserId=" + this.f422719a + ", headUrl=" + this.f422720b + ", username=" + this.f422721c + ", nickname=" + this.f422722d + ", micType=" + this.f422723e + ", sessionId=" + this.f422724f + ", pkSign=" + this.f422725g + ", isPkWithAnchor=" + this.f422726h + ", sdkLiveId=" + this.f422727i + ", authInfo=" + this.f422728j + ", signature=" + this.f422729k + ", micStatus=" + this.f422730l + ", liveContactFlag=" + this.f422731m + ", notTalking=" + this.f422732n + ", bgUrl=" + this.f422733o + ", audioMode=" + this.f422734p + ", userAttrFlag=" + this.f422735q + ", finderLiveContact=" + this.f422736r + ", isRandomMatch=" + this.f422737s + ", isOtherRoomUser=" + this.f422738t + ", liveRoomImg=" + this.f422739u + ", userState=" + this.f422740v + ", seatPosition=" + this.f422741w + ", applyId=" + this.f422742x + ", randomPkBuffer=" + this.f422743y + ", confirmExpiredTime=" + this.f422744z + ", boardKey=" + this.A + ", boardType=" + this.B + ", anchorPkExtFlag=" + this.C + ", finderItem=" + this.D + ", anchorSessionId=" + this.E + ')';
    }

    public final void u(a0 a0Var) {
        StringBuilder sb6 = new StringBuilder("update purchaseData: ");
        sb6.append(a0Var != null ? Integer.valueOf(a0Var.f422608a) : null);
        sb6.append(' ');
        sb6.append(a0Var != null ? a0Var.f422609b : null);
        sb6.append(' ');
        m2.j(this.F, sb6.toString(), null);
        this.H = a0Var;
    }

    public final void v(int i16) {
        this.f422741w = i16;
    }

    public final void w(int i16) {
        this.f422740v = i16;
    }

    public final void x() {
        m2.j(this.F, "transToLinkedState", null);
        int i16 = this.f422723e;
        this.f422730l = i16 == 2 ? 4 : i16 == 1 ? 3 : 0;
    }

    public final void y() {
        m2.j(this.F, "transToWaitingState", null);
        int i16 = 2;
        int i17 = this.f422723e;
        if (i17 != 2) {
            i16 = 1;
            if (i17 != 1) {
                i16 = 0;
            }
        }
        this.f422730l = i16;
    }
}
