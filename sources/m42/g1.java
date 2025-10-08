package m42;

import com.tencent.mm.autogen.mmdata.rpt.RedDotFeatureLogStruct;
import com.tencent.mm.plugin.finder.extension.reddot.f2;
import com.tencent.mm.plugin.finder.extension.reddot.f8;
import com.tencent.mm.plugin.finder.extension.reddot.i2;
import com.tencent.mm.plugin.finder.extension.reddot.r4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.b2;
import nt0.kc;
import pp2.w6;
import pp2.x6;
import pp2.z8;
import r53.i3;

/* loaded from: classes9.dex */
public final class g1 implements x6 {
    public e0 A;
    public boolean B;
    public int C;

    /* renamed from: a */
    public final z8 f302280a;

    /* renamed from: b */
    public final oh5.g f302281b;

    /* renamed from: c */
    public final oh5.g f302282c;

    /* renamed from: d */
    public final oh5.g f302283d;

    /* renamed from: e */
    public final oh5.g f302284e;

    /* renamed from: f */
    public final oh5.g f302285f;

    /* renamed from: g */
    public final oh5.g f302286g;

    /* renamed from: h */
    public final oh5.g f302287h;

    /* renamed from: i */
    public final oh5.g f302288i;

    /* renamed from: j */
    public final oh5.g f302289j;

    /* renamed from: k */
    public final oh5.g f302290k;

    /* renamed from: l */
    public final oh5.g f302291l;

    /* renamed from: m */
    public final oh5.g f302292m;

    /* renamed from: n */
    public final oh5.g f302293n;

    /* renamed from: o */
    public final oh5.g f302294o;

    /* renamed from: p */
    public final oh5.g f302295p;

    /* renamed from: q */
    public final oh5.g f302296q;

    /* renamed from: r */
    public final oh5.g f302297r;

    /* renamed from: s */
    public final oh5.g f302298s;

    /* renamed from: t */
    public String f302299t;

    /* renamed from: u */
    public int f302300u;

    /* renamed from: v */
    public String f302301v;

    /* renamed from: w */
    public int f302302w;

    /* renamed from: x */
    public RedDotFeatureLogStruct f302303x;

    /* renamed from: y */
    public boolean f302304y;

    /* renamed from: z */
    public volatile boolean f302305z;

    public g1(z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f302280a = redDotManager;
        this.f302281b = oh5.h.a(i0.f302318d);
        this.f302282c = oh5.h.a(r0.f302385d);
        oh5.g gVarA = oh5.h.a(new p0(this));
        this.f302283d = gVarA;
        this.f302284e = oh5.h.a(y0.f302446d);
        this.f302285f = oh5.h.a(f1.f302265d);
        this.f302286g = oh5.h.a(d1.f302259d);
        this.f302287h = oh5.h.a(k0.f302349d);
        this.f302288i = oh5.h.a(m0.f302358d);
        this.f302289j = oh5.h.a(f0.f302264d);
        this.f302290k = oh5.h.a(new b1(this));
        this.f302291l = oh5.h.a(new o0(this));
        this.f302292m = oh5.h.a(new n0(this));
        this.f302293n = oh5.h.a(new t0(this));
        this.f302294o = oh5.h.a(new u0(this));
        this.f302295p = oh5.h.a(new a1(this));
        this.f302296q = oh5.h.a(new q0(this));
        this.f302297r = oh5.h.a(new j0(this));
        this.f302298s = oh5.h.a(new g0(this));
        this.f302299t = "";
        this.f302301v = "";
        com.tencent.mm.app.x.INSTANCE.a((r) ((oh5.n) gVarA).getValue());
        k().post(new s0(this));
    }

    public int a() {
        q qVarF = f();
        g gVar = g.f302270i;
        qVarF.getClass();
        List list = qVarF.f302380h;
        int i16 = 0;
        if (!list.isEmpty() && !list.isEmpty()) {
            Iterator it = list.iterator();
            int i17 = 0;
            while (it.hasNext()) {
                if ((((g) it.next()) != gVar) && (i17 = i17 + 1) < 0) {
                    ph5.c0.o();
                    throw null;
                }
            }
            i16 = i17;
        }
        if (i16 > 0) {
            return i16;
        }
        List listE = r4.H.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listE) {
            if (f8.f99726a.a("FinderKaraInfoManager", (String) obj)) {
                arrayList.add(obj);
            }
        }
        return arrayList.size();
    }

    public void b(boolean z16, i2 actionType, com.tencent.mm.ui.base.preference.h0 h0Var) {
        kotlin.jvm.internal.o.g(actionType, "actionType");
        if (z16) {
            e0 e0Var = this.A;
            if (e0Var != null) {
                k().removeCallbacks(e0Var);
                String str = e0Var.f302262e;
                this.A = null;
                m2.j("FinderKaraInfoManager", "immediate run watch task,key=" + str, null);
                q(w1.f302418f, str);
            }
            q qVarF = f();
            if (qVarF.f302381i.compareAndSet(true, false)) {
                qVarF.f302374b.post(new p(qVarF));
            }
        }
        boolean z17 = z16 && actionType == i2.f99788d;
        if (z17) {
            String strValueOf = String.valueOf(kc.c());
            m2.j("FinderKaraInfoManager", "findPageSessionId from " + this.f302301v + " to " + strValueOf, null);
            this.f302301v = strValueOf;
            r(0);
        }
        if (this.f302305z != z16) {
            if (z16) {
                r(this.f302302w + 1);
                k().post(new l0(this));
            } else {
                int integer = ((r4) ((f2) this.f302280a).f99697d).v().getInteger(1);
                m2.j("FinderKaraInfoManager", "exitFindTab lastClickPreferenceKey=" + this.f302299t + ",stayMinSec=" + integer, null);
                if (g.f302266e.a(this.f302299t) != g.f302269h) {
                    c(false, this.f302299t);
                    if (this.A != null) {
                        k().removeCallbacks(this.A);
                    }
                    this.A = new e0(new WeakReference(this), this.f302299t);
                    k().postDelayed(this.A, integer * 1000);
                } else {
                    q(w1.f302418f, this.f302299t);
                }
            }
        }
        this.f302305z = z16;
        if (z17) {
            k().post(new h0(this));
        }
    }

    public final void c(boolean z16, String str) {
        Object next;
        oh5.f0 f0Var;
        m2.j("FinderKaraInfoManager", "findTabExposeAction expose=" + z16 + " clickPreferenceKey=" + str, null);
        if (str.length() == 0) {
            return;
        }
        if (z16) {
            int iE = kc.e();
            d().a(new a(k.f302332g, iE));
            m2.j("FinderKaraInfoManager", "onFindTabBack(" + Thread.currentThread().getName() + ") selectTime=" + iE, null);
        }
        boolean z17 = !z16;
        Iterator it = ((LinkedList) ((oh5.n) this.f302297r).getValue()).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((c0) ((w6) next)).f302239f.contains(str)) {
                    break;
                }
            }
        }
        w6 w6Var = (w6) next;
        if (w6Var != null) {
            if (!z17) {
                c0 c0Var = (c0) w6Var;
                c0Var.f302235b.post(new z(c0Var));
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var != null || kotlin.jvm.internal.o.b(str, "album_dyna_photo_ui_title")) {
            return;
        }
        m2.e("FinderKaraInfoManager", "findTabExposeAction businessManager is null!", null);
    }

    public final c d() {
        return (c) ((oh5.n) this.f302289j).getValue();
    }

    public final int e() {
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        return tVar.c().b();
    }

    public final q f() {
        return (q) ((oh5.n) this.f302298s).getValue();
    }

    public final boolean g() {
        return ((Boolean) ((oh5.n) this.f302281b).getValue()).booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:418:0x03c9  */
    /* JADX WARN: Removed duplicated region for block: B:431:0x03e9  */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v3 */
    /* JADX WARN: Type inference failed for: r3v18, types: [java.lang.Object, m42.c0] */
    /* JADX WARN: Type inference failed for: r5v18, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v46, types: [java.util.List] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.feature.api.discover.DiscoveryReddotFeatures h() {
        /*
            Method dump skipped, instructions count: 1126
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: m42.g1.h():com.tencent.mm.feature.api.discover.DiscoveryReddotFeatures");
    }

    public final a2 i() {
        return (a2) ((oh5.n) this.f302287h).getValue();
    }

    public final a2 j() {
        return (a2) ((oh5.n) this.f302288i).getValue();
    }

    public final q3 k() {
        return (q3) this.f302282c.getValue();
    }

    public final boolean l() {
        if (wg.t.f391875k == null) {
            synchronized ("Matrix.battery.LifeCycle") {
                if (wg.t.f391875k == null) {
                    throw new IllegalStateException("Call #init() first!".toString());
                }
            }
        }
        wg.t tVar = wg.t.f391875k;
        kotlin.jvm.internal.o.d(tVar);
        tVar.c().f();
        return false;
    }

    public final a2 m() {
        return (a2) ((oh5.n) this.f302284e).getValue();
    }

    public final v1 n() {
        return (v1) ((oh5.n) this.f302290k).getValue();
    }

    public final a2 o() {
        return (a2) ((oh5.n) this.f302286g).getValue();
    }

    public final a2 p() {
        return (a2) ((oh5.n) this.f302285f).getValue();
    }

    public void q(w1 source, String clickPreferenceKey) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(clickPreferenceKey, "clickPreferenceKey");
        if (!rg0.j1.a() || this.f302303x == null) {
            return;
        }
        k().post(new z0(this, clickPreferenceKey, source));
    }

    public final void r(int i16) {
        m2.j("FinderKaraInfoManager", "findPageClickCnt from " + this.f302302w + " to " + i16, null);
        this.f302302w = i16;
    }

    public int s() {
        return ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().O(b2.f314110p, nt0.w1.s(), "weixin", "helper_entry", "filehelper");
    }
}
