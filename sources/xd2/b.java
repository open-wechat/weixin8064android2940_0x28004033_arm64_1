package xd2;

import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import java.util.LinkedList;
import wq4.a21;
import wq4.jp1;
import wq4.nf1;
import wq4.p72;

/* loaded from: classes.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f422610a;

    /* renamed from: b, reason: collision with root package name */
    public final int f422611b;

    /* renamed from: c, reason: collision with root package name */
    public final long f422612c;

    /* renamed from: d, reason: collision with root package name */
    public final int f422613d;

    /* renamed from: e, reason: collision with root package name */
    public final long f422614e;

    /* renamed from: f, reason: collision with root package name */
    public final int f422615f;

    /* renamed from: g, reason: collision with root package name */
    public final int f422616g;

    /* renamed from: h, reason: collision with root package name */
    public final long f422617h;

    /* renamed from: i, reason: collision with root package name */
    public final int f422618i;

    /* renamed from: j, reason: collision with root package name */
    public final long f422619j;

    /* renamed from: k, reason: collision with root package name */
    public final long f422620k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f422621l;

    /* renamed from: m, reason: collision with root package name */
    public final long f422622m;

    /* renamed from: n, reason: collision with root package name */
    public final long f422623n;

    /* renamed from: o, reason: collision with root package name */
    public final LinkedList f422624o;

    /* renamed from: p, reason: collision with root package name */
    public final int f422625p;

    /* renamed from: q, reason: collision with root package name */
    public final FinderJumpInfo f422626q;

    /* renamed from: r, reason: collision with root package name */
    public final int f422627r;

    /* renamed from: s, reason: collision with root package name */
    public final FinderJumpInfo f422628s;

    /* renamed from: t, reason: collision with root package name */
    public jp1 f422629t;

    /* renamed from: u, reason: collision with root package name */
    public final nf1 f422630u;

    /* renamed from: v, reason: collision with root package name */
    public final a21 f422631v;

    /* renamed from: w, reason: collision with root package name */
    public p72 f422632w;

    public b(int i16, int i17, long j16, int i18, long j17, int i19, int i26, long j18, int i27, long j19, long j26, boolean z16, long j27, long j28, LinkedList linkedList, int i28, FinderJumpInfo finderJumpInfo, int i29, FinderJumpInfo finderJumpInfo2, jp1 jp1Var, nf1 nf1Var, a21 a21Var, p72 p72Var, int i36, kotlin.jvm.internal.i iVar) {
        int i37 = (i36 & 1) != 0 ? 0 : i16;
        int i38 = (i36 & 2) != 0 ? 0 : i17;
        long j29 = (i36 & 4) != 0 ? 0L : j16;
        int i39 = (i36 & 8) != 0 ? 0 : i18;
        long j36 = (i36 & 16) != 0 ? 0L : j17;
        int i46 = (i36 & 32) != 0 ? 0 : i19;
        int i47 = (i36 & 64) != 0 ? 0 : i26;
        long j37 = (i36 & 128) != 0 ? 0L : j18;
        int i48 = (i36 & 256) != 0 ? 0 : i27;
        long j38 = (i36 & 512) != 0 ? 0L : j19;
        long j39 = (i36 & 1024) != 0 ? 0L : j26;
        boolean z17 = (i36 & 2048) != 0 ? false : z16;
        long j46 = (i36 & 4096) != 0 ? 0L : j27;
        long j47 = (i36 & 8192) != 0 ? 0L : j28;
        LinkedList jumpInfos = (i36 & 16384) != 0 ? new LinkedList() : linkedList;
        int i49 = (i36 & 32768) != 0 ? 0 : i28;
        FinderJumpInfo finderJumpInfo3 = (i36 & 65536) != 0 ? null : finderJumpInfo;
        int i56 = (i36 & 131072) != 0 ? 0 : i29;
        FinderJumpInfo finderJumpInfo4 = (i36 & 262144) != 0 ? null : finderJumpInfo2;
        jp1 jp1Var2 = (i36 & 524288) != 0 ? null : jp1Var;
        nf1 nf1Var2 = (i36 & 1048576) != 0 ? null : nf1Var;
        a21 a21Var2 = (i36 & 2097152) != 0 ? null : a21Var;
        p72 p72Var2 = (i36 & 4194304) != 0 ? null : p72Var;
        kotlin.jvm.internal.o.g(jumpInfos, "jumpInfos");
        this.f422610a = i37;
        this.f422611b = i38;
        this.f422612c = j29;
        this.f422613d = i39;
        this.f422614e = j36;
        this.f422615f = i46;
        this.f422616g = i47;
        this.f422617h = j37;
        this.f422618i = i48;
        this.f422619j = j38;
        this.f422620k = j39;
        this.f422621l = z17;
        this.f422622m = j46;
        this.f422623n = j47;
        this.f422624o = jumpInfos;
        this.f422625p = i49;
        this.f422626q = finderJumpInfo3;
        this.f422627r = i56;
        this.f422628s = finderJumpInfo4;
        this.f422629t = jp1Var2;
        this.f422630u = nf1Var2;
        this.f422631v = a21Var2;
        this.f422632w = p72Var2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f422610a == bVar.f422610a && this.f422611b == bVar.f422611b && this.f422612c == bVar.f422612c && this.f422613d == bVar.f422613d && this.f422614e == bVar.f422614e && this.f422615f == bVar.f422615f && this.f422616g == bVar.f422616g && this.f422617h == bVar.f422617h && this.f422618i == bVar.f422618i && this.f422619j == bVar.f422619j && this.f422620k == bVar.f422620k && this.f422621l == bVar.f422621l && this.f422622m == bVar.f422622m && this.f422623n == bVar.f422623n && kotlin.jvm.internal.o.b(this.f422624o, bVar.f422624o) && this.f422625p == bVar.f422625p && kotlin.jvm.internal.o.b(this.f422626q, bVar.f422626q) && this.f422627r == bVar.f422627r && kotlin.jvm.internal.o.b(this.f422628s, bVar.f422628s) && kotlin.jvm.internal.o.b(this.f422629t, bVar.f422629t) && kotlin.jvm.internal.o.b(this.f422630u, bVar.f422630u) && kotlin.jvm.internal.o.b(this.f422631v, bVar.f422631v) && kotlin.jvm.internal.o.b(this.f422632w, bVar.f422632w);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((Integer.hashCode(this.f422610a) * 31) + Integer.hashCode(this.f422611b)) * 31) + Long.hashCode(this.f422612c)) * 31) + Integer.hashCode(this.f422613d)) * 31) + Long.hashCode(this.f422614e)) * 31) + Integer.hashCode(this.f422615f)) * 31) + Integer.hashCode(this.f422616g)) * 31) + Long.hashCode(this.f422617h)) * 31) + Integer.hashCode(this.f422618i)) * 31) + Long.hashCode(this.f422619j)) * 31) + Long.hashCode(this.f422620k)) * 31) + Boolean.hashCode(this.f422621l)) * 31) + Long.hashCode(this.f422622m)) * 31) + Long.hashCode(this.f422623n)) * 31) + this.f422624o.hashCode()) * 31) + Integer.hashCode(this.f422625p)) * 31;
        FinderJumpInfo finderJumpInfo = this.f422626q;
        int iHashCode2 = (((iHashCode + (finderJumpInfo == null ? 0 : finderJumpInfo.hashCode())) * 31) + Integer.hashCode(this.f422627r)) * 31;
        FinderJumpInfo finderJumpInfo2 = this.f422628s;
        int iHashCode3 = (iHashCode2 + (finderJumpInfo2 == null ? 0 : finderJumpInfo2.hashCode())) * 31;
        jp1 jp1Var = this.f422629t;
        int iHashCode4 = (iHashCode3 + (jp1Var == null ? 0 : jp1Var.hashCode())) * 31;
        nf1 nf1Var = this.f422630u;
        int iHashCode5 = (iHashCode4 + (nf1Var == null ? 0 : nf1Var.hashCode())) * 31;
        a21 a21Var = this.f422631v;
        int iHashCode6 = (iHashCode5 + (a21Var == null ? 0 : a21Var.hashCode())) * 31;
        p72 p72Var = this.f422632w;
        return iHashCode6 + (p72Var != null ? p72Var.hashCode() : 0);
    }

    public String toString() {
        return "AnchorFinishInfo(duration=" + this.f422610a + ", audienceNum=" + this.f422611b + ", likeCount=" + this.f422612c + ", newFans=" + this.f422613d + ", wecoinHot=" + this.f422614e + ", maxOnlineCnt=" + this.f422615f + ", avgDuration=" + this.f422616g + ", totalGift=" + this.f422617h + ", bizLiveNewFansNum=" + this.f422618i + ",replayPrivilege:" + this.f422625p + ')';
    }
}
