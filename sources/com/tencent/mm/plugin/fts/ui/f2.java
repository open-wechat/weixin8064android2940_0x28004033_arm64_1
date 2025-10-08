package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.view.View;
import android.widget.AbsListView;
import android.widget.ListView;
import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.appbrand.service.d4;
import com.tencent.mm.plugin.appbrand.service.l4;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.repairer.config.global.RepairerConfigQQAssistant;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import nt0.kc;
import org.json.JSONException;
import org.json.JSONObject;
import vj.q8;

/* loaded from: classes9.dex */
public class f2 extends c0 implements is2.j {
    public long A;
    public boolean B;
    public final q3 C;
    public final q3 D;
    public int E;
    public boolean F;
    public boolean G;

    /* renamed from: q */
    public final List f129743q;

    /* renamed from: r */
    public final ts2.k f129744r;

    /* renamed from: s */
    public boolean f129745s;

    /* renamed from: t */
    public boolean f129746t;

    /* renamed from: u */
    public boolean f129747u;

    /* renamed from: v */
    public int f129748v;

    /* renamed from: w */
    public int f129749w;

    /* renamed from: x */
    public long f129750x;

    /* renamed from: y */
    public long f129751y;

    /* renamed from: z */
    public long f129752z;

    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public f2(com.tencent.mm.plugin.fts.ui.t0 r4, int r5) {
        /*
            r3 = this;
            r3.<init>(r4)
            r4 = 1
            r3.f129747u = r4
            r0 = -1
            r3.f129748v = r0
            r3.f129749w = r4
            com.tencent.mm.plugin.fts.ui.g2 r1 = new com.tencent.mm.plugin.fts.ui.g2
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r3, r2)
            r3.C = r1
            com.tencent.mm.sdk.platformtools.q3 r1 = new com.tencent.mm.sdk.platformtools.q3
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r3.D = r1
            r3.E = r0
            ts2.k r0 = new ts2.k
            r0.<init>()
            r3.f129744r = r0
            java.util.HashSet r0 = new java.util.HashSet
            r0.<init>()
            r1 = 16
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 32
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            java.lang.Class<l44.a0> r1 = l44.a0.class
            bv4.m r1 = bv4.n0.c(r1)
            l44.a0 r1 = (l44.a0) r1
            boolean r1 = r1.isTeenMode()
            if (r1 != 0) goto L58
            r1 = 256(0x100, float:3.59E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
        L58:
            r1 = 48
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 51
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 64
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 128(0x80, float:1.8E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 96
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 97
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 112(0x70, float:1.57E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            r1 = 133(0x85, float:1.86E-43)
            java.lang.Integer r1 = java.lang.Integer.valueOf(r1)
            r0.add(r1)
            boolean r1 = rg0.j1.a()
            r2 = 0
            if (r1 != 0) goto La9
        La7:
            r4 = r2
            goto Lb7
        La9:
            com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent r1 = new com.tencent.mm.autogen.events.ShouldShowAppBrandEntranceInFindMoreEvent
            r1.<init>()
            r1.e()
            dl.ou r1 = r1.f52122h
            boolean r1 = r1.f213787a
            if (r1 == 0) goto La7
        Lb7:
            if (r4 == 0) goto Lc2
            r4 = 144(0x90, float:2.02E-43)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.add(r4)
        Lc2:
            java.lang.Class<s10.j> r4 = s10.j.class
            bv4.m r4 = bv4.n0.c(r4)
            s10.j r4 = (s10.j) r4
            r10.k r4 = (r10.k) r4
            boolean r4 = r4.f341375d
            if (r4 == 0) goto Ld9
            r4 = 272(0x110, float:3.81E-43)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r0.add(r4)
        Ld9:
            java.lang.Class<es2.z> r4 = es2.z.class
            bv4.m r4 = bv4.n0.c(r4)
            es2.z r4 = (es2.z) r4
            android.content.Context r1 = r3.h()
            com.tencent.mm.plugin.fts.d0 r4 = (com.tencent.mm.plugin.fts.d0) r4
            java.util.LinkedList r4 = r4.Ba(r0, r1, r3, r5)
            r3.f129743q = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.ui.f2.<init>(com.tencent.mm.plugin.fts.ui.t0, int):void");
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        boolean z17 = kVar instanceof a;
        ts2.k kVar2 = this.f129744r;
        if (z17) {
            a aVar = (a) kVar;
            if (str.equals(this.f129715h)) {
                s(aVar.f129691n);
            }
            try {
                if (aVar.r() > 0 && this.f129750x == 0) {
                    long jC = kc.c() - this.f129717m;
                    this.f129750x = jC;
                    m2.i(9, jC);
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "firstItemTime=%d", Long.valueOf(this.f129750x));
                }
            } catch (ConcurrentModificationException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTSMainAdapter", e16, "", new Object[0]);
            }
            int type = aVar.getType();
            if (type != 16) {
                if (type != 32) {
                    if (type == 48 && this.A == 0) {
                        long jC2 = kc.c() - this.f129717m;
                        this.A = jC2;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "firstGetChatroomTime=%d", Long.valueOf(jC2));
                        m2.i(6, this.A);
                    }
                } else if (this.f129752z == 0) {
                    long jC3 = kc.c() - this.f129717m;
                    this.f129752z = jC3;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "firstGetContactTime=%d", Long.valueOf(jC3));
                    m2.i(3, this.f129752z);
                }
            } else if (this.f129751y == 0) {
                long jC4 = kc.c() - this.f129717m;
                this.f129751y = jC4;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "firstGetTopHitsTime=%d", Long.valueOf(jC4));
                m2.i(0, this.f129751y);
            }
            kVar2.getClass();
            for (is2.i iVar : aVar.f129690m) {
                int size = iVar.f272334f.size() + (iVar.f272332d ? 1 : 0);
                int i16 = iVar.f272333e;
                if (i16 != -27) {
                    if (i16 == -13) {
                        kVar2.f366845r = size;
                        kVar2.f366846s = kVar2.d(iVar);
                    } else if (i16 == -11) {
                        kVar2.f366844q = size;
                    } else if (i16 == -24) {
                        kVar2.f366836i = size;
                    } else if (i16 == -23) {
                        kVar2.f366838k = size;
                        kVar2.f366839l = kVar2.d(iVar);
                    } else if (i16 == -8) {
                        kVar2.f366831d = size;
                    } else if (i16 != -7) {
                        if (i16 == -6) {
                            kVar2.f366842o = size;
                        } else if (i16 == -4) {
                            kVar2.f366832e = size;
                        } else if (i16 == -3) {
                            if (iVar.f272334f.size() > 0) {
                                List list = iVar.f272334f;
                                if (((fs2.w) list.get(list.size() - 1)).f233145e.equals("create_chatroom\u200b")) {
                                    kVar2.f366834g = 1;
                                    kVar2.f366833f = size - 1;
                                }
                            }
                            kVar2.f366833f = size;
                        } else if (i16 != -2) {
                            if (i16 == -1) {
                                kVar2.f366843p = size;
                            }
                        } else if (iVar.f272334f.size() <= 0 || !((fs2.w) iVar.f272334f.get(0)).f233145e.equals("create_talker_message\u200b")) {
                            kVar2.f366840m = size;
                        } else {
                            kVar2.f366841n = 1;
                            kVar2.f366840m = size - 1;
                        }
                    }
                }
                kVar2.f366835h = size;
                kVar2.f366837j = kVar2.d(iVar);
            }
        } else if (kVar instanceof ws2.x) {
            ws2.x xVar = (ws2.x) kVar;
            if (str.equals(this.f129715h)) {
                s(xVar.f416920g);
            }
            kVar2.f366849v = xVar.e();
        }
        kVar2.C = u();
        new h2(this, kVar, str).run();
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void c() {
        super.c();
        for (is2.k kVar : this.f129743q) {
            kVar.a();
            kVar.c();
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        ts2.k kVar;
        int i17;
        ws2.x xVar;
        int i18;
        List list = this.f129743q;
        Iterator it = list.iterator();
        js2.g gVar = null;
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            is2.k kVar2 = (is2.k) it.next();
            js2.g gVarB = kVar2.b(i16);
            kVar2.d();
            if (gVarB != null) {
                gVar = gVarB;
                break;
            }
            gVar = gVarB;
        }
        if (gVar != null) {
            gVar.f283913k = String.valueOf(es2.p.f223688d);
            LinkedList linkedList = new LinkedList();
            Iterator it5 = list.iterator();
            int i19 = 0;
            while (true) {
                boolean zHasNext = it5.hasNext();
                kVar = this.f129744r;
                if (!zHasNext) {
                    break;
                }
                is2.k kVar3 = (is2.k) it5.next();
                linkedList.addAll(kVar3.h());
                if ((kVar3 instanceof ws2.x) && i16 > (i18 = (xVar = (ws2.x) kVar3).f416930t)) {
                    i19 = (xVar.f416924n ? 0 : xVar.f416929s) - 1;
                    kVar.f366827J = i18;
                    kVar.I = i19;
                }
            }
            kVar.H = linkedList;
            int size = linkedList.size();
            while (true) {
                size--;
                if (size < 0) {
                    i17 = i16 + i19;
                    break;
                }
                if (i16 > ((Integer) linkedList.get(size)).intValue()) {
                    i17 = (i16 - size) + i19;
                    break;
                }
            }
            gVar.f283911i = i17;
            this.f129749w = i17 + 1;
            gVar.f283908f = 1;
            gVar.f283918p = this.f129716i;
        }
        if (gVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FTS.FTSMainAdapter", "Create Data Item Error: getCount-%d position-%d", Integer.valueOf(this.f129714g), Integer.valueOf(i16));
        }
        return gVar;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        if (!x8.K0(this.f129744r.f366828a) && !this.f129745s) {
            ts2.k kVar = this.f129744r;
            if (kVar.A != 0) {
                kVar.K = ns2.g.M3(h()).P3();
                m2.k(this.f129744r);
                m2.h(this.f129744r);
            }
        }
        this.f129745s = false;
        this.f129746t = false;
        this.G = false;
        this.E = -1;
        this.F = false;
        this.f129744r.e();
        long jG = es2.n.g(3);
        es2.p.f223688d = jG;
        ts2.k kVar2 = this.f129744r;
        kVar2.A = jG;
        kVar2.f366828a = this.f129715h;
        kVar2.f366829b = kc.c();
        this.f129750x = 0L;
        this.f129751y = 0L;
        this.f129752z = 0L;
        this.A = 0L;
        this.f129747u = true;
        this.f129748v = -1;
        this.f129749w = 1;
        if (this.f129718n) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            Runnable runnable = new Runnable() { // from class: com.tencent.mm.plugin.fts.ui.f2$$a
                @Override // java.lang.Runnable
                public final void run() {
                    f2 f2Var = this.f129753d;
                    f2Var.getClass();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "[fts][sug] onlyWebSearch notifyLocalSearchEnd directly", null);
                    f2Var.l(10, true);
                    f2Var.v(false, false);
                }
            };
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(runnable, 0L, false);
            return;
        }
        boolean zIsTeenMode = ((l44.a0) bv4.n0.c(l44.a0.class)).isTeenMode();
        HashSet hashSet = new HashSet();
        hashSet.add("filehelper");
        hashSet.add("gh_051d9102de63");
        boolean zT = nt0.w1.t();
        if (!zT) {
            zT = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("BindQQSwitch"), 1) == 1;
        }
        if (!zT) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "summerqq BindQQSwitch off", null);
            hashSet.add(String.valueOf(22));
            hashSet.add(String.valueOf(23));
        }
        hashSet.add("62");
        if (cv0.c.f((String) rg0.j1.u().d().l(274436, null))) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSMainAdapter", "checkLookVisibility EuropeanUnionCountry", null);
            hashSet.add("65");
        }
        ((sj1.u) rg0.j1.s(sj1.u.class)).getClass();
        hashSet.add("63");
        if (qy1.d.g().c(new RepairerConfigQQAssistant()) == 0 || nt0.b2.X()) {
            hashSet.add("96");
        }
        ((qw4.a) ((d4) bv4.n0.c(d4.class))).getClass();
        if (!(((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga().p("appbrandcustomerservicemsg") != null)) {
            hashSet.add(String.valueOf(69));
        }
        if (!((qw4.j) ((l4) bv4.n0.c(l4.class))).aa()) {
            hashSet.add(String.valueOf(71));
        }
        if (!((ox0.t1) ((mx0.y) bv4.n0.c(mx0.y.class))).aa()) {
            hashSet.add(String.valueOf(74));
        }
        if (!((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_b4af18eac3d5", true).u2()) {
            hashSet.add(String.valueOf(73));
        }
        if (!((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n("gh_e087bb5b95e6", true).u2()) {
            hashSet.add(String.valueOf(76));
        }
        if (zIsTeenMode || ((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ka()) {
            hashSet.add(String.valueOf(79));
            hashSet.add(String.valueOf(80));
            hashSet.add(String.valueOf(28));
        }
        if (((pa0.z2) ((q8) bv4.n0.c(q8.class))).Ca() || !((pa0.z2) ((q8) bv4.n0.c(q8.class))).fa()) {
            hashSet.add(String.valueOf(18));
        }
        if (nt0.w1.y()) {
            hashSet.add(String.valueOf(27));
        }
        if (((iu.j) bv4.n0.c(iu.j.class)) == null || !gu.r.f256012a.e()) {
            hashSet.add(String.valueOf(88));
        }
        if (zIsTeenMode) {
            hashSet.add(String.valueOf(78));
        }
        Iterator it = ((HashSet) ((bw.d0) ((bw.m1) bv4.n0.c(bw.m1.class))).sa()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            if (!((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(str, true).u2()) {
                hashSet.add(str);
            }
        }
        s(hashSet);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        boolean z16 = this.f129746t;
        ts2.k kVar = this.f129744r;
        if (!z16) {
            this.f129746t = true;
            if (!this.G) {
                m2.m(this.f129715h, false, u(), 0, kVar);
            }
        }
        if (!this.f129745s) {
            this.f129745s = true;
            kVar.K = ns2.g.M3(h()).P3();
            m2.k(kVar);
            m2.h(kVar);
        }
        kVar.e();
        super.g();
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        Iterator it = this.f129743q.iterator();
        while (it.hasNext() && !(z16 = ((is2.k) it.next()).f(view, gVar, z16))) {
        }
        boolean z17 = this.f129746t;
        ts2.k kVar = this.f129744r;
        if (!z17 && !(gVar instanceof rs2.s0)) {
            m2.m(this.f129715h, true, u(), 0, kVar);
            this.f129746t = true;
        }
        if (gVar.f283917o) {
            kVar.b(gVar);
            kVar.K = ns2.g.M3(h()).P3();
            m2.f(gVar, kVar);
            return true;
        }
        if (gVar instanceof rs2.x) {
            this.G = true;
            kVar.b(gVar);
            kVar.K = ns2.g.M3(h()).P3();
            m2.f(gVar, kVar);
        } else if (gVar instanceof rs2.a0) {
            kVar.K = ns2.g.M3(h()).P3();
            m2.f(gVar, kVar);
            kVar.b(gVar);
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void m() {
        String str = this.f129715h;
        ts2.k kVar = this.f129744r;
        kVar.f366828a = str;
        kVar.K = ns2.g.M3(h()).P3();
        m2.k(kVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void n(Context context, js2.g gVar) {
        super.n(context, gVar);
        ts2.k kVar = this.f129744r;
        kVar.getClass();
        int i16 = gVar.f283903a;
        if (i16 == -1 || i16 == 0 || i16 == 11) {
            return;
        }
        long jC = kc.c();
        Iterator it = ((ArrayList) kVar.M).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            fs2.e eVar = (fs2.e) it.next();
            if (eVar.f233047b == gVar.f283904b) {
                eVar.f233050e = jC - kVar.f366829b;
                eVar.f233056k = jC;
                break;
            }
        }
        String strAa = ((r10.k) ((s10.j) bv4.n0.c(s10.j.class))).aa(gVar);
        if (strAa != "") {
            ((ArrayList) kVar.L).add(strAa);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void o() throws JSONException, UnsupportedEncodingException {
        String strP3 = ns2.g.M3(h()).P3();
        ts2.k kVar = this.f129744r;
        kVar.K = strP3;
        m2.k(kVar);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0, android.widget.AbsListView.OnScrollListener
    public void onScroll(AbsListView absListView, int i16, int i17, int i18) {
        super.onScroll(absListView, i16, i17, i18);
        FTSMainUI fTSMainUI = (FTSMainUI) this.f129711d;
        fTSMainUI.getClass();
        int headerViewsCount = ((ListView) absListView).getHeaderViewsCount();
        if (fTSMainUI.H1 == 1) {
            int lastVisiblePosition = absListView.getLastVisiblePosition();
            f2 f2Var = fTSMainUI.f129587x1;
            if (lastVisiblePosition >= f2Var.f129714g + headerViewsCount && f2Var.F && fTSMainUI.f129589z1.getVisibility() == 0) {
                fTSMainUI.H1 = 2;
                ts2.k kVar = fTSMainUI.f129587x1.f129744r;
                kVar.getClass();
                long jC = kc.c();
                Iterator it = ((ArrayList) kVar.M).iterator();
                while (it.hasNext()) {
                    fs2.e eVar = (fs2.e) it.next();
                    if ("SearchContactBar".equals(eVar.f233052g)) {
                        eVar.f233050e = jC - kVar.f366829b;
                        eVar.f233056k = jC;
                    }
                }
            }
        }
        fTSMainUI.getStateCenter().v(new tc0.g(fTSMainUI.R6(), es2.p.f223688d, absListView));
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0, android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        super.onScrollStateChanged(absListView, i16);
        if (i16 == 2) {
            this.B = true;
            ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).g();
            ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).H();
        } else {
            this.B = false;
            if (((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c) {
                return;
            }
            q3 q3Var = this.C;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, 200L);
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void r() {
        this.C.removeMessages(1);
        super.r();
    }

    public final void s(HashSet hashSet) {
        int i16 = this.E + 1;
        this.E = i16;
        List list = this.f129743q;
        if (i16 < list.size()) {
            ((is2.k) list.get(this.E)).g(this.f129715h, this.D, hashSet, es2.p.f223688d);
        }
    }

    public String t(int i16) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            ns2.g.M3(h()).J3(jSONObject2);
            jSONObject.put("intention", this.f129744r.G ? 1 : 2);
            jSONObject.put("sectionpos", i16);
            jSONObject.put("uistyle", jSONObject2.optInt("uiStyle", 0));
            jSONObject.put("isfromvoice", jSONObject2.optInt("isFromVoice", 0));
            jSONObject.put("changeReason", jSONObject2.optInt("changeReason", 0));
            jSONObject.put("isaskrealpeople", jSONObject2.optInt("isAskRealPeople", 0));
            jSONObject.put("isdeepthink", jSONObject2.optInt("isDeepThink", 0));
            jSONObject.put("actiontype", jSONObject2.optInt("actionType", 0));
            return eo.r0.b(jSONObject.toString(), rv.f32703b);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTSMainAdapter", e16, "", new Object[0]);
            return "";
        }
    }

    public int u() {
        Iterator it = this.f129743q.iterator();
        int iE = 0;
        while (it.hasNext()) {
            iE += ((is2.k) it.next()).e();
        }
        return iE;
    }

    public void v(boolean z16, boolean z17) {
        if (h() instanceof BaseMvvmActivity) {
            ft4.f stateCenter = ((BaseMvvmActivity) h()).getStateCenter();
            String str = this.f129715h;
            ts2.k kVar = this.f129744r;
            stateCenter.v(new tc0.a(str, kVar.A, kVar.G, z16, z17, this.f129716i));
        }
    }
}
