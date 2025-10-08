package xd2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.LinkedList;
import wq4.c22;
import wq4.ct0;
import wq4.y71;

/* loaded from: classes2.dex */
public final class q {

    /* renamed from: a, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f422745a;

    /* renamed from: b, reason: collision with root package name */
    public long f422746b;

    /* renamed from: c, reason: collision with root package name */
    public String f422747c;

    /* renamed from: d, reason: collision with root package name */
    public y71 f422748d;

    /* renamed from: e, reason: collision with root package name */
    public FinderObject f422749e;

    /* renamed from: f, reason: collision with root package name */
    public int f422750f;

    /* renamed from: g, reason: collision with root package name */
    public String f422751g;

    /* renamed from: h, reason: collision with root package name */
    public int f422752h;

    /* renamed from: i, reason: collision with root package name */
    public float f422753i;

    /* renamed from: j, reason: collision with root package name */
    public float f422754j;

    /* renamed from: k, reason: collision with root package name */
    public int f422755k;

    /* renamed from: l, reason: collision with root package name */
    public int f422756l;

    /* renamed from: m, reason: collision with root package name */
    public String f422757m;

    /* renamed from: n, reason: collision with root package name */
    public ct0 f422758n;

    /* renamed from: o, reason: collision with root package name */
    public int f422759o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f422760p;

    /* renamed from: q, reason: collision with root package name */
    public int f422761q;

    /* renamed from: r, reason: collision with root package name */
    public c22 f422762r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f422763s;

    /* renamed from: t, reason: collision with root package name */
    public String f422764t;

    public q(com.tencent.mm.protobuf.g gVar, long j16, String str, y71 y71Var, FinderObject finderObject, int i16, String str2, int i17, float f16, float f17, int i18, int i19, String str3, ct0 ct0Var, int i26, LinkedList linkedList, int i27, c22 c22Var, boolean z16, String str4, int i28, kotlin.jvm.internal.i iVar) {
        int i29;
        LinkedList readList;
        com.tencent.mm.protobuf.g gVar2 = (i28 & 1) != 0 ? null : gVar;
        long j17 = (i28 & 2) != 0 ? 0L : j16;
        String str5 = (i28 & 4) != 0 ? "" : str;
        y71 y71Var2 = (i28 & 8) != 0 ? null : y71Var;
        FinderObject finderObject2 = (i28 & 16) != 0 ? null : finderObject;
        int i36 = (i28 & 32) != 0 ? 3 : i16;
        String nonceId = (i28 & 64) == 0 ? str2 : "";
        int i37 = (i28 & 128) != 0 ? 0 : i17;
        float f18 = (i28 & 256) != 0 ? 0.0f : f16;
        float f19 = (i28 & 512) == 0 ? f17 : 0.0f;
        int i38 = (i28 & 1024) != 0 ? 0 : i18;
        int i39 = (i28 & 2048) != 0 ? -1 : i19;
        String str6 = (i28 & 4096) != 0 ? null : str3;
        ct0 ct0Var2 = (i28 & 8192) != 0 ? null : ct0Var;
        int i46 = (i28 & 16384) != 0 ? 0 : i26;
        if ((i28 & 32768) != 0) {
            i29 = i46;
            readList = new LinkedList();
        } else {
            i29 = i46;
            readList = linkedList;
        }
        int i47 = (i28 & 65536) != 0 ? 0 : i27;
        c22 c22Var2 = (i28 & 131072) != 0 ? null : c22Var;
        boolean z17 = (i28 & 262144) != 0 ? false : z16;
        String str7 = (i28 & 524288) != 0 ? null : str4;
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(readList, "readList");
        this.f422745a = gVar2;
        this.f422746b = j17;
        this.f422747c = str5;
        this.f422748d = y71Var2;
        this.f422749e = finderObject2;
        this.f422750f = i36;
        this.f422751g = nonceId;
        this.f422752h = i37;
        this.f422753i = f18;
        this.f422754j = f19;
        this.f422755k = i38;
        this.f422756l = i39;
        this.f422757m = str6;
        this.f422758n = ct0Var2;
        this.f422759o = i29;
        this.f422760p = readList;
        this.f422761q = i47;
        this.f422762r = c22Var2;
        this.f422763s = z17;
        this.f422764t = str7;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof q)) {
            return false;
        }
        q qVar = (q) obj;
        return kotlin.jvm.internal.o.b(this.f422745a, qVar.f422745a) && this.f422746b == qVar.f422746b && kotlin.jvm.internal.o.b(this.f422747c, qVar.f422747c) && kotlin.jvm.internal.o.b(this.f422748d, qVar.f422748d) && kotlin.jvm.internal.o.b(this.f422749e, qVar.f422749e) && this.f422750f == qVar.f422750f && kotlin.jvm.internal.o.b(this.f422751g, qVar.f422751g) && this.f422752h == qVar.f422752h && Float.compare(this.f422753i, qVar.f422753i) == 0 && Float.compare(this.f422754j, qVar.f422754j) == 0 && this.f422755k == qVar.f422755k && this.f422756l == qVar.f422756l && kotlin.jvm.internal.o.b(this.f422757m, qVar.f422757m) && kotlin.jvm.internal.o.b(this.f422758n, qVar.f422758n) && this.f422759o == qVar.f422759o && kotlin.jvm.internal.o.b(this.f422760p, qVar.f422760p) && this.f422761q == qVar.f422761q && kotlin.jvm.internal.o.b(this.f422762r, qVar.f422762r) && this.f422763s == qVar.f422763s && kotlin.jvm.internal.o.b(this.f422764t, qVar.f422764t);
    }

    public int hashCode() {
        com.tencent.mm.protobuf.g gVar = this.f422745a;
        int iHashCode = (((gVar == null ? 0 : gVar.hashCode()) * 31) + Long.hashCode(this.f422746b)) * 31;
        String str = this.f422747c;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        y71 y71Var = this.f422748d;
        int iHashCode3 = (iHashCode2 + (y71Var == null ? 0 : y71Var.hashCode())) * 31;
        FinderObject finderObject = this.f422749e;
        int iHashCode4 = (((((((((((((((iHashCode3 + (finderObject == null ? 0 : finderObject.hashCode())) * 31) + Integer.hashCode(this.f422750f)) * 31) + this.f422751g.hashCode()) * 31) + Integer.hashCode(this.f422752h)) * 31) + Float.hashCode(this.f422753i)) * 31) + Float.hashCode(this.f422754j)) * 31) + Integer.hashCode(this.f422755k)) * 31) + Integer.hashCode(this.f422756l)) * 31;
        String str2 = this.f422757m;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        ct0 ct0Var = this.f422758n;
        int iHashCode6 = (((((((iHashCode5 + (ct0Var == null ? 0 : ct0Var.hashCode())) * 31) + Integer.hashCode(this.f422759o)) * 31) + this.f422760p.hashCode()) * 31) + Integer.hashCode(this.f422761q)) * 31;
        c22 c22Var = this.f422762r;
        int iHashCode7 = (((iHashCode6 + (c22Var == null ? 0 : c22Var.hashCode())) * 31) + Boolean.hashCode(this.f422763s)) * 31;
        String str3 = this.f422764t;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public String toString() {
        return "FinderLiveRelatedLoaderParam(lastBuf=" + this.f422745a + ", objectId=" + this.f422746b + ", sessionBuffer=" + this.f422747c + ", lbsTabTipsInfo=" + this.f422748d + ", targetFeedObject=" + this.f422749e + ", tabType=" + this.f422750f + ", nonceId=" + this.f422751g + ", scene=" + this.f422752h + ", long=" + this.f422753i + ", lat=" + this.f422754j + ", commentScene=" + this.f422755k + ", pullMoreType=" + this.f422756l + ", contextId=" + this.f422757m + ", byPassInfo=" + this.f422758n + ", enterScene=" + this.f422759o + ", readList=" + this.f422760p + ", curIndex=" + this.f422761q + ", squareEntranceInfo=" + this.f422762r + ", isFirstPagePreload=" + this.f422763s + ", feedColumnVMKey=" + this.f422764t + ')';
    }
}
