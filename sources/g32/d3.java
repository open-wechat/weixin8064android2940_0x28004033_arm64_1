package g32;

import android.os.SystemClock;
import com.tencent.mm.plugin.finder.preload.tabPreload.FinderStreamTabPreloadCore;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.coroutines.Continuation;
import wq4.al2;
import wq4.bp2;
import wq4.gu0;
import wq4.hm2;
import wq4.lo2;
import wq4.ni2;
import wq4.o26;
import wq4.po2;
import wq4.qo2;
import wq4.tr0;
import wq4.vk2;
import wq4.wo2;
import wq4.wr2;

/* loaded from: classes2.dex */
public final class d3 implements iq1.m {
    public final r2 A;
    public final c3 B;

    /* renamed from: d */
    public final int f235402d;

    /* renamed from: e */
    public final int f235403e;

    /* renamed from: f */
    public final com.tencent.mm.protobuf.g f235404f;

    /* renamed from: g */
    public final al2 f235405g;

    /* renamed from: h */
    public final List f235406h;

    /* renamed from: i */
    public final boolean f235407i;

    /* renamed from: m */
    public final boolean f235408m;

    /* renamed from: n */
    public final boolean f235409n;

    /* renamed from: o */
    public final int f235410o;

    /* renamed from: p */
    public final boolean f235411p;

    /* renamed from: q */
    public final l75.a f235412q;

    /* renamed from: r */
    public final com.tencent.mm.protobuf.g f235413r;

    /* renamed from: s */
    public p2 f235414s;

    /* renamed from: t */
    public t2 f235415t;

    /* renamed from: u */
    public u2 f235416u;

    /* renamed from: v */
    public c65.c f235417v;

    /* renamed from: w */
    public final ConcurrentLinkedQueue f235418w;

    /* renamed from: x */
    public final AtomicBoolean f235419x;

    /* renamed from: y */
    public final oh5.g f235420y;

    /* renamed from: z */
    public final String f235421z;

    public d3(int i16, int i17, com.tencent.mm.protobuf.g gVar, al2 al2Var, List list, boolean z16, boolean z17, boolean z18, int i18, boolean z19, bp2 bp2Var, l75.a aVar, com.tencent.mm.protobuf.g gVar2) {
        String string;
        this.f235402d = i16;
        this.f235403e = i17;
        this.f235404f = gVar;
        this.f235405g = al2Var;
        this.f235406h = list;
        this.f235407i = z16;
        this.f235408m = z17;
        this.f235409n = z18;
        this.f235410o = i18;
        this.f235411p = z19;
        this.f235412q = aVar;
        this.f235413r = gVar2;
        this.f235417v = new c65.c();
        this.f235418w = new ConcurrentLinkedQueue();
        this.f235419x = new AtomicBoolean(false);
        this.f235420y = oh5.h.a(v2.f235755d);
        fk2.p1.t(fk2.p1.f230543a, i16, i17, al2Var, 0L, z19, 8, null);
        StringBuilder sb6 = new StringBuilder("FinderStream#");
        sb6.append(i16);
        sb6.append('#');
        sb6.append((bp2Var == null || (string = bp2Var.getString(1)) == null) ? "#" : string);
        sb6.append(i17);
        sb6.append('#');
        sb6.append(z16);
        sb6.append('@');
        sb6.append(hashCode());
        this.f235421z = sb6.toString();
        this.A = new r2();
        this.B = new c3(this, al2Var);
    }

    @Override // iq1.m
    public Object a(Continuation continuation) {
        th5.n nVar = new th5.n(uh5.f.b(continuation));
        p2 p2Var = this.f235414s;
        if (p2Var == null) {
            kotlin.jvm.internal.o.o("callback");
            throw null;
        }
        kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
        this.f235416u = new a3(c0Var, this, nVar);
        this.f235414s = new b3(p2Var, c0Var, nVar);
        i();
        Object objA = nVar.a();
        uh5.a aVar = uh5.a.f373049d;
        return objA;
    }

    @Override // iq1.m
    public void b() {
        this.f235419x.compareAndSet(false, true);
        com.tencent.mm.sdk.platformtools.m2.j(this.f235421z, "cancelTask: tabType = " + this.f235402d + ", pullType = " + this.f235403e, null);
    }

    @Override // iq1.m
    public void c(Object obj) {
        s2 value = (s2) obj;
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j(this.f235421z, "hitPreloadCache: tabType = " + this.f235402d + ", pullType = " + this.f235403e, null);
        g(value.f235704m, value.f235705n, value.f235706o, value);
    }

    public final d3 e(i32.k interceptor, int i16) {
        kotlin.jvm.internal.o.g(interceptor, "interceptor");
        this.f235418w.add(new i32.l(interceptor, i16));
        return this;
    }

    public final s2 f(wo2 wo2Var) {
        s2 s2Var = new s2();
        r2 r2Var = this.A;
        kotlin.jvm.internal.o.g(r2Var, "<set-?>");
        s2Var.f235703i = r2Var;
        s2Var.set(4, wo2Var.getString(4));
        s2Var.set(3, wo2Var.getString(3));
        s2Var.getList(1).addAll(wo2Var.getList(1));
        s2Var.getList(12).addAll(wo2Var.getList(12));
        s2Var.set(5, Integer.valueOf(wo2Var.getInteger(5)));
        s2Var.set(6, Integer.valueOf(wo2Var.getInteger(6)));
        s2Var.set(7, Integer.valueOf(wo2Var.getInteger(7)));
        s2Var.set(9, (ni2) wo2Var.getCustom(9));
        s2Var.set(11, Integer.valueOf(wo2Var.getInteger(11)));
        s2Var.set(8, Integer.valueOf(wo2Var.getInteger(8)));
        s2Var.set(25, Integer.valueOf(wo2Var.getInteger(25)));
        s2Var.set(14, (tr0) wo2Var.getCustom(14));
        s2Var.set(10, (gu0) wo2Var.getCustom(10));
        s2Var.set(13, (wr2) wo2Var.getCustom(13));
        s2Var.set(2, wo2Var.getByteString(2));
        s2Var.f235699e = wo2Var.getList(1).size();
        s2Var.set(15, wo2Var.getString(15));
        s2Var.set(16, (hm2) wo2Var.getCustom(16));
        s2Var.set(17, (po2) wo2Var.getCustom(17));
        s2Var.set(26, (qo2) wo2Var.getCustom(26));
        s2Var.set(18, (lo2) wo2Var.getCustom(18));
        s2Var.set(21, wo2Var.getByteString(21));
        s2Var.set(27, (vk2) wo2Var.getCustom(27));
        s2Var.set(29, (o26) wo2Var.getCustom(29));
        return s2Var;
    }

    public final void g(int i16, int i17, String str, s2 s2Var) {
        String strB;
        StringBuilder sb6 = new StringBuilder("onLoadFinish tabType=");
        int i18 = this.f235402d;
        sb6.append(i18);
        sb6.append(" pullType:");
        int i19 = this.f235403e;
        sb6.append(i19);
        sb6.append(" lastBuffer=");
        if (s2Var.getByteString(2) == null) {
            strB = "null";
        } else {
            com.tencent.mm.protobuf.g byteString = s2Var.getByteString(2);
            strB = com.tencent.mm.sdk.platformtools.z2.b(byteString != null ? byteString.f181696a : null);
        }
        sb6.append(strB);
        String string = sb6.toString();
        String str2 = this.f235421z;
        com.tencent.mm.sdk.platformtools.m2.j(str2, string, null);
        d05.u uVar = d05.u.f207372a;
        l75.a aVar = this.f235412q;
        if (aVar != null) {
            to2.l lVar = (to2.l) uVar.e(dz0.w6.class).a(to2.l.class);
            lVar.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("FinderCgiEndVM", "store ext info=" + aVar + '!', null);
            HashSet hashSet = lVar.f366272e;
            if (hashSet == null) {
                hashSet = new HashSet();
            }
            lVar.f366272e = hashSet;
            hashSet.add(aVar);
        }
        t2 t2Var = this.f235415t;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        t2Var.d();
        zi2.a aVar2 = zi2.a.f445003a;
        ni2 ni2Var = (ni2) s2Var.getCustom(9);
        LinkedList list = s2Var.getList(1);
        kotlin.jvm.internal.o.f(list, "getObject(...)");
        aVar2.b(ni2Var, list, 3901);
        ConcurrentLinkedQueue concurrentLinkedQueue = this.f235418w;
        List listD0 = ph5.n0.D0(concurrentLinkedQueue, new x2());
        ArrayList arrayList = new ArrayList(ph5.d0.q(listD0, 10));
        Iterator it = listD0.iterator();
        while (it.hasNext()) {
            arrayList.add((i32.k) ((i32.l) it.next()).f266598a);
        }
        Iterator it5 = arrayList.iterator();
        while (true) {
            if (!it5.hasNext()) {
                break;
            }
            i32.k kVar = (i32.k) it5.next();
            if (kVar.c(s2Var, i18, i19)) {
                com.tencent.mm.sdk.platformtools.m2.s(str2, "[onLoadFinish] Interceptor is interrupted by " + kVar, null);
                break;
            }
        }
        if (i16 != 0 || i17 != 0) {
            fk2.p1.f230543a.w(i18, this.f235405g);
        }
        s2Var.f235704m = i16;
        s2Var.f235706o = str;
        t2 t2Var2 = this.f235415t;
        if (t2Var2 == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        if (!t2Var2.a(i16, i17, s2Var)) {
            p2 p2Var = this.f235414s;
            if (p2Var == null) {
                kotlin.jvm.internal.o.o("callback");
                throw null;
            }
            List listD02 = ph5.n0.D0(concurrentLinkedQueue, new w2());
            ArrayList arrayList2 = new ArrayList(ph5.d0.q(listD02, 10));
            Iterator it6 = listD02.iterator();
            while (it6.hasNext()) {
                arrayList2.add((i32.k) ((i32.l) it6.next()).f266598a);
            }
            p2Var.a(i16, i17, str, s2Var, ph5.n0.Q0(arrayList2));
            return;
        }
        if (!this.f235411p && (i19 == 0 || i19 == 1 || i19 == 4)) {
            cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) uVar.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(i18);
            if (i16 == 0 && i17 == 0) {
                s2 s2VarF = f(s2Var);
                if (i1VarD3 != null) {
                    cj2.d0 d0Var = cj2.d0.f24053p;
                    int i26 = this.f235403e;
                    cj2.b0 b0Var = new cj2.b0();
                    b0Var.f24034a = s2VarF.d().getLong(12);
                    b0Var.f24035b = s2VarF.d().getInteger(3);
                    i1VarD3.t(s2VarF, d0Var, i26, b0Var, 0L);
                }
            } else if (i1VarD3 != null) {
                i1VarD3.x(false, cj2.d0.f24053p);
            }
        }
        u2 u2Var = this.f235416u;
        if (u2Var != null) {
            ((a3) u2Var).a(i16, i17, str, s2Var);
        }
    }

    @Override // iq1.m
    /* renamed from: getKey */
    public Object getF116354h() {
        int i16 = this.f235403e;
        if (i16 == 0 || i16 == 1 || i16 == 4) {
            i16 = 0;
        } else if (i16 == 3 || i16 == 5 || i16 == 6 || i16 == 7 || i16 == 8 || i16 == 17 || i16 == 9 || i16 == 20) {
            i16 = 3;
        }
        return "Finder.FinderStream.tabType" + this.f235402d + ",pullType" + i16;
    }

    public final void h() {
        t2 t2Var = this.f235415t;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        t2Var.b(this.A);
        fk2.p1 p1Var = fk2.p1.f230543a;
        int i16 = this.f235402d;
        p1Var.p(i16, true, null, null);
        fk2.t0.f230628a.d(i16, true, this.f235409n, 1);
        this.B.j();
    }

    public final void i() {
        s2 s2VarW;
        boolean z16;
        StringBuilder sb6 = new StringBuilder("run: tabType = ");
        int i16 = this.f235402d;
        sb6.append(i16);
        sb6.append(", pullType = ");
        int i17 = this.f235403e;
        sb6.append(i17);
        String string = sb6.toString();
        String str = this.f235421z;
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j(str, string, null);
        fk2.p1 p1Var = fk2.p1.f230543a;
        fk2.p1.o(p1Var, this.f235402d, true, null, false, 0L, false, 60, null);
        t2 t2Var = this.f235415t;
        if (t2Var == null) {
            kotlin.jvm.internal.o.o("config");
            throw null;
        }
        boolean zC = t2Var.c();
        r2 r2Var = this.A;
        r2Var.f235665d = zC;
        r2Var.f235667f = SystemClock.elapsedRealtime();
        if (r2Var.f235665d) {
            p1Var.n(i16, true);
            new q2(this, null, this.f235404f).j().m(this.f235417v);
            return;
        }
        cj2.i1 i1VarD3 = ((FinderStreamTabPreloadCore) d05.u.f207372a.e(dz0.w6.class).a(FinderStreamTabPreloadCore.class)).D3(i16);
        int i18 = this.f235403e;
        boolean z17 = (i18 == 1 || i18 == 0) ? false : true;
        if (this.f235407i || z17) {
            if (z17) {
                if (i1VarD3 != null ? i1VarD3.e(true, "CgiFinderStream") : false) {
                    cj2.g.a(cj2.g.f24080a, 0, 0, 3, 2, false, 0, false, 115, null);
                }
            }
            h();
            return;
        }
        if (this.f235410o == 1 && i16 == 4) {
            h();
            return;
        }
        if (i1VarD3 != null && (s2VarW = cj2.i1.w(i1VarD3, i18, false, new y2(this), 2, null)) != null) {
            a20 a20Var = a20.f118939a;
            if (((Boolean) ((q32.a) ((oh5.n) a20.f119015f0).getValue()).p()).booleanValue()) {
                ah0.v.V(new z2(this));
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "[run] use preload cache. tabType=" + i16 + " pullType=" + i17, null);
            LinkedList list = s2VarW.getList(1);
            kotlin.jvm.internal.o.f(list, "getObject(...)");
            FinderObject finderObject = (FinderObject) ph5.n0.X(list);
            if (finderObject != null) {
                z16 = j42.i0.i(finderObject) == 2;
            } else {
                z16 = false;
            }
            p1Var.r(this.f235402d, s2VarW.getByteString(21), s2VarW.f235707p, s2VarW.f235708q, z16, false);
            g(0, 0, null, s2VarW);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            h();
        }
    }

    public /* synthetic */ d3(int i16, int i17, com.tencent.mm.protobuf.g gVar, al2 al2Var, List list, boolean z16, boolean z17, boolean z18, int i18, boolean z19, bp2 bp2Var, l75.a aVar, com.tencent.mm.protobuf.g gVar2, int i19, kotlin.jvm.internal.i iVar) {
        this(i16, i17, gVar, al2Var, (i19 & 16) != 0 ? null : list, (i19 & 32) != 0 ? false : z16, (i19 & 64) != 0 ? false : z17, (i19 & 128) != 0 ? false : z18, (i19 & 256) != 0 ? 0 : i18, (i19 & 512) != 0 ? false : z19, (i19 & 1024) != 0 ? null : bp2Var, (i19 & 2048) != 0 ? null : aVar, (i19 & 4096) != 0 ? null : gVar2);
    }
}
