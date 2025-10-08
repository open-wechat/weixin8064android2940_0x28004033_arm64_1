package com.tencent.mm.plugin.profile.ui.tab;

import android.graphics.Paint;
import android.text.TextPaint;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.profile.ui.tab.view.BizProfileFollowMoreView;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.FlowTextMixView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import wq4.fc3;
import wq4.gc3;
import wq4.hk;
import wq4.yk;

/* loaded from: classes13.dex */
public final class v2 {
    public final oh5.g A;
    public final oh5.g B;
    public final oh5.g C;
    public final oh5.g D;
    public final oh5.g E;
    public final oh5.g F;
    public final oh5.g G;
    public final oh5.g H;
    public final oh5.g I;

    /* renamed from: J, reason: collision with root package name */
    public final oh5.g f145392J;
    public final oh5.g K;
    public final oh5.g L;
    public final oh5.g M;
    public final oh5.g N;
    public final oh5.g O;
    public final oh5.g P;
    public u Q;
    public final oh5.g R;
    public final oh5.g S;
    public final oh5.g T;
    public final oh5.g U;
    public final oh5.g V;
    public final oh5.g W;

    /* renamed from: a, reason: collision with root package name */
    public final View f145393a;

    /* renamed from: b, reason: collision with root package name */
    public final MMActivity f145394b;

    /* renamed from: c, reason: collision with root package name */
    public final j4 f145395c;

    /* renamed from: d, reason: collision with root package name */
    public final v f145396d;

    /* renamed from: e, reason: collision with root package name */
    public final AppCompatActivity f145397e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f145398f;

    /* renamed from: g, reason: collision with root package name */
    public vj.o f145399g;

    /* renamed from: h, reason: collision with root package name */
    public hk f145400h;

    /* renamed from: i, reason: collision with root package name */
    public String f145401i;

    /* renamed from: j, reason: collision with root package name */
    public com.tencent.mm.storage.d3 f145402j;

    /* renamed from: k, reason: collision with root package name */
    public boolean f145403k;

    /* renamed from: l, reason: collision with root package name */
    public boolean f145404l;

    /* renamed from: m, reason: collision with root package name */
    public final oh5.g f145405m;

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f145406n;

    /* renamed from: o, reason: collision with root package name */
    public final oh5.g f145407o;

    /* renamed from: p, reason: collision with root package name */
    public final oh5.g f145408p;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f145409q;

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f145410r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f145411s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f145412t;

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f145413u;

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f145414v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f145415w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f145416x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f145417y;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f145418z;

    public v2(View rootView, MMActivity contactUI, j4 clickCallbacker, v controller) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        kotlin.jvm.internal.o.g(contactUI, "contactUI");
        kotlin.jvm.internal.o.g(clickCallbacker, "clickCallbacker");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f145393a = rootView;
        this.f145394b = contactUI;
        this.f145395c = clickCallbacker;
        this.f145396d = controller;
        this.f145397e = contactUI.getContext();
        oh5.h.a(new x1(this));
        this.f145405m = oh5.h.a(new t0(this));
        this.f145406n = oh5.h.a(new l1(this));
        this.f145407o = oh5.h.a(new u0(this));
        this.f145408p = oh5.h.a(new w0(this));
        this.f145409q = oh5.h.a(new v0(this));
        this.f145410r = oh5.h.a(new y0(this));
        this.f145411s = oh5.h.a(new a1(this));
        this.f145412t = oh5.h.a(new z0(this));
        this.f145413u = oh5.h.a(new m1(this));
        this.f145414v = oh5.h.a(new b1(this));
        this.f145415w = oh5.h.a(new e1(this));
        this.f145416x = oh5.h.a(new n1(this));
        this.f145417y = oh5.h.a(new k1(this));
        this.f145418z = oh5.h.a(new j1(this));
        oh5.h.a(new l0(this));
        this.A = oh5.h.a(new h1(this));
        this.B = oh5.h.a(new a2(this));
        this.C = oh5.h.a(new m0(this));
        this.D = oh5.h.a(new f1(this));
        this.E = oh5.h.a(new g1(this));
        this.F = oh5.h.a(new y1(this));
        this.G = oh5.h.a(new z1(this));
        this.H = oh5.h.a(new c1(this));
        this.I = oh5.h.a(new d1(this));
        this.f145392J = oh5.h.a(new n0(this));
        this.K = oh5.h.a(new o0(this));
        this.L = oh5.h.a(new p0(this));
        this.M = oh5.h.a(new q0(this));
        this.N = oh5.h.a(new r0(this));
        this.O = oh5.h.a(new s0(this));
        this.P = oh5.h.a(new u2(this));
        this.R = oh5.h.a(new q1(this));
        this.S = oh5.h.a(new s1(this));
        this.T = oh5.h.a(new p1(this));
        this.U = oh5.h.a(new r1(this));
        this.V = oh5.h.a(new i1(this));
        this.W = oh5.h.a(new o1(this));
    }

    public final void a() {
        if (this.f145404l) {
            return;
        }
        final x0 x0Var = new x0(this);
        v vVar = this.f145396d;
        if (!(vVar.f145377p.B == 1)) {
            x0Var.a(j0.MISS_EXPT);
            return;
        }
        fc3 fc3Var = new fc3();
        fc3Var.f398965d = vVar.f145378q;
        fc3Var.f398966e = vVar.f145383v;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 5155;
        lVar.f66576c = "/cgi-bin/mmbiz-bin/bizattr/getprofilesubbizrecommend";
        lVar.f66574a = fc3Var;
        lVar.f66575b = new gc3();
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(lVar.a(), new com.tencent.mm.ipcinvoker.wx_extension.v() { // from class: com.tencent.mm.plugin.profile.ui.tab.v$$a
            @Override // com.tencent.mm.ipcinvoker.wx_extension.v
            public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
                com.tencent.mm.protobuf.f fVar;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ContactWidgetTabBizHeaderController", "GetProfileSubBizRecommendReq errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
                i4 i4Var = x0Var;
                if (i16 != 0 || i17 != 0 || oVar == null || (fVar = oVar.f66621b.f66604a) == null || !(fVar instanceof gc3)) {
                    ((x0) i4Var).a(j0.CGI_FAILED);
                    return;
                }
                gc3 gc3Var = (gc3) fVar;
                LinkedList linkedList = gc3Var.f399788d;
                if (linkedList == null || linkedList.size() <= 0) {
                    ((x0) i4Var).a(j0.DATA_ILLEGAL);
                    return;
                }
                x0 x0Var2 = (x0) i4Var;
                x0Var2.getClass();
                v2 v2Var = x0Var2.f145470a;
                v2Var.getClass();
                zs4.b.g(new v1(v2Var, gc3Var));
                com.tencent.mm.storage.d3 d3Var = v2Var.f145398f;
                String strH1 = d3Var != null ? d3Var.h1() : null;
                v vVar2 = v2Var.f145396d;
                fg3.g.c(strH1, 2301, vVar2.f145383v, vVar2.D, v2Var.f145397e.getIntent(), vVar2.g() ? 1 : 0, gc3Var.f399790f, null);
                v2Var.g().setClickReporter(new w1(v2Var, gc3Var));
                com.tencent.mm.storage.d3 d3Var2 = v2Var.f145398f;
                String strH12 = d3Var2 != null ? d3Var2.h1() : null;
                if (strH12 == null) {
                    Set set = xt.h.f427540a;
                    return;
                }
                Set set2 = xt.h.f427540a;
                if (set2 != null) {
                    ((HashSet) set2).remove(strH12);
                }
            }
        });
    }

    public final View b() {
        Object value = ((oh5.n) this.C).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final View c() {
        Object value = ((oh5.n) this.f145414v).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final TextView d() {
        Object value = ((oh5.n) this.f145415w).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView e() {
        Object value = ((oh5.n) this.E).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final View f() {
        Object value = ((oh5.n) this.A).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final BizProfileFollowMoreView g() {
        Object value = ((oh5.n) this.V).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (BizProfileFollowMoreView) value;
    }

    public final TextView h() {
        Object value = ((oh5.n) this.f145418z).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final TextView i() {
        Object value = ((oh5.n) this.f145417y).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final MMNeat7extView j() {
        Object value = ((oh5.n) this.f145406n).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (MMNeat7extView) value;
    }

    public final FlowTextMixView k() {
        Object value = ((oh5.n) this.f145413u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FlowTextMixView) value;
    }

    public final TextView l() {
        Object value = ((oh5.n) this.f145416x).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (TextView) value;
    }

    public final WxRecyclerView m() {
        Object value = ((oh5.n) this.W).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (WxRecyclerView) value;
    }

    public final View n() {
        Object value = ((oh5.n) this.B).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (View) value;
    }

    public final void o(yk ykVar, int i16, int i17) {
        Integer numValueOf = ykVar != null ? Integer.valueOf(ykVar.f415285e) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            ((d0) this.f145395c).f145184a.d(new oh5.l(Integer.valueOf(i16), Integer.valueOf(i17)));
            com.tencent.mm.storage.d3 d3Var = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var);
            fg3.d.b(d3Var.h1(), String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i16, i17), "");
            return;
        }
        AppCompatActivity appCompatActivity = this.f145397e;
        if (numValueOf != null && numValueOf.intValue() == 2) {
            com.tencent.mm.storage.d3 d3Var2 = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var2);
            eg3.a.b(ykVar, appCompatActivity, d3Var2.h1(), 59);
            com.tencent.mm.storage.d3 d3Var3 = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var3);
            fg3.d.b(d3Var3.h1(), String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i16, i17), ykVar.f415291n);
            return;
        }
        if (numValueOf != null && numValueOf.intValue() == 5) {
            com.tencent.mm.storage.d3 d3Var4 = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var4);
            eg3.a.c(ykVar, appCompatActivity, d3Var4.h1());
            com.tencent.mm.storage.d3 d3Var5 = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var5);
            fg3.d.b(d3Var5.h1(), String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i16, i17), ykVar.f415288h);
            return;
        }
        if (numValueOf == null || numValueOf.intValue() != 6) {
            StringBuilder sb6 = new StringBuilder("illegal service type(");
            sb6.append(ykVar != null ? Integer.valueOf(ykVar.f415285e) : null);
            sb6.append("), ignore.");
            com.tencent.mm.sdk.platformtools.m2.j("ContactWidgetTabBizHeaderView", sb6.toString(), null);
            return;
        }
        com.tencent.mm.storage.d3 d3Var6 = this.f145398f;
        kotlin.jvm.internal.o.d(d3Var6);
        eg3.a.a(ykVar, appCompatActivity, d3Var6.h1());
        com.tencent.mm.storage.d3 d3Var7 = this.f145398f;
        kotlin.jvm.internal.o.d(d3Var7);
        fg3.d.b(d3Var7.h1(), String.valueOf(ykVar.f415284d), ykVar.f415287g, "menu_click", 0, 0, 126, ykVar.f415286f, fg3.d.a(i16, i17), ykVar.f415288h);
    }

    public final void p() {
        boolean z16 = System.currentTimeMillis() - v.Q < 2000;
        oh5.g gVar = this.f145405m;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        bk1.j.a((ImageView) value, this.f145398f, this.f145401i, z16);
        Object value2 = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        ((ImageView) value2).setOnClickListener(new b2(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x021a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(java.lang.String r21) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 555
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.v2.q(java.lang.String):void");
    }

    public final void r() {
        if (this.f145398f == null || this.f145403k) {
            View viewF = f();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewF, arrayList.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewF, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewN = n();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewN, arrayList2.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewB = b();
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewB, arrayList3.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewB, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        oj.o0(e().getPaint(), 0.8f);
        oh5.g gVar = this.G;
        Object value = ((oh5.n) gVar).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        oj.o0(((TextView) value).getPaint(), 0.8f);
        Object value2 = ((oh5.n) this.I).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        oj.o0(((TextView) value2).getPaint(), 0.8f);
        AppCompatActivity appCompatActivity = this.f145397e;
        if (is4.a.q(appCompatActivity) >= 1.125f) {
            Object value3 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value3, "getValue(...)");
            ((TextView) value3).setText(appCompatActivity.getResources().getString(R.string.bca));
        } else {
            Object value4 = ((oh5.n) gVar).getValue();
            kotlin.jvm.internal.o.f(value4, "getValue(...)");
            TextView textView = (TextView) value4;
            com.tencent.mm.storage.d3 d3Var = this.f145398f;
            textView.setText(d3Var != null && d3Var.f248408q1 == 1 ? appCompatActivity.getResources().getString(R.string.n_0) : appCompatActivity.getResources().getString(R.string.bcd));
        }
        TextView textViewE = e();
        com.tencent.mm.storage.d3 d3Var2 = this.f145398f;
        textViewE.setText(d3Var2 != null && d3Var2.f248408q1 == 1 ? appCompatActivity.getResources().getString(R.string.n9z) : appCompatActivity.getResources().getString(R.string.bcc));
        Object value5 = ((oh5.n) this.D).getValue();
        kotlin.jvm.internal.o.f(value5, "getValue(...)");
        ((View) value5).setOnClickListener(new i2(this));
        Object value6 = ((oh5.n) this.F).getValue();
        kotlin.jvm.internal.o.f(value6, "getValue(...)");
        ((View) value6).setOnClickListener(new j2(this));
        Object value7 = ((oh5.n) this.H).getValue();
        kotlin.jvm.internal.o.f(value7, "getValue(...)");
        ((View) value7).setOnClickListener(new k2(this));
        Object value8 = ((oh5.n) this.f145392J).getValue();
        kotlin.jvm.internal.o.f(value8, "getValue(...)");
        ((View) value8).setOnClickListener(new l2(this));
        Object value9 = ((oh5.n) this.L).getValue();
        kotlin.jvm.internal.o.f(value9, "getValue(...)");
        ((View) value9).setOnClickListener(new m2(this));
        Object value10 = ((oh5.n) this.N).getValue();
        kotlin.jvm.internal.o.f(value10, "getValue(...)");
        ((View) value10).setOnClickListener(new n2(this));
        com.tencent.wechat.iam.biz.o.f203015b.d(new o2(this));
        MMActivity mMActivity = this.f145394b;
        boolean z16 = mMActivity.getIntent() != null && mMActivity.getIntent().getBooleanExtra("KIsHardDevice", false);
        v vVar = this.f145396d;
        if (z16) {
            boolean zB = vVar.b();
            kotlin.jvm.internal.o.d(this.f145398f);
            com.tencent.mm.storage.d3 d3Var3 = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var3);
            if (!d3Var3.u2() || !zB) {
                if (zB) {
                    e().setText(appCompatActivity.getResources().getString(R.string.bbp));
                } else {
                    e().setText(appCompatActivity.getResources().getString(R.string.bbt));
                }
            }
        }
        boolean z17 = z16 && !vVar.b();
        if (!this.f145404l) {
            com.tencent.mm.storage.d3 d3Var4 = this.f145398f;
            kotlin.jvm.internal.o.d(d3Var4);
            if (!d3Var4.u2() || z17) {
                View viewN2 = n();
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewN2, arrayList4.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewN2.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewN2, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewB2 = b();
                ArrayList arrayList5 = new ArrayList();
                arrayList5.add(8);
                Collections.reverse(arrayList5);
                ie0.a.d(viewB2, arrayList5.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewB2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(viewB2, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View viewF2 = f();
                ArrayList arrayList6 = new ArrayList();
                arrayList6.add(0);
                Collections.reverse(arrayList6);
                ie0.a.d(viewF2, arrayList6.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewF2.setVisibility(((Integer) arrayList6.get(0)).intValue());
                ie0.a.f(viewF2, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            View viewN3 = n();
            ArrayList arrayList7 = new ArrayList();
            ThreadLocal threadLocal3 = je0.c.f279565a;
            arrayList7.add(0);
            Collections.reverse(arrayList7);
            ie0.a.d(viewN3, arrayList7.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN3.setVisibility(((Integer) arrayList7.get(0)).intValue());
            ie0.a.f(viewN3, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewB3 = b();
            ArrayList arrayList8 = new ArrayList();
            arrayList8.add(8);
            Collections.reverse(arrayList8);
            ie0.a.d(viewB3, arrayList8.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewB3.setVisibility(((Integer) arrayList8.get(0)).intValue());
            ie0.a.f(viewB3, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewF3 = f();
            ArrayList arrayList9 = new ArrayList();
            arrayList9.add(8);
            Collections.reverse(arrayList9);
            ie0.a.d(viewF3, arrayList9.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewF3.setVisibility(((Integer) arrayList9.get(0)).intValue());
            ie0.a.f(viewF3, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewB4 = b();
        ArrayList arrayList10 = new ArrayList();
        ThreadLocal threadLocal4 = je0.c.f279565a;
        arrayList10.add(0);
        Collections.reverse(arrayList10);
        ie0.a.d(viewB4, arrayList10.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewB4.setVisibility(((Integer) arrayList10.get(0)).intValue());
        ie0.a.f(viewB4, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewN4 = n();
        ArrayList arrayList11 = new ArrayList();
        arrayList11.add(8);
        Collections.reverse(arrayList11);
        ie0.a.d(viewN4, arrayList11.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewN4.setVisibility(((Integer) arrayList11.get(0)).intValue());
        ie0.a.f(viewN4, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewF4 = f();
        ArrayList arrayList12 = new ArrayList();
        arrayList12.add(8);
        Collections.reverse(arrayList12);
        ie0.a.d(viewF4, arrayList12.toArray(), "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewF4.setVisibility(((Integer) arrayList12.get(0)).intValue());
        ie0.a.f(viewF4, "com/tencent/mm/plugin/profile/ui/tab/ContactWidgetTabBizHeaderView", "updateFocus", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        oh5.g gVar2 = this.K;
        Object value11 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value11, "getValue(...)");
        ((TextView) value11).setText(appCompatActivity.getResources().getString(R.string.n9p));
        oh5.g gVar3 = this.M;
        Object value12 = ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(value12, "getValue(...)");
        ((TextView) value12).setText(appCompatActivity.getResources().getString(R.string.n9q));
        oh5.g gVar4 = this.O;
        Object value13 = ((oh5.n) gVar4).getValue();
        kotlin.jvm.internal.o.f(value13, "getValue(...)");
        ((TextView) value13).setText(appCompatActivity.getResources().getString(R.string.n9r));
        Object value14 = ((oh5.n) gVar2).getValue();
        kotlin.jvm.internal.o.f(value14, "getValue(...)");
        TextPaint paint = ((TextView) value14).getPaint();
        kotlin.jvm.internal.o.f(paint, "getPaint(...)");
        paint.setStyle(Paint.Style.FILL_AND_STROKE);
        paint.setStrokeWidth(0.8f);
        Object value15 = ((oh5.n) gVar3).getValue();
        kotlin.jvm.internal.o.f(value15, "getValue(...)");
        TextPaint paint2 = ((TextView) value15).getPaint();
        kotlin.jvm.internal.o.f(paint2, "getPaint(...)");
        paint2.setStyle(Paint.Style.FILL_AND_STROKE);
        paint2.setStrokeWidth(0.8f);
        Object value16 = ((oh5.n) gVar4).getValue();
        kotlin.jvm.internal.o.f(value16, "getValue(...)");
        TextPaint paint3 = ((TextView) value16).getPaint();
        kotlin.jvm.internal.o.f(paint3, "getPaint(...)");
        paint3.setStyle(Paint.Style.FILL_AND_STROKE);
        paint3.setStrokeWidth(0.8f);
    }

    /* JADX WARN: Removed duplicated region for block: B:192:0x069f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x014e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void s() {
        /*
            Method dump skipped, instructions count: 2014
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.v2.s():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void t() throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 272
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.profile.ui.tab.v2.t():void");
    }
}
