package im2;

import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.LinkedList;
import wq4.a72;
import wq4.az0;
import wq4.e72;
import wq4.ex0;
import wq4.j82;
import wq4.lv0;
import wq4.my0;
import wq4.o04;
import wq4.p14;
import wq4.sf2;
import wq4.sw0;
import wq4.td2;
import wq4.uu0;
import wq4.vt2;
import wq4.z72;

/* loaded from: classes2.dex */
public final class s0 {
    public long A;
    public lv0 B;
    public uu0 C;
    public uu0 D;
    public ArrayList E;
    public sf2 F;
    public p14 G;
    public z72 H;
    public j82 I;

    /* renamed from: J, reason: collision with root package name */
    public String f271024J;
    public String K;
    public String L;
    public int M;
    public String N;
    public int O;
    public int P;
    public com.tencent.mm.protobuf.g Q;
    public com.tencent.mm.protobuf.g R;
    public com.tencent.mm.protobuf.g S;
    public com.tencent.mm.protobuf.g T;

    /* renamed from: a, reason: collision with root package name */
    public final int f271025a;

    /* renamed from: b, reason: collision with root package name */
    public final String f271026b;

    /* renamed from: c, reason: collision with root package name */
    public final o04 f271027c;

    /* renamed from: d, reason: collision with root package name */
    public final a72 f271028d;

    /* renamed from: e, reason: collision with root package name */
    public final ex0 f271029e;

    /* renamed from: f, reason: collision with root package name */
    public final int f271030f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f271031g;

    /* renamed from: h, reason: collision with root package name */
    public final String f271032h;

    /* renamed from: i, reason: collision with root package name */
    public final ArrayList f271033i;

    /* renamed from: j, reason: collision with root package name */
    public final boolean f271034j;

    /* renamed from: k, reason: collision with root package name */
    public final int f271035k;

    /* renamed from: l, reason: collision with root package name */
    public final my0 f271036l;

    /* renamed from: m, reason: collision with root package name */
    public final String f271037m;

    /* renamed from: n, reason: collision with root package name */
    public final String f271038n;

    /* renamed from: o, reason: collision with root package name */
    public final int f271039o;

    /* renamed from: p, reason: collision with root package name */
    public final td2 f271040p;

    /* renamed from: q, reason: collision with root package name */
    public final FinderItem f271041q;

    /* renamed from: r, reason: collision with root package name */
    public final LinkedList f271042r;

    /* renamed from: s, reason: collision with root package name */
    public final vt2 f271043s;

    /* renamed from: t, reason: collision with root package name */
    public final e72 f271044t;

    /* renamed from: u, reason: collision with root package name */
    public final az0 f271045u;

    /* renamed from: v, reason: collision with root package name */
    public final long f271046v;

    /* renamed from: w, reason: collision with root package name */
    public final int f271047w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f271048x;

    /* renamed from: y, reason: collision with root package name */
    public String f271049y;

    /* renamed from: z, reason: collision with root package name */
    public sw0 f271050z;

    public s0(int i16, String description, o04 o04Var, a72 a72Var, ex0 ex0Var, int i17, boolean z16, String str, ArrayList arrayList, boolean z17, int i18, my0 my0Var, String str2, String str3, int i19, td2 td2Var, FinderItem finderItem, LinkedList jumpInfoList, vt2 vt2Var, e72 e72Var, az0 az0Var, long j16, int i26, boolean z18, int i27, kotlin.jvm.internal.i iVar) {
        a72 a72Var2 = (i27 & 8) != 0 ? null : a72Var;
        ex0 ex0Var2 = (i27 & 16) != 0 ? null : ex0Var;
        String videoPathBeforeCut = (i27 & 128) != 0 ? "" : str;
        boolean z19 = (i27 & 512) != 0 ? false : z17;
        int i28 = (i27 & 1024) != 0 ? 0 : i18;
        my0 my0Var2 = (i27 & 2048) != 0 ? null : my0Var;
        String remoteUrl = (i27 & 4096) != 0 ? "" : str2;
        String paramsJson = (i27 & 8192) != 0 ? "" : str3;
        int i29 = (i27 & 16384) != 0 ? 0 : i19;
        td2 td2Var2 = (i27 & 32768) != 0 ? null : td2Var;
        FinderItem finderItem2 = (i27 & 65536) != 0 ? null : finderItem;
        vt2 vt2Var2 = (i27 & 262144) != 0 ? null : vt2Var;
        e72 e72Var2 = (i27 & 524288) != 0 ? null : e72Var;
        az0 az0Var2 = (i27 & 1048576) != 0 ? null : az0Var;
        long j17 = (i27 & 2097152) != 0 ? 0L : j16;
        int i36 = (i27 & 4194304) != 0 ? 0 : i26;
        boolean z26 = (i27 & 8388608) != 0 ? false : z18;
        kotlin.jvm.internal.o.g(description, "description");
        kotlin.jvm.internal.o.g(videoPathBeforeCut, "videoPathBeforeCut");
        kotlin.jvm.internal.o.g(remoteUrl, "remoteUrl");
        kotlin.jvm.internal.o.g(paramsJson, "paramsJson");
        kotlin.jvm.internal.o.g(jumpInfoList, "jumpInfoList");
        this.f271025a = i16;
        this.f271026b = description;
        this.f271027c = o04Var;
        this.f271028d = a72Var2;
        this.f271029e = ex0Var2;
        this.f271030f = i17;
        this.f271031g = z16;
        this.f271032h = videoPathBeforeCut;
        this.f271033i = arrayList;
        this.f271034j = z19;
        this.f271035k = i28;
        this.f271036l = my0Var2;
        this.f271037m = remoteUrl;
        this.f271038n = paramsJson;
        this.f271039o = i29;
        this.f271040p = td2Var2;
        this.f271041q = finderItem2;
        this.f271042r = jumpInfoList;
        this.f271043s = vt2Var2;
        this.f271044t = e72Var2;
        this.f271045u = az0Var2;
        this.f271046v = j17;
        this.f271047w = i36;
        this.f271048x = z26;
        this.f271049y = "";
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s0)) {
            return false;
        }
        s0 s0Var = (s0) obj;
        return this.f271025a == s0Var.f271025a && kotlin.jvm.internal.o.b(this.f271026b, s0Var.f271026b) && kotlin.jvm.internal.o.b(this.f271027c, s0Var.f271027c) && kotlin.jvm.internal.o.b(this.f271028d, s0Var.f271028d) && kotlin.jvm.internal.o.b(this.f271029e, s0Var.f271029e) && this.f271030f == s0Var.f271030f && this.f271031g == s0Var.f271031g && kotlin.jvm.internal.o.b(this.f271032h, s0Var.f271032h) && kotlin.jvm.internal.o.b(this.f271033i, s0Var.f271033i) && this.f271034j == s0Var.f271034j && this.f271035k == s0Var.f271035k && kotlin.jvm.internal.o.b(this.f271036l, s0Var.f271036l) && kotlin.jvm.internal.o.b(this.f271037m, s0Var.f271037m) && kotlin.jvm.internal.o.b(this.f271038n, s0Var.f271038n) && this.f271039o == s0Var.f271039o && kotlin.jvm.internal.o.b(this.f271040p, s0Var.f271040p) && kotlin.jvm.internal.o.b(this.f271041q, s0Var.f271041q) && kotlin.jvm.internal.o.b(this.f271042r, s0Var.f271042r) && kotlin.jvm.internal.o.b(this.f271043s, s0Var.f271043s) && kotlin.jvm.internal.o.b(this.f271044t, s0Var.f271044t) && kotlin.jvm.internal.o.b(this.f271045u, s0Var.f271045u) && this.f271046v == s0Var.f271046v && this.f271047w == s0Var.f271047w && this.f271048x == s0Var.f271048x;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f271025a) * 31) + this.f271026b.hashCode()) * 31;
        o04 o04Var = this.f271027c;
        int iHashCode2 = (iHashCode + (o04Var == null ? 0 : o04Var.hashCode())) * 31;
        a72 a72Var = this.f271028d;
        int iHashCode3 = (iHashCode2 + (a72Var == null ? 0 : a72Var.hashCode())) * 31;
        ex0 ex0Var = this.f271029e;
        int iHashCode4 = (((((((iHashCode3 + (ex0Var == null ? 0 : ex0Var.hashCode())) * 31) + Integer.hashCode(this.f271030f)) * 31) + Boolean.hashCode(this.f271031g)) * 31) + this.f271032h.hashCode()) * 31;
        ArrayList arrayList = this.f271033i;
        int iHashCode5 = (((((iHashCode4 + (arrayList == null ? 0 : arrayList.hashCode())) * 31) + Boolean.hashCode(this.f271034j)) * 31) + Integer.hashCode(this.f271035k)) * 31;
        my0 my0Var = this.f271036l;
        int iHashCode6 = (((((((iHashCode5 + (my0Var == null ? 0 : my0Var.hashCode())) * 31) + this.f271037m.hashCode()) * 31) + this.f271038n.hashCode()) * 31) + Integer.hashCode(this.f271039o)) * 31;
        td2 td2Var = this.f271040p;
        int iHashCode7 = (iHashCode6 + (td2Var == null ? 0 : td2Var.hashCode())) * 31;
        FinderItem finderItem = this.f271041q;
        int iHashCode8 = (((iHashCode7 + (finderItem == null ? 0 : finderItem.hashCode())) * 31) + this.f271042r.hashCode()) * 31;
        vt2 vt2Var = this.f271043s;
        int iHashCode9 = (iHashCode8 + (vt2Var == null ? 0 : vt2Var.hashCode())) * 31;
        e72 e72Var = this.f271044t;
        int iHashCode10 = (iHashCode9 + (e72Var == null ? 0 : e72Var.hashCode())) * 31;
        az0 az0Var = this.f271045u;
        return ((((((iHashCode10 + (az0Var != null ? az0Var.hashCode() : 0)) * 31) + Long.hashCode(this.f271046v)) * 31) + Integer.hashCode(this.f271047w)) * 31) + Boolean.hashCode(this.f271048x);
    }

    public String toString() {
        return "HoldingPostData(mediaType=" + this.f271025a + ", description=" + this.f271026b + ", localContent=" + this.f271027c + ", location=" + this.f271028d + ", extendedReading=" + this.f271029e + ", originalFlag=" + this.f271030f + ", isFromCamera=" + this.f271031g + ", videoPathBeforeCut=" + this.f271032h + ", atContactList=" + this.f271033i + ", isLongVideo=" + this.f271034j + ", objectType=" + this.f271035k + ", fromAppInfo=" + this.f271036l + ", remoteUrl=" + this.f271037m + ", paramsJson=" + this.f271038n + ", sdkShareType=" + this.f271039o + ", activityEvent=" + this.f271040p + ", draftFinderItem=" + this.f271041q + ", jumpInfoList=" + this.f271042r + ", videoTemplateInfo=" + this.f271043s + ", mjPublisherInfo=" + this.f271044t + ", reportInfo=" + this.f271045u + ", postFlag=" + this.f271046v + ", watermarkFlag=" + this.f271047w + ", copyFirst=" + this.f271048x + ')';
    }
}
