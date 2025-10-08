package com.tencent.mm.plugin.fts.ui;

import android.content.Context;
import android.os.Looper;
import android.view.View;
import android.widget.AbsListView;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import nt0.kc;

/* loaded from: classes9.dex */
public class a2 extends c0 implements is2.j {

    /* renamed from: q, reason: collision with root package name */
    public final int f129693q;

    /* renamed from: r, reason: collision with root package name */
    public final int f129694r;

    /* renamed from: s, reason: collision with root package name */
    public final is2.k f129695s;

    /* renamed from: t, reason: collision with root package name */
    public final ts2.e f129696t;

    /* renamed from: u, reason: collision with root package name */
    public Boolean f129697u;

    /* renamed from: v, reason: collision with root package name */
    public final q3 f129698v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f129699w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f129700x;

    /* renamed from: y, reason: collision with root package name */
    public final q3 f129701y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f129702z;

    public a2(t0 t0Var, int i16, int i17) {
        int i18;
        super(t0Var);
        this.f129697u = Boolean.FALSE;
        this.f129698v = new q3(Looper.getMainLooper());
        this.f129701y = new z1(this, Looper.getMainLooper());
        this.f129694r = i16;
        Context contextH = h();
        if (i16 == -15) {
            i18 = 4240;
        } else if (i16 != -13) {
            switch (i16) {
                case -28:
                    i18 = 4368;
                    break;
                case -27:
                    i18 = 4209;
                    break;
                case -26:
                    i18 = 12294;
                    break;
                case -25:
                    i18 = 12293;
                    break;
                case -24:
                    i18 = 4352;
                    break;
                case -23:
                    i18 = 8224;
                    break;
                default:
                    switch (i16) {
                        case -7:
                            i18 = 4208;
                            break;
                        case -6:
                            i18 = 4160;
                            break;
                        case -5:
                            i18 = 4144;
                            break;
                        case -4:
                            i18 = 4112;
                            break;
                        case -3:
                            i18 = 4128;
                            break;
                        case -2:
                            i18 = 4176;
                            break;
                        case -1:
                            i18 = 4192;
                            break;
                        default:
                            i18 = -1;
                            break;
                    }
            }
        } else {
            i18 = 4224;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTSDetailAdapter", "searchType=%d | uiLogicType=%d", Integer.valueOf(i18), Integer.valueOf(i18));
        HashSet hashSet = new HashSet();
        hashSet.add(Integer.valueOf(i18));
        this.f129695s = (is2.k) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ba(hashSet, contextH, this, i17).get(0);
        this.f129696t = new ts2.e();
        this.f129693q = i17;
    }

    @Override // is2.j
    public void a(is2.k kVar, String str, boolean z16) {
        str.equals(this.f129715h);
        p(kVar.j(0));
        notifyDataSetChanged();
        l(this.f129714g, true);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ts2.e eVar = this.f129696t;
        eVar.f366792a = jCurrentTimeMillis;
        eVar.getClass();
        Iterator it = ((a) kVar).f129690m.iterator();
        while (it.hasNext()) {
            eVar.f366794c += ((is2.i) it.next()).f272334f.size();
        }
        ((ArrayList) eVar.f366799h).addAll(kVar.i(eVar.f366793b));
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void c() {
        super.c();
        ts2.e eVar = this.f129696t;
        eVar.f366792a = 0L;
        eVar.f366794c = 0;
        eVar.f366795d = 0L;
        ((ArrayList) eVar.f366798g).clear();
        ((ArrayList) eVar.f366799h).clear();
        is2.k kVar = this.f129695s;
        kVar.c();
        kVar.a();
        this.f129701y.removeMessages(1);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public js2.g d(int i16) {
        js2.g gVarB = this.f129695s.b(i16);
        if (gVarB != null) {
            gVarB.f283911i = i16;
            gVarB.f283908f = 2;
        }
        return gVarB;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void f() {
        ts2.e eVar = this.f129696t;
        if (!x8.K0(eVar.f366796e) && !this.f129697u.booleanValue() && eVar.f366795d != 0) {
            eVar.f366797f = ns2.g.M3(h()).P3();
            m2.j(eVar);
        }
        this.f129697u = Boolean.FALSE;
        this.f129699w = false;
        eVar.f366795d = es2.n.g(this.f129693q);
        eVar.f366796e = this.f129715h;
        eVar.f366793b = kc.c();
        this.f129695s.g(this.f129715h, this.f129698v, new HashSet(), 0L);
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void g() {
        if (!this.f129699w) {
            this.f129699w = true;
            if (!this.f129702z) {
                m2.l(this.f129715h, false, this.f129695s.e(), this.f129694r);
            }
        }
        boolean zBooleanValue = this.f129697u.booleanValue();
        ts2.e eVar = this.f129696t;
        if (!zBooleanValue) {
            this.f129697u = Boolean.TRUE;
            eVar.f366797f = ns2.g.M3(h()).P3();
            m2.j(eVar);
        }
        eVar.f366792a = 0L;
        eVar.f366794c = 0;
        eVar.f366795d = 0L;
        ((ArrayList) eVar.f366798g).clear();
        ((ArrayList) eVar.f366799h).clear();
        super.g();
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public boolean k(View view, js2.g gVar, boolean z16) {
        is2.k kVar = this.f129695s;
        kVar.f(view, gVar, z16);
        boolean z17 = gVar.f283917o;
        ts2.e eVar = this.f129696t;
        if (z17) {
            if (!this.f129699w) {
                m2.l(this.f129715h, true, kVar.e(), gVar.f283909g);
                this.f129699w = true;
            }
            eVar.f366797f = ns2.g.M3(h()).P3();
            m2.e(gVar, eVar);
            return false;
        }
        if (!(gVar instanceof rs2.x)) {
            return false;
        }
        this.f129702z = true;
        eVar.f366797f = ns2.g.M3(h()).P3();
        m2.e(gVar, eVar);
        return false;
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0
    public void n(Context context, js2.g gVar) {
        ((r10.k) ((s10.j) bv4.n0.c(s10.j.class))).getClass();
        if (gVar == null ? false : gVar instanceof im4.f) {
            super.n(context, gVar);
            ts2.e eVar = this.f129696t;
            eVar.getClass();
            int i16 = gVar.f283903a;
            if (i16 == -1 || i16 == 0 || i16 == 11) {
                return;
            }
            long jC = kc.c();
            Iterator it = ((ArrayList) eVar.f366799h).iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                fs2.e eVar2 = (fs2.e) it.next();
                if (eVar2.f233047b == gVar.f283904b) {
                    eVar2.f233050e = jC - eVar.f366793b;
                    eVar2.f233056k = jC;
                    break;
                }
            }
            String strAa = ((r10.k) ((s10.j) bv4.n0.c(s10.j.class))).aa(gVar);
            if (strAa != "") {
                ((ArrayList) eVar.f366798g).add(strAa);
            }
        }
    }

    @Override // com.tencent.mm.plugin.fts.ui.c0, android.widget.AbsListView.OnScrollListener
    public void onScrollStateChanged(AbsListView absListView, int i16) {
        super.onScrollStateChanged(absListView, i16);
        if (i16 == 2) {
            this.f129700x = true;
            ((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).g();
            ((com.tencent.mm.plugin.sns.model.i1) cw3.q0.d()).H();
        } else {
            this.f129700x = false;
            if (((com.tencent.mm.plugin.fts.n) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ia()).f129535c) {
                return;
            }
            q3 q3Var = this.f129701y;
            q3Var.removeMessages(1);
            q3Var.sendEmptyMessageDelayed(1, 200L);
        }
    }
}
