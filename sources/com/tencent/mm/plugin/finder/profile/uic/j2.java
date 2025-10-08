package com.tencent.mm.plugin.finder.profile.uic;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.util.LinkedList;
import java.util.List;
import wq4.a92;
import wq4.au2;
import wq4.dt2;
import wq4.eb2;
import wq4.gu2;
import wq4.iy0;
import wq4.kt2;
import wq4.ln0;
import wq4.nr0;
import wq4.nv1;
import wq4.r61;
import wq4.rv1;
import wq4.s72;
import wq4.sv1;
import wq4.sw0;
import wq4.va1;
import wq4.xs2;
import wq4.yi2;

/* loaded from: classes2.dex */
public final class j2 {
    public dt2 A;
    public iy0 B;
    public nv1 C;
    public kt2 D;
    public FinderJumpInfo E;

    /* renamed from: a */
    public int f116958a;

    /* renamed from: b */
    public int f116959b;

    /* renamed from: c */
    public int f116960c;

    /* renamed from: d */
    public LinkedList f116961d;

    /* renamed from: e */
    public rv1 f116962e;

    /* renamed from: f */
    public gu2 f116963f;

    /* renamed from: g */
    public nr0 f116964g;

    /* renamed from: h */
    public sw0 f116965h;

    /* renamed from: i */
    public q12.i f116966i;

    /* renamed from: j */
    public xs2 f116967j;

    /* renamed from: k */
    public au2 f116968k;

    /* renamed from: l */
    public sv1 f116969l;

    /* renamed from: m */
    public List f116970m;

    /* renamed from: n */
    public va1 f116971n;

    /* renamed from: o */
    public r61 f116972o;

    /* renamed from: p */
    public s72 f116973p;

    /* renamed from: q */
    public r61 f116974q;

    /* renamed from: r */
    public FinderJumpInfo f116975r;

    /* renamed from: s */
    public yi2 f116976s;

    /* renamed from: t */
    public eb2 f116977t;

    /* renamed from: u */
    public ln0 f116978u;

    /* renamed from: v */
    public a92 f116979v;

    /* renamed from: w */
    public boolean f116980w;

    /* renamed from: x */
    public boolean f116981x;

    /* renamed from: y */
    public oh5.l f116982y;

    /* renamed from: z */
    public int f116983z;

    public j2(int i16, int i17, int i18, LinkedList linkedList, rv1 rv1Var, gu2 gu2Var, nr0 nr0Var, sw0 sw0Var, q12.i iVar, xs2 xs2Var, au2 au2Var, sv1 sv1Var, List list, va1 va1Var, r61 r61Var, s72 s72Var, r61 r61Var2, FinderJumpInfo finderJumpInfo, yi2 yi2Var, eb2 eb2Var, ln0 ln0Var, a92 a92Var, boolean z16, boolean z17, oh5.l lVar, int i19, dt2 dt2Var, iy0 iy0Var, nv1 nv1Var, kt2 kt2Var, FinderJumpInfo finderJumpInfo2, int i26, kotlin.jvm.internal.i iVar2) {
        int i27 = (i26 & 1) != 0 ? -1 : i16;
        int i28 = (i26 & 2) != 0 ? -1 : i17;
        int i29 = (i26 & 4) == 0 ? i18 : -1;
        LinkedList userTags = (i26 & 8) != 0 ? new LinkedList() : linkedList;
        rv1 rv1Var2 = (i26 & 16) != 0 ? null : rv1Var;
        gu2 gu2Var2 = (i26 & 32) != 0 ? null : gu2Var;
        nr0 nr0Var2 = (i26 & 64) != 0 ? null : nr0Var;
        sw0 sw0Var2 = (i26 & 128) != 0 ? null : sw0Var;
        q12.i iVar3 = (i26 & 256) != 0 ? null : iVar;
        xs2 xs2Var2 = (i26 & 512) != 0 ? null : xs2Var;
        au2 au2Var2 = (i26 & 1024) != 0 ? null : au2Var;
        sv1 sv1Var2 = (i26 & 2048) != 0 ? null : sv1Var;
        List list2 = (i26 & 4096) != 0 ? null : list;
        va1 va1Var2 = (i26 & 8192) != 0 ? null : va1Var;
        r61 r61Var3 = (i26 & 16384) != 0 ? null : r61Var;
        s72 s72Var2 = (i26 & 32768) != 0 ? null : s72Var;
        r61 r61Var4 = (i26 & 65536) != 0 ? null : r61Var2;
        FinderJumpInfo finderJumpInfo3 = (i26 & 131072) != 0 ? null : finderJumpInfo;
        yi2 yi2Var2 = (i26 & 262144) != 0 ? null : yi2Var;
        eb2 eb2Var2 = (i26 & 524288) != 0 ? null : eb2Var;
        ln0 ln0Var2 = (i26 & 1048576) != 0 ? null : ln0Var;
        a92 a92Var2 = (i26 & 2097152) != 0 ? null : a92Var;
        boolean z18 = (i26 & 4194304) != 0 ? false : z16;
        boolean z19 = (i26 & 8388608) != 0 ? false : z17;
        oh5.l lVar2 = (i26 & TPMediaCodecProfileLevel.HEVCMainTierLevel62) != 0 ? null : lVar;
        int i36 = (i26 & TPMediaCodecProfileLevel.HEVCHighTierLevel62) != 0 ? 0 : i19;
        dt2 dt2Var2 = (i26 & 67108864) != 0 ? null : dt2Var;
        iy0 iy0Var2 = (i26 & 134217728) != 0 ? null : iy0Var;
        nv1 nv1Var2 = (i26 & 268435456) != 0 ? null : nv1Var;
        kt2 kt2Var2 = (i26 & 536870912) != 0 ? null : kt2Var;
        FinderJumpInfo finderJumpInfo4 = (i26 & 1073741824) != 0 ? null : finderJumpInfo2;
        kotlin.jvm.internal.o.g(userTags, "userTags");
        this.f116958a = i27;
        this.f116959b = i28;
        this.f116960c = i29;
        this.f116961d = userTags;
        this.f116962e = rv1Var2;
        this.f116963f = gu2Var2;
        this.f116964g = nr0Var2;
        this.f116965h = sw0Var2;
        this.f116966i = iVar3;
        this.f116967j = xs2Var2;
        this.f116968k = au2Var2;
        this.f116969l = sv1Var2;
        this.f116970m = list2;
        this.f116971n = va1Var2;
        this.f116972o = r61Var3;
        this.f116973p = s72Var2;
        this.f116974q = r61Var4;
        this.f116975r = finderJumpInfo3;
        this.f116976s = yi2Var2;
        this.f116977t = eb2Var2;
        this.f116978u = ln0Var2;
        this.f116979v = a92Var2;
        this.f116980w = z18;
        this.f116981x = z19;
        this.f116982y = lVar2;
        this.f116983z = i36;
        this.A = dt2Var2;
        this.B = iy0Var2;
        this.C = nv1Var2;
        this.D = kt2Var2;
        this.E = finderJumpInfo4;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2)) {
            return false;
        }
        j2 j2Var = (j2) obj;
        return this.f116958a == j2Var.f116958a && this.f116959b == j2Var.f116959b && this.f116960c == j2Var.f116960c && kotlin.jvm.internal.o.b(this.f116961d, j2Var.f116961d) && kotlin.jvm.internal.o.b(this.f116962e, j2Var.f116962e) && kotlin.jvm.internal.o.b(this.f116963f, j2Var.f116963f) && kotlin.jvm.internal.o.b(this.f116964g, j2Var.f116964g) && kotlin.jvm.internal.o.b(this.f116965h, j2Var.f116965h) && kotlin.jvm.internal.o.b(this.f116966i, j2Var.f116966i) && kotlin.jvm.internal.o.b(this.f116967j, j2Var.f116967j) && kotlin.jvm.internal.o.b(this.f116968k, j2Var.f116968k) && kotlin.jvm.internal.o.b(this.f116969l, j2Var.f116969l) && kotlin.jvm.internal.o.b(this.f116970m, j2Var.f116970m) && kotlin.jvm.internal.o.b(this.f116971n, j2Var.f116971n) && kotlin.jvm.internal.o.b(this.f116972o, j2Var.f116972o) && kotlin.jvm.internal.o.b(this.f116973p, j2Var.f116973p) && kotlin.jvm.internal.o.b(this.f116974q, j2Var.f116974q) && kotlin.jvm.internal.o.b(this.f116975r, j2Var.f116975r) && kotlin.jvm.internal.o.b(this.f116976s, j2Var.f116976s) && kotlin.jvm.internal.o.b(this.f116977t, j2Var.f116977t) && kotlin.jvm.internal.o.b(this.f116978u, j2Var.f116978u) && kotlin.jvm.internal.o.b(this.f116979v, j2Var.f116979v) && this.f116980w == j2Var.f116980w && this.f116981x == j2Var.f116981x && kotlin.jvm.internal.o.b(this.f116982y, j2Var.f116982y) && this.f116983z == j2Var.f116983z && kotlin.jvm.internal.o.b(this.A, j2Var.A) && kotlin.jvm.internal.o.b(this.B, j2Var.B) && kotlin.jvm.internal.o.b(this.C, j2Var.C) && kotlin.jvm.internal.o.b(this.D, j2Var.D) && kotlin.jvm.internal.o.b(this.E, j2Var.E);
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.f116958a) * 31) + Integer.hashCode(this.f116959b)) * 31) + Integer.hashCode(this.f116960c)) * 31) + this.f116961d.hashCode()) * 31;
        rv1 rv1Var = this.f116962e;
        int iHashCode2 = (iHashCode + (rv1Var == null ? 0 : rv1Var.hashCode())) * 31;
        gu2 gu2Var = this.f116963f;
        int iHashCode3 = (iHashCode2 + (gu2Var == null ? 0 : gu2Var.hashCode())) * 31;
        nr0 nr0Var = this.f116964g;
        int iHashCode4 = (iHashCode3 + (nr0Var == null ? 0 : nr0Var.hashCode())) * 31;
        sw0 sw0Var = this.f116965h;
        int iHashCode5 = (iHashCode4 + (sw0Var == null ? 0 : sw0Var.hashCode())) * 31;
        q12.i iVar = this.f116966i;
        int iHashCode6 = (iHashCode5 + (iVar == null ? 0 : iVar.hashCode())) * 31;
        xs2 xs2Var = this.f116967j;
        int iHashCode7 = (iHashCode6 + (xs2Var == null ? 0 : xs2Var.hashCode())) * 31;
        au2 au2Var = this.f116968k;
        int iHashCode8 = (iHashCode7 + (au2Var == null ? 0 : au2Var.hashCode())) * 31;
        sv1 sv1Var = this.f116969l;
        int iHashCode9 = (iHashCode8 + (sv1Var == null ? 0 : sv1Var.hashCode())) * 31;
        List list = this.f116970m;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        va1 va1Var = this.f116971n;
        int iHashCode11 = (iHashCode10 + (va1Var == null ? 0 : va1Var.hashCode())) * 31;
        r61 r61Var = this.f116972o;
        int iHashCode12 = (iHashCode11 + (r61Var == null ? 0 : r61Var.hashCode())) * 31;
        s72 s72Var = this.f116973p;
        int iHashCode13 = (iHashCode12 + (s72Var == null ? 0 : s72Var.hashCode())) * 31;
        r61 r61Var2 = this.f116974q;
        int iHashCode14 = (iHashCode13 + (r61Var2 == null ? 0 : r61Var2.hashCode())) * 31;
        FinderJumpInfo finderJumpInfo = this.f116975r;
        int iHashCode15 = (iHashCode14 + (finderJumpInfo == null ? 0 : finderJumpInfo.hashCode())) * 31;
        yi2 yi2Var = this.f116976s;
        int iHashCode16 = (iHashCode15 + (yi2Var == null ? 0 : yi2Var.hashCode())) * 31;
        eb2 eb2Var = this.f116977t;
        int iHashCode17 = (iHashCode16 + (eb2Var == null ? 0 : eb2Var.hashCode())) * 31;
        ln0 ln0Var = this.f116978u;
        int iHashCode18 = (iHashCode17 + (ln0Var == null ? 0 : ln0Var.hashCode())) * 31;
        a92 a92Var = this.f116979v;
        int iHashCode19 = (((((iHashCode18 + (a92Var == null ? 0 : a92Var.hashCode())) * 31) + Boolean.hashCode(this.f116980w)) * 31) + Boolean.hashCode(this.f116981x)) * 31;
        oh5.l lVar = this.f116982y;
        int iHashCode20 = (((iHashCode19 + (lVar == null ? 0 : lVar.hashCode())) * 31) + Integer.hashCode(this.f116983z)) * 31;
        dt2 dt2Var = this.A;
        int iHashCode21 = (iHashCode20 + (dt2Var == null ? 0 : dt2Var.hashCode())) * 31;
        iy0 iy0Var = this.B;
        int iHashCode22 = (iHashCode21 + (iy0Var == null ? 0 : iy0Var.hashCode())) * 31;
        nv1 nv1Var = this.C;
        int iHashCode23 = (iHashCode22 + (nv1Var == null ? 0 : nv1Var.hashCode())) * 31;
        kt2 kt2Var = this.D;
        int iHashCode24 = (iHashCode23 + (kt2Var == null ? 0 : kt2Var.hashCode())) * 31;
        FinderJumpInfo finderJumpInfo2 = this.E;
        return iHashCode24 + (finderJumpInfo2 != null ? finderJumpInfo2.hashCode() : 0);
    }

    public String toString() {
        return "UserExtInfo(friendFollowCount=" + this.f116958a + ", fansCount=" + this.f116959b + ", originCount=" + this.f116960c + ", userTags=" + this.f116961d + ", finderLiveNoticInfo=" + this.f116962e + ", shopInfo=" + this.f116963f + ", bizInfo=" + this.f116964g + ", eventInfo=" + this.f116965h + ", logOutInfo=" + this.f116966i + ", poiInfo=" + this.f116967j + ", weComInfo=" + this.f116968k + ", finderLiveNoticeListInfo=" + this.f116969l + ", jumpInfo=" + this.f116970m + ", liveAnchorStat=" + this.f116971n + ", ipRegionInfo=" + this.f116972o + ", mcnInfo=" + this.f116973p + ", attrRegionInfo=" + this.f116974q + ", productInfo=" + this.f116975r + ", profileBanner=" + this.f116976s + ", radio=" + this.f116977t + ", memberZoneHomeInfo=" + this.f116978u + ", mileStone=" + this.f116979v + ", lockFlag=" + this.f116980w + ", mvObjectMoveFlag=" + this.f116981x + ", postTipsInfo=" + this.f116982y + ", memberStatus=" + this.f116983z + ", signatureFoldInfo=" + this.A + ", nickanmeUpdateInfo=" + this.B + ", nextLiveNotificationInfo=" + this.C + ", protectInfo=" + this.D + ", searchJumpInfo=" + this.E + ')';
    }
}
