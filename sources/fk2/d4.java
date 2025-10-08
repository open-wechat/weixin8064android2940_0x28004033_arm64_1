package fk2;

import android.media.AudioManager;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Vector;
import java.util.concurrent.ConcurrentHashMap;
import nt0.kc;
import wq4.q04;
import wq4.xo5;

/* loaded from: classes2.dex */
public final class d4 {

    /* renamed from: p0 */
    public static final b4 f230249p0 = new b4(null);
    public int A;
    public int B;
    public int C;
    public int D;
    public long E;
    public int F;
    public int G;
    public int H;
    public long I;

    /* renamed from: J */
    public long f230250J;
    public long K;
    public long L;
    public long M;
    public int N;
    public int O;
    public String P;
    public Vector Q;
    public int R;
    public int S;
    public String T;
    public int U;
    public int V;
    public String W;
    public sf2.j5 X;
    public int Y;
    public e32.a Z;

    /* renamed from: a */
    public final long f230251a;

    /* renamed from: a0 */
    public Vector f230252a0;

    /* renamed from: b */
    public final long f230253b;

    /* renamed from: b0 */
    public final LinkedList f230254b0;

    /* renamed from: c */
    public final FinderItem f230255c;

    /* renamed from: c0 */
    public int f230256c0;

    /* renamed from: d */
    public final c75.v0 f230257d;

    /* renamed from: d0 */
    public long f230258d0;

    /* renamed from: e */
    public final boolean f230259e;

    /* renamed from: e0 */
    public long f230260e0;

    /* renamed from: f */
    public final fn2.m0 f230261f;

    /* renamed from: f0 */
    public long f230262f0;

    /* renamed from: g */
    public long f230263g;

    /* renamed from: g0 */
    public int f230264g0;

    /* renamed from: h */
    public int f230265h;

    /* renamed from: h0 */
    public int f230266h0;

    /* renamed from: i */
    public int f230267i;

    /* renamed from: i0 */
    public String f230268i0;

    /* renamed from: j */
    public long f230269j;

    /* renamed from: j0 */
    public int f230270j0;

    /* renamed from: k */
    public long[] f230271k;

    /* renamed from: k0 */
    public int f230272k0;

    /* renamed from: l */
    public long[] f230273l;

    /* renamed from: l0 */
    public int f230274l0;

    /* renamed from: m */
    public int[] f230275m;

    /* renamed from: m0 */
    public int f230276m0;

    /* renamed from: n */
    public int[] f230277n;

    /* renamed from: n0 */
    public xo5 f230278n0;

    /* renamed from: o */
    public int f230279o;

    /* renamed from: o0 */
    public LinkedList f230280o0;

    /* renamed from: p */
    public int f230281p;

    /* renamed from: q */
    public int f230282q;

    /* renamed from: r */
    public int f230283r;

    /* renamed from: s */
    public int f230284s;

    /* renamed from: t */
    public int f230285t;

    /* renamed from: u */
    public int f230286u;

    /* renamed from: v */
    public final List f230287v;

    /* renamed from: w */
    public int f230288w;

    /* renamed from: x */
    public int f230289x;

    /* renamed from: y */
    public int f230290y;

    /* renamed from: z */
    public int f230291z;

    public d4(long j16, long j17, FinderItem finderItem, c75.v0 v0Var, boolean z16, fn2.m0 m0Var) {
        ConcurrentHashMap concurrentHashMap;
        fn2.d0 d0Var;
        LinkedList<q04> mediaList;
        LinkedList<q04> mediaList2;
        LinkedList<q04> mediaList3;
        LinkedList<q04> mediaList4;
        this.f230251a = j16;
        this.f230253b = j17;
        this.f230255c = finderItem;
        this.f230257d = v0Var;
        this.f230259e = z16;
        this.f230261f = m0Var;
        this.f230263g = kc.c();
        int iMax = Math.max((finderItem == null || (mediaList4 = finderItem.getMediaList()) == null) ? 0 : mediaList4.size(), 9);
        long[] jArr = new long[iMax];
        for (int i16 = 0; i16 < iMax; i16++) {
            jArr[i16] = 0;
        }
        this.f230271k = jArr;
        FinderItem finderItem2 = this.f230255c;
        int iMax2 = Math.max((finderItem2 == null || (mediaList3 = finderItem2.getMediaList()) == null) ? 0 : mediaList3.size(), 9);
        long[] jArr2 = new long[iMax2];
        for (int i17 = 0; i17 < iMax2; i17++) {
            jArr2[i17] = 0;
        }
        this.f230273l = jArr2;
        FinderItem finderItem3 = this.f230255c;
        int iMax3 = Math.max((finderItem3 == null || (mediaList2 = finderItem3.getMediaList()) == null) ? 0 : mediaList2.size(), 9);
        int[] iArr = new int[iMax3];
        for (int i18 = 0; i18 < iMax3; i18++) {
            iArr[i18] = 0;
        }
        this.f230275m = iArr;
        FinderItem finderItem4 = this.f230255c;
        int iMax4 = Math.max((finderItem4 == null || (mediaList = finderItem4.getMediaList()) == null) ? 0 : mediaList.size(), 9);
        int[] iArr2 = new int[iMax4];
        for (int i19 = 0; i19 < iMax4; i19++) {
            iArr2[i19] = 0;
        }
        this.f230277n = iArr2;
        this.f230282q = 1;
        this.f230287v = new ArrayList();
        this.P = "";
        this.Q = new Vector();
        this.T = "";
        this.W = "";
        this.f230252a0 = new Vector();
        this.f230254b0 = new LinkedList();
        this.f230268i0 = "";
        this.f230280o0 = new LinkedList();
        this.f230271k[0] = this.f230253b;
        fn2.m0 m0Var2 = this.f230261f;
        if (m0Var2 == null || (concurrentHashMap = m0Var2.f232146d) == null || (d0Var = (fn2.d0) concurrentHashMap.get(Long.valueOf(this.f230251a))) == null) {
            return;
        }
        long j18 = this.f230253b;
        this.L = j18;
        if (d0Var.f232034w0) {
            this.f230250J = j18;
        }
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.R = ((AudioManager) systemService).getStreamVolume(3);
    }

    public static /* synthetic */ void K(d4 d4Var, fn2.m0 m0Var, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            m0Var = null;
        }
        d4Var.J(m0Var);
    }

    public final int A() {
        return this.D;
    }

    public final Vector B() {
        return this.Q;
    }

    public final long C() {
        return this.L;
    }

    public final long D() {
        return this.I;
    }

    public final long E() {
        return this.f230250J;
    }

    public final int F() {
        return this.f230285t;
    }

    public final long G() {
        return this.f230253b;
    }

    public final int H() {
        return this.f230274l0;
    }

    public final long[] I() {
        return this.f230273l;
    }

    public final void J(fn2.m0 m0Var) {
        ConcurrentHashMap concurrentHashMap;
        fn2.d0 d0Var;
        int i16;
        int i17;
        LinkedList<q04> mediaList;
        q04 q04Var;
        if (this.f230269j == 0) {
            this.f230269j = kc.c();
        }
        FinderItem finderItem = this.f230255c;
        int i18 = 0;
        this.V = (finderItem == null || (mediaList = finderItem.getMediaList()) == null || (q04Var = (q04) ph5.n0.X(mediaList)) == null) ? 0 : q04Var.getInteger(3);
        this.M = this.f230269j - this.f230253b;
        if (m0Var == null || (concurrentHashMap = m0Var.f232146d) == null || (d0Var = (fn2.d0) concurrentHashMap.get(Long.valueOf(this.f230251a))) == null) {
            return;
        }
        long j16 = this.L;
        if (j16 != 0) {
            this.K += this.f230269j - j16;
        }
        long j17 = this.f230250J;
        if (j17 != 0) {
            this.I += this.f230269j - j17;
        }
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        this.S = ((AudioManager) systemService).getStreamVolume(3);
        Object systemService2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("audio");
        kotlin.jvm.internal.o.e(systemService2, "null cannot be cast to non-null type android.media.AudioManager");
        int streamMaxVolume = ((AudioManager) systemService2).getStreamMaxVolume(3);
        int i19 = this.R != this.S ? 1 : 0;
        StringBuilder sb6 = new StringBuilder();
        sb6.append((this.R * 100) / streamMaxVolume);
        sb6.append('#');
        sb6.append((this.S * 100) / streamMaxVolume);
        sb6.append('#');
        sb6.append(i19);
        this.T = sb6.toString();
        this.U = ((f3) bv4.n0.c(f3.class)).Xd();
        Vector vector = this.Q;
        synchronized (vector) {
            Iterator it = vector.iterator();
            while (it.hasNext()) {
                this.P += ((Integer) it.next()) + '#';
            }
        }
        String str = dl2.w.c(dl2.w.f214876a, d0Var.f231995d, false, false, false, 14, null).field_fileFormat;
        if (str == null) {
            str = "";
        }
        com.tencent.mm.feature.sight.api.o oVar = (com.tencent.mm.feature.sight.api.o) bv4.n0.c(com.tencent.mm.feature.sight.api.o.class);
        String str2 = d0Var.f232001g;
        ((n90.e) oVar).getClass();
        com.tencent.mm.plugin.sight.base.b bVarC = com.tencent.mm.plugin.sight.base.e.c(str2, true);
        if (bVarC != null) {
            i18 = bVarC.f152631b;
            i17 = bVarC.f152636g;
            i16 = bVarC.f152634e;
        } else {
            i16 = 0;
            i17 = 0;
        }
        this.W = d0Var.f232030u0 + ';' + i18 + ';' + str + ';' + i17 + ';' + i16 + ';' + d0Var.f232038y0 + ';' + d0Var.f232040z0 + ';';
        this.f230256c0 = d0Var.f232037y;
        this.f230258d0 = d0Var.Y;
        this.f230260e0 = d0Var.I;
        this.f230262f0 = d0Var.H;
        this.f230264g0 = d0Var.f232021q;
        this.f230266h0 = d0Var.f232023r;
        this.f230268i0 = d0Var.f232024r0;
        this.f230270j0 = d0Var.C;
        this.f230272k0 = i18;
    }

    public final void L(e32.a aVar) {
        this.Z = aVar;
    }

    public final void M(int i16) {
        this.f230288w = i16;
    }

    public final void N(int i16) {
        this.f230286u = i16;
    }

    public final void O(int i16) {
        this.f230290y = i16;
    }

    public final void P(int i16) {
        this.f230289x = i16;
    }

    public final void Q(int i16) {
        this.F = i16;
    }

    public final void R(int i16) {
        this.A = i16;
    }

    public final void S(int i16) {
        this.f230291z = i16;
    }

    public final void T(int i16) {
        this.B = i16;
    }

    public final void U(int i16) {
        this.f230276m0 = i16;
    }

    public final void V(int i16) {
        this.C = i16;
    }

    public final void W(int i16) {
        this.G = i16;
    }

    public final void X(int i16) {
        this.f230265h = i16;
    }

    public final void Y(int i16) {
        this.f230279o = i16;
    }

    public final void Z(long j16) {
        this.E = j16;
    }

    public final d4 a() {
        d4 d4Var = new d4(this.f230251a, this.f230253b, this.f230255c, this.f230257d, this.f230259e, this.f230261f);
        d4Var.f230263g = this.f230263g;
        d4Var.f230265h = this.f230265h;
        d4Var.f230267i = this.f230267i;
        d4Var.f230269j = this.f230269j;
        d4Var.f230271k = this.f230271k;
        d4Var.f230273l = this.f230273l;
        d4Var.f230275m = this.f230275m;
        d4Var.f230277n = this.f230277n;
        d4Var.f230279o = this.f230279o;
        d4Var.f230281p = this.f230281p;
        d4Var.f230282q = this.f230282q;
        d4Var.f230283r = this.f230283r;
        d4Var.f230284s = this.f230284s;
        d4Var.f230285t = this.f230285t;
        d4Var.f230286u = this.f230286u;
        d4Var.f230288w = this.f230288w;
        d4Var.f230289x = this.f230289x;
        d4Var.f230290y = this.f230290y;
        d4Var.f230291z = this.f230291z;
        d4Var.A = this.A;
        d4Var.B = this.B;
        d4Var.C = this.C;
        d4Var.D = this.D;
        d4Var.F = this.F;
        d4Var.G = this.G;
        d4Var.H = this.H;
        d4Var.I = this.I;
        d4Var.f230250J = this.f230250J;
        d4Var.K = this.K;
        d4Var.L = this.L;
        d4Var.M = this.M;
        d4Var.N = this.N;
        d4Var.O = this.O;
        d4Var.P = this.P;
        d4Var.Q = this.Q;
        d4Var.R = this.R;
        d4Var.S = this.S;
        d4Var.T = this.T;
        d4Var.U = this.U;
        d4Var.V = this.V;
        d4Var.Y = this.Y;
        d4Var.f230252a0 = this.f230252a0;
        d4Var.f230274l0 = this.f230274l0;
        return d4Var;
    }

    public final void a0(int i16) {
        this.Y = i16;
    }

    public final e32.a b() {
        return this.Z;
    }

    public final void b0(int i16) {
        this.f230282q = i16;
    }

    public final long[] c() {
        return this.f230271k;
    }

    public final void c0(int i16) {
        this.f230283r = i16;
    }

    public final int d() {
        return this.f230288w;
    }

    public final void d0(int i16) {
        this.f230284s = i16;
    }

    public final int e() {
        return this.f230286u;
    }

    public final void e0(int i16) {
        this.f230281p = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d4)) {
            return false;
        }
        d4 d4Var = (d4) obj;
        return this.f230251a == d4Var.f230251a && this.f230253b == d4Var.f230253b && kotlin.jvm.internal.o.b(this.f230255c, d4Var.f230255c) && kotlin.jvm.internal.o.b(this.f230257d, d4Var.f230257d) && this.f230259e == d4Var.f230259e && kotlin.jvm.internal.o.b(this.f230261f, d4Var.f230261f);
    }

    public final int f() {
        return this.f230290y;
    }

    public final void f0(xo5 xo5Var) {
        this.f230278n0 = xo5Var;
    }

    public final int g() {
        return this.f230289x;
    }

    public final void g0(int i16) {
        this.H = i16;
    }

    public final int h() {
        return this.F;
    }

    public final void h0(int i16) {
        this.N = i16;
    }

    public int hashCode() {
        int iHashCode = ((Long.hashCode(this.f230251a) * 31) + Long.hashCode(this.f230253b)) * 31;
        FinderItem finderItem = this.f230255c;
        int iHashCode2 = (iHashCode + (finderItem == null ? 0 : finderItem.hashCode())) * 31;
        c75.v0 v0Var = this.f230257d;
        int iHashCode3 = (((iHashCode2 + (v0Var == null ? 0 : v0Var.hashCode())) * 31) + Boolean.hashCode(this.f230259e)) * 31;
        fn2.m0 m0Var = this.f230261f;
        return iHashCode3 + (m0Var != null ? m0Var.hashCode() : 0);
    }

    public final int i() {
        return this.A;
    }

    public final void i0(int i16) {
        this.D = i16;
    }

    public final int j() {
        return this.f230291z;
    }

    public final void j0(long j16) {
        this.K = j16;
    }

    public final int k() {
        return this.B;
    }

    public final void k0(long j16) {
        this.L = j16;
    }

    public final int l() {
        return this.f230276m0;
    }

    public final void l0(int i16) {
        this.f230267i = i16;
    }

    public final List m() {
        return this.f230287v;
    }

    public final void m0(long j16) {
        this.I = j16;
    }

    public final int n() {
        return this.C;
    }

    public final void n0(long j16) {
        this.f230250J = j16;
    }

    public final int o() {
        return this.G;
    }

    public final void o0(sf2.j5 j5Var) {
        this.X = j5Var;
    }

    public final FinderItem p() {
        return this.f230255c;
    }

    public final void p0(int i16) {
        this.O = i16;
    }

    public final long q() {
        return this.f230251a;
    }

    public final void q0(int i16) {
        this.f230285t = i16;
    }

    public final int r() {
        return this.f230279o;
    }

    public final void r0(int i16) {
        this.f230274l0 = i16;
    }

    public final long s() {
        return this.E;
    }

    public final void s0(LinkedList linkedList) {
        kotlin.jvm.internal.o.g(linkedList, "<set-?>");
        this.f230280o0 = linkedList;
    }

    public final int t() {
        return this.f230282q;
    }

    public String toString() {
        return "FinderSingleFeedRecord(feedId=" + this.f230251a + ", startTime=" + this.f230253b + ", feed=" + this.f230255c + ", showInfo=" + this.f230257d + ", isCenterFeed=" + this.f230259e + ", videoPlayReporter=" + this.f230261f + ')';
    }

    public final int u() {
        return this.f230283r;
    }

    public final int v() {
        return this.f230284s;
    }

    public final int w() {
        return this.f230281p;
    }

    public final int x() {
        return this.H;
    }

    public final int[] y() {
        return this.f230275m;
    }

    public final int[] z() {
        return this.f230277n;
    }

    public /* synthetic */ d4(long j16, long j17, FinderItem finderItem, c75.v0 v0Var, boolean z16, fn2.m0 m0Var, int i16, kotlin.jvm.internal.i iVar) {
        this(j16, j17, finderItem, (i16 & 8) != 0 ? null : v0Var, (i16 & 16) != 0 ? false : z16, (i16 & 32) != 0 ? null : m0Var);
    }
}
