package com.tencent.mm.plugin.finder.live.plugin;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.WeakHashMap;
import org.json.JSONException;
import wq4.sg1;

/* loaded from: classes3.dex */
public final class s3 extends d {
    public final qe2.d A;
    public final com.tencent.mm.plugin.finder.live.widget.u3 B;
    public final com.tencent.mm.plugin.finder.live.widget.z3 C;
    public final com.tencent.mm.plugin.finder.live.widget.m5 D;
    public final HashMap E;
    public final oh5.g F;
    public int G;
    public final List H;

    /* renamed from: u */
    public final aj0.c f108208u;

    /* renamed from: v */
    public final String f108209v;

    /* renamed from: w */
    public final oh5.g f108210w;

    /* renamed from: x */
    public final zk2.d f108211x;

    /* renamed from: y */
    public final com.tencent.mm.plugin.finder.live.widget.j5 f108212y;

    /* renamed from: z */
    public final com.tencent.mm.plugin.finder.live.widget.co f108213z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s3(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108208u = statusMonitor;
        this.f108209v = "Finder.FinderLiveAnchorBottomOptionPlugin";
        this.f108210w = oh5.h.a(new q3(root));
        View viewFindViewById = root.findViewById(R.id.muu);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        zk2.d dVar = new zk2.d((ViewGroup) viewFindViewById, statusMonitor, this);
        this.f108211x = dVar;
        View viewFindViewById2 = root.findViewById(R.id.i2v);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.j5 j5Var = new com.tencent.mm.plugin.finder.live.widget.j5((ViewGroup) viewFindViewById2, statusMonitor, this);
        this.f108212y = j5Var;
        View viewFindViewById3 = root.findViewById(R.id.qxu);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.k40 k40Var = new com.tencent.mm.plugin.finder.live.widget.k40((ViewGroup) viewFindViewById3, statusMonitor, this);
        View viewFindViewById4 = root.findViewById(R.id.jv3);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.co coVar = new com.tencent.mm.plugin.finder.live.widget.co((ViewGroup) viewFindViewById4, statusMonitor, this);
        this.f108213z = coVar;
        View viewFindViewById5 = root.findViewById(R.id.j0u);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.c5 c5Var = new com.tencent.mm.plugin.finder.live.widget.c5((ViewGroup) viewFindViewById5, statusMonitor, this);
        View viewFindViewById6 = root.findViewById(R.id.iri);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        this.A = new qe2.d((ViewGroup) viewFindViewById6, statusMonitor, this);
        View viewFindViewById7 = root.findViewById(R.id.er_);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.u3 u3Var = new com.tencent.mm.plugin.finder.live.widget.u3((ViewGroup) viewFindViewById7, statusMonitor, this);
        this.B = u3Var;
        View viewFindViewById8 = root.findViewById(R.id.jyz);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.s3 s3Var = new com.tencent.mm.plugin.finder.live.widget.s3((ViewGroup) viewFindViewById8, statusMonitor, this);
        View viewFindViewById9 = root.findViewById(R.id.eyy);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.z3 z3Var = new com.tencent.mm.plugin.finder.live.widget.z3((ViewGroup) viewFindViewById9, statusMonitor, this);
        this.C = z3Var;
        View viewFindViewById10 = root.findViewById(R.id.jrk);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        com.tencent.mm.plugin.finder.live.widget.m5 m5Var = new com.tencent.mm.plugin.finder.live.widget.m5((ViewGroup) viewFindViewById10, statusMonitor, this);
        this.D = m5Var;
        this.E = ph5.c1.h(new oh5.l(16, dVar), new oh5.l(10, j5Var), new oh5.l(12, coVar), new oh5.l(11, z3Var), new oh5.l(5, u3Var), new oh5.l(1, m5Var), new oh5.l(18, k40Var), new oh5.l(8, s3Var));
        this.F = oh5.h.a(new p3(root));
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        int i16 = ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        if (!v0()) {
            if (!(di0.b.T1 != null)) {
                root.post(new m3(root, i16, this));
            }
        }
        n3 n3Var = new n3(this, root, i16);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.d1.u(root, n3Var);
        if (!v0()) {
            md2.k4.m3(md2.k4.f304092a, root, "Finder.FinderLiveAnchorBottomOptionPlugin", false, false, 12, null);
        }
        this.H = ph5.c0.i(u3Var, dVar, j5Var, coVar, k40Var, c5Var, s3Var, z3Var);
    }

    @Override // aj0.a
    public void A0(int i16, int i17, Intent intent) {
        StringBuilder sb6 = new StringBuilder("onActivityResult requestCode:");
        sb6.append(i16);
        sb6.append(",resultCode is ok:");
        sb6.append(i17 == -1);
        com.tencent.mm.sdk.platformtools.m2.j(this.f108209v, sb6.toString(), null);
        qe2.d dVar = this.A;
        dVar.getClass();
        if (i16 == 1002 && i17 == -1) {
            Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("KEY_PARAMS_LOTTERY_SOURCE", -1)) : null;
            com.tencent.mm.sdk.platformtools.m2.j(dVar.f336110g, "onActivityResult Source:" + numValueOf, null);
            aj0.c.e(dVar.f336108e, aj0.b.f3748d3, null, 2, null);
            ld2.u.a(dVar.f336109f, kotlinx.coroutines.p1.f293216c, null, new qe2.b(dVar, null), 2, null);
            if (numValueOf == null) {
                return;
            }
            numValueOf.intValue();
        }
    }

    public final void A1() {
        md2.k4 k4Var = md2.k4.f304092a;
        oh5.g gVar = this.F;
        Context context = ((ViewGroup) ((oh5.n) gVar).getValue()).getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        if (k4Var.Z1(context)) {
            return;
        }
        LinkedList linkedList = new LinkedList();
        int childCount = ((ViewGroup) ((oh5.n) gVar).getValue()).getChildCount();
        int i16 = 0;
        int i17 = 0;
        while (true) {
            if (i17 >= childCount) {
                break;
            }
            View childAt = ((ViewGroup) ((oh5.n) gVar).getValue()).getChildAt(i17);
            View view = childAt.getVisibility() == 0 ? childAt : null;
            if (view != null) {
                linkedList.add(view);
            }
            i17++;
        }
        if (this.G != linkedList.size()) {
            this.G = linkedList.size();
            for (Object obj : linkedList) {
                int i18 = i16 + 1;
                if (i16 < 0) {
                    ph5.c0.p();
                    throw null;
                }
                View view2 = (View) obj;
                if (i16 != 0) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
                    if (marginLayoutParams != null) {
                        marginLayoutParams.setMargins(((Number) ((oh5.n) this.f108210w).getValue()).intValue(), marginLayoutParams.topMargin, marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
                    } else {
                        marginLayoutParams = null;
                    }
                    view2.setLayoutParams(marginLayoutParams);
                } else {
                    ViewGroup.LayoutParams layoutParams2 = view2.getLayoutParams();
                    ViewGroup.MarginLayoutParams marginLayoutParams2 = layoutParams2 instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams2 : null;
                    if (marginLayoutParams2 != null) {
                        marginLayoutParams2.setMargins(is4.a.f(this.f3734d.getContext(), R.dimen.c9), marginLayoutParams2.topMargin, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
                    } else {
                        marginLayoutParams2 = null;
                    }
                    view2.setLayoutParams(marginLayoutParams2);
                }
                i16 = i18;
            }
        }
    }

    public final void B1(Intent intent) {
        Intent intent2;
        ViewGroup viewGroup = this.f3734d;
        if (intent == null) {
            Context context = viewGroup.getContext();
            Activity activity = context instanceof Activity ? (Activity) context : null;
            intent = activity != null ? activity.getIntent() : null;
        }
        if ((intent != null ? intent.getIntExtra("KEY_PARAMS_DO_ACTION", 0) : 0) == 7 && ((zd2.v0) P0(zd2.v0.class)).N2) {
            Context context2 = viewGroup.getContext();
            Activity activity2 = context2 instanceof Activity ? (Activity) context2 : null;
            if (activity2 != null && (intent2 = activity2.getIntent()) != null) {
                intent2.putExtra("KEY_PARAMS_DO_ACTION", 0);
            }
            this.D.k(null);
            md2.k4.f304092a.d3();
        }
    }

    public final void C1() {
        ah0.v.V(new o3(this));
    }

    public final void D1() {
        if (((zd2.v0) P0(zd2.v0.class)).W4()) {
            this.f108213z.f111469i = true;
            E1();
            K0(0);
            A1();
        }
    }

    public final void E1() throws JSONException {
        if (((zd2.v0) P0(zd2.v0.class)).N2) {
            B1(null);
        }
        com.tencent.mm.plugin.finder.live.widget.m5 m5Var = this.D;
        if (m5Var.f112480f) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.w4((pp2.qa) mVarC, yc2.r1.f434475y0, ((yc2.h0) bv4.n0.c(yc2.h0.class)).Ia(yc2.p1.f434240f), null, null, null, null, false, 124, null);
            xc2.e.f422337a.j(m5Var.f112482h, false);
            m5Var.f112480f = false;
            tb2.e eVarS0 = m5Var.f112479e.S0();
            if (eVarS0 != null) {
                w62.c.b(w62.c.f389175a, eVarS0, 1, 0, null, 0, 28, null);
            }
        }
        m5Var.f112478d.setVisibility(0);
    }

    public final void F1() {
        StringBuilder sb6 = new StringBuilder("anchor animate close def ");
        sg1 sg1Var = ((zd2.v0) P0(zd2.v0.class)).f444130c4;
        sb6.append(sg1Var != null ? Integer.valueOf(sg1Var.getInteger(3)) : null);
        com.tencent.mm.sdk.platformtools.m2.j("LiveButtonChangeController", sb6.toString(), null);
        sg1 sg1Var2 = ((zd2.v0) P0(zd2.v0.class)).f444130c4;
        if ((sg1Var2 != null ? sg1Var2.getInteger(3) : 0) > 0) {
            return;
        }
        ld2.u.n(this, null, null, new r3(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        e72.r rVar;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal == 27) {
            this.D.getClass();
            return;
        }
        if (iOrdinal == 123) {
            this.f108213z.f111469i = true;
        } else if (iOrdinal == 124 && (rVar = (e72.r) T0(e72.r.class)) != null) {
            e72.r.O3(rVar, "liveModeChange", false, 2, null);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() throws JSONException {
        cc2.e8 e8Var;
        super.O0();
        this.A.getClass();
        com.tencent.mm.plugin.finder.live.widget.z3 z3Var = this.C;
        zd2.v0 v0Var = (zd2.v0) z3Var.f113761f.P0(zd2.v0.class);
        v0Var.W5.postValue("");
        v0Var.R5.postValue(Boolean.FALSE);
        v0Var.S5 = null;
        v0Var.X5 = "";
        z3Var.f113759d.setVisibility(8);
        zk2.d dVar = this.f108211x;
        dVar.getClass();
        xc2.e.f422337a.e(dVar.f445458t, false);
        cc2.p8 p8Var = this.D.f112483i;
        if (p8Var == null || (e8Var = p8Var.f22525f) == null) {
            return;
        }
        e8Var.h();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((zd2.v0) P0(zd2.v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void k1(Intent intent) {
        B1(intent);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        qe2.d dVar = this.A;
        dVar.getClass();
        String string = bundle != null ? bundle.getString("ACTION_POST_PORTRAIT", "") : null;
        if (kotlin.jvm.internal.o.b(string != null ? string : "", "PORTRAIT_ACTION_GOTO_CREATE_LOTTERY")) {
            i iVar = dVar.f336109f;
            String str = ((zd2.x0) iVar.P0(zd2.x0.class)).f444321u;
            long j16 = ((zd2.x0) iVar.P0(zd2.x0.class)).f444317q.getLong(0);
            long j17 = ((zd2.x0) iVar.P0(zd2.x0.class)).f444313m;
            String str2 = ((zd2.v0) iVar.P0(zd2.v0.class)).f444185n;
            StringBuilder sb6 = new StringBuilder("jumpToCreateLotteryImpl root.context is activity:");
            ViewGroup viewGroup = dVar.f336107d;
            sb6.append(viewGroup.getContext() instanceof Activity);
            sb6.append(",liveId:");
            sb6.append(j16);
            sb6.append(",objectId:");
            sb6.append(j17);
            sb6.append(",nonceId:");
            sb6.append(str);
            com.tencent.mm.sdk.platformtools.m2.j(dVar.f336110g, sb6.toString(), null);
            if (!(viewGroup.getContext() instanceof Activity) || j16 == 0 || j17 == 0) {
                return;
            }
            if (str.length() > 0) {
                if (((zd2.v0) iVar.P0(zd2.v0.class)).Q) {
                    ((yc2.p0) bv4.n0.c(yc2.p0.class)).cb(1);
                }
                Context context = viewGroup.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                dz0.na naVar = (dz0.na) bv4.n0.c(dz0.na.class);
                Intent intent = new Intent();
                intent.putExtra("KEY_PARAMS_LOTTERY_SOURCE", 0);
                intent.putExtra("KEY_PARAMS_LIVE_ID", j16);
                intent.putExtra("KEY_PARAMS_OBJECT_ID", j17);
                intent.putExtra("KEY_PARAMS_NONCE_ID", str);
                intent.putExtra("KEY_PARAMS_ANCHOR_USERNAME", str2);
                ((com.tencent.mm.plugin.finder.assist.j0) naVar).vb((Activity) context, intent, 1002);
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.d
    public HashMap u1() {
        return this.E;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.d, com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        e72.r rVar;
        super.y0();
        com.tencent.mm.plugin.finder.live.widget.z3 z3Var = this.C;
        i iVar = z3Var.f113761f;
        ((zd2.v0) iVar.S0().a(zd2.v0.class)).R5.observe(iVar, new com.tencent.mm.plugin.finder.live.widget.y3(z3Var));
        ArrayList arrayList = new ArrayList();
        for (Object obj : this.H) {
            if (obj instanceof e72.h) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            e72.h hVar = next instanceof e72.h ? (e72.h) next : null;
            if (hVar != null && (rVar = (e72.r) T0(e72.r.class)) != null) {
                LinkedList linkedList = rVar.f219545o;
                if (!linkedList.contains(hVar)) {
                    com.tencent.mm.sdk.platformtools.m2.j(rVar.f219543m, "registerEntrance = " + hVar, null);
                    linkedList.add(hVar);
                }
            }
        }
        e72.r rVar2 = (e72.r) T0(e72.r.class);
        if (rVar2 != null) {
            e72.r.O3(rVar2, this.f108209v + "-mount", false, 2, null);
        }
    }
}
