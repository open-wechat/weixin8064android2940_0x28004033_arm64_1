package com.tencent.mm.plugin.finder.live.plugin;

import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Point;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONException;
import wq4.ox1;
import wq4.sd5;
import wq4.v42;

/* loaded from: classes3.dex */
public final class v40 extends i implements v52.e5 {
    public final Point A;
    public kotlinx.coroutines.q2 B;
    public kotlinx.coroutines.q2 C;
    public Long D;
    public String E;
    public final List F;
    public final List G;
    public final List H;
    public final oh5.g I;

    /* renamed from: J */
    public final di5.l f108626J;

    /* renamed from: p */
    public final ViewGroup f108627p;

    /* renamed from: q */
    public final ViewGroup f108628q;

    /* renamed from: r */
    public final aj0.c f108629r;

    /* renamed from: s */
    public final String f108630s;

    /* renamed from: t */
    public final LinkedList f108631t;

    /* renamed from: u */
    public ul0 f108632u;

    /* renamed from: v */
    public ul0 f108633v;

    /* renamed from: w */
    public final ViewGroup f108634w;

    /* renamed from: x */
    public final ScrollView f108635x;

    /* renamed from: y */
    public final View f108636y;

    /* renamed from: z */
    public final ViewGroup f108637z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v40(ViewGroup liveRootView, ViewGroup promoteBubbleContainerParent, aj0.c statusMonitor) {
        super(promoteBubbleContainerParent, statusMonitor, null);
        kotlin.jvm.internal.o.g(liveRootView, "liveRootView");
        kotlin.jvm.internal.o.g(promoteBubbleContainerParent, "promoteBubbleContainerParent");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f108627p = liveRootView;
        this.f108628q = promoteBubbleContainerParent;
        this.f108629r = statusMonitor;
        this.f108630s = "FinderLivePromoteBubblePlugin";
        LinkedList linkedList = new LinkedList();
        this.f108631t = linkedList;
        this.A = com.tencent.mm.ui.nk.b(com.tencent.mm.sdk.platformtools.a3.f181960a);
        this.F = ph5.b0.c(ki.class);
        this.G = ph5.c0.i(qd2.y.class, qd2.z.class);
        this.H = ph5.c0.i(qd2.m0.class, qd2.k0.class, b6.class);
        this.I = oh5.h.a(new x30(this));
        this.f108626J = new j40(this);
        View viewFindViewById = promoteBubbleContainerParent.findViewById(R.id.fio);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f108634w = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = promoteBubbleContainerParent.findViewById(R.id.fip);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f108635x = (ScrollView) viewFindViewById2;
        View viewFindViewById3 = promoteBubbleContainerParent.findViewById(R.id.fil);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f108636y = viewFindViewById3;
        View viewFindViewById4 = promoteBubbleContainerParent.findViewById(R.id.fim);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        com.tencent.mm.ui.oj.o0(((TextView) viewFindViewById4).getPaint(), 0.8f);
        View viewFindViewById5 = promoteBubbleContainerParent.findViewById(R.id.qya);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f108637z = (ViewGroup) viewFindViewById5;
        linkedList.add(new l30(this));
        linkedList.add(new m30(this));
        linkedList.add(new n30(this));
        linkedList.add(new o30(this));
        linkedList.add(new p30(this));
        linkedList.add(new q30(this));
        linkedList.add(new r30(this));
        linkedList.add(new s30(this));
        linkedList.add(new t30(this));
        linkedList.add(new e30(this));
        linkedList.add(new f30(this));
        linkedList.add(new g30(this));
        linkedList.add(new h30(this));
        linkedList.add(new i30(this));
        linkedList.add(new j30(this));
        linkedList.add(new k30(this));
        if (v0()) {
            return;
        }
        Point pointB = com.tencent.mm.ui.nk.b(promoteBubbleContainerParent.getContext());
        if (pointB.x >= (pointB.y / 3) * 2) {
            ViewGroup.LayoutParams layoutParams = promoteBubbleContainerParent.getLayoutParams();
            layoutParams.width = (pointB.x / 2) + ((int) promoteBubbleContainerParent.getContext().getResources().getDimension(R.dimen.dl));
            promoteBubbleContainerParent.setLayoutParams(layoutParams);
        }
    }

    public static final void s1(v40 v40Var, qd2.t tVar) throws Resources.NotFoundException {
        qd2.t tVarA;
        v40Var.getClass();
        String str = "[addPromoteData],promoteData = " + tVar.f335623d;
        String str2 = v40Var.f108630s;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        ul0 ul0Var = v40Var.f108632u;
        if (((ul0Var == null || (tVarA = ul0Var.A()) == null) ? -1L : tVarA.f335623d) == tVar.c()) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[addPromoteData],promoteData = " + tVar.f335623d + ", already add", null);
            return;
        }
        if (!((zd2.c6) v40Var.P0(zd2.c6.class)).f443648i && ((tVar instanceof qd2.m0) || (tVar instanceof qd2.k0))) {
            com.tencent.mm.sdk.platformtools.m2.j("MMFinder.LiveShopSlice", "shoppingAvailable false, reset promotingProduct", null);
            return;
        }
        StringBuilder sb6 = new StringBuilder("showBubble: reportExtBuff:");
        com.tencent.mm.protobuf.g gVar = tVar.f335635s;
        sb6.append(gVar != null ? new String(gVar.g(), wk5.c.f393260a) : "");
        sb6.append(", businessExtBuff:");
        com.tencent.mm.protobuf.g gVar2 = tVar.f335636t;
        sb6.append(gVar2 != null ? new String(gVar2.g(), wk5.c.f393260a) : "");
        com.tencent.mm.sdk.platformtools.m2.j("kenneth_PromoteReport", sb6.toString(), null);
        v40Var.D1(tVar);
        v40Var.w1(tVar);
        ul0 ul0VarB1 = v40Var.B1(tVar);
        if (ul0VarB1 != null) {
            ul0 ul0Var2 = v40Var.f108632u;
            if (ul0Var2 != null) {
                ul0Var2.g0();
            }
            if (v40Var.f108633v != null) {
                ((zd2.e5) v40Var.P0(zd2.e5.class)).f443750f.postValue(null);
            }
            ul0VarB1.j(tVar);
            v40Var.E1(null);
            v40Var.x1(ul0VarB1);
            v40Var.u1(v40Var.f108632u, ul0VarB1);
            v40Var.f108632u = ul0VarB1;
            ((zd2.c6) v40Var.P0(zd2.c6.class)).Q3(tVar);
            y62.ct ctVar = (y62.ct) v40Var.T0(y62.ct.class);
            if (ctVar != null) {
                ctVar.R3(v40Var);
            }
            v40Var.F1();
            i.a1(v40Var, null, v40Var.f108630s, false, 4, null);
        }
        ((zd2.c6) v40Var.P0(zd2.c6.class)).f443644J = 0L;
        ah0.v.T(1000L, new w30(v40Var));
    }

    public static final void t1(v40 v40Var) {
        com.tencent.mm.plugin.finder.live.widget.qi qiVar;
        ci ciVar = (ci) v40Var.W0(ci.class);
        if (ciVar != null && (qiVar = ciVar.f106240p) != null) {
            qiVar.a();
        }
        si0 si0Var = (si0) v40Var.W0(si0.class);
        if (si0Var != null) {
            si0Var.s1();
        }
        mx mxVar = (mx) v40Var.W0(mx.class);
        if (mxVar != null) {
            mxVar.u1();
        }
        ((zd2.v0) v40Var.P0(zd2.v0.class)).f444260z2.postValue(Boolean.FALSE);
    }

    public final void A1(ul0 ul0Var, ul0 ul0Var2) {
        View view = ul0Var != null ? ul0Var.getView() : null;
        View view2 = ul0Var2.getView();
        C1("doShopBubbleShowAnimate", view);
        ViewGroup viewGroup = this.f108634w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("promoteBubbleContainer");
            throw null;
        }
        viewGroup.addView(view2);
        if (md2.k4.f304092a.A1()) {
            s3 s3Var = (s3) W0(s3.class);
            if (s3Var != null) {
                s3Var.F1();
            }
        } else {
            ld0 ld0Var = (ld0) W0(ld0.class);
            if (ld0Var != null) {
                ld0Var.J1();
            }
        }
        if (!ul0Var2.n0()) {
            com.tencent.mm.sdk.platformtools.m2.e("IFinderLivePromoteItem", "runShopBubbleAnimateV2 when shopping not visible", null);
            return;
        }
        View view3 = ul0Var2.getView();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(0.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "runShopBubbleAnimateV2", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderBaseLivePlugin;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        float fFloatValue = ((Float) arrayList.get(0)).floatValue();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(Float.valueOf(fFloatValue));
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "runShopBubbleAnimateV2", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderBaseLivePlugin;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "runShopBubbleAnimateV2", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderBaseLivePlugin;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/plugin/IFinderLivePromoteItem", "runShopBubbleAnimateV2", "(Lcom/tencent/mm/plugin/finder/live/plugin/FinderBaseLivePlugin;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.bottomMargin = -((int) view3.getResources().getDimension(R.dimen.br));
        }
        view3.post(new pl0(view3, ul0Var2, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void B(Bundle bundle, Object obj, long j16) {
        this.f3734d.postDelayed(new n40(this, bundle, obj, j16), 500L);
    }

    public final ul0 B1(qd2.t tVar) {
        for (u30 u30Var : this.f108631t) {
            if (u30Var.a(tVar)) {
                return u30Var.b(tVar);
            }
        }
        return null;
    }

    @Override // v52.e5
    public void C0() {
        K0(8);
    }

    public final void C1(String str, View view) {
        Boolean boolValueOf;
        StringBuilder sb6 = new StringBuilder("[removeOldViewAndLog] ");
        sb6.append(str);
        sb6.append(", contains:");
        ViewGroup viewGroup = this.f108634w;
        if (view == null) {
            boolValueOf = null;
        } else {
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                throw null;
            }
            boolValueOf = Boolean.valueOf(viewGroup.indexOfChild(view) != -1);
        }
        sb6.append(boolValueOf);
        sb6.append("?:false");
        com.tencent.mm.sdk.platformtools.m2.j(this.f108630s, sb6.toString(), null);
        if (viewGroup != null) {
            viewGroup.removeView(view);
        } else {
            kotlin.jvm.internal.o.o("promoteBubbleContainer");
            throw null;
        }
    }

    public final void D1(qd2.t tVar) {
        qd2.t tVarA;
        if (md2.k4.f304092a.A1()) {
            return;
        }
        ul0 ul0Var = this.f108632u;
        if (tVar.f335623d != ((ul0Var == null || (tVarA = ul0Var.A()) == null) ? 0L : tVarA.f335623d)) {
            y62.gr grVar = (y62.gr) T0(y62.gr.class);
            if (grVar != null) {
                sd5 sd5Var = new sd5();
                sd5Var.set(0, Long.valueOf(tVar.f335623d));
                sd5Var.set(2, 1);
                sd5Var.set(1, 1);
                sd5Var.set(3, tVar.f335635s);
                grVar.O3(sd5Var);
            }
            com.tencent.mm.protobuf.g gVar = tVar.f335635s;
            com.tencent.mm.sdk.platformtools.m2.j("kenneth_PromoteReport", "[reportExpose] reportExtBuff:".concat(gVar != null ? new String(gVar.g(), wk5.c.f393260a) : ""), null);
        }
    }

    public final void E1(Boolean bool) {
        if (md2.k4.f304092a.C1(S0())) {
            return;
        }
        Boolean bool2 = (Boolean) ((h62.h) P0(h62.h.class)).f259271f.getValue();
        int i16 = bool != null ? bool.booleanValue() : bool2 == null || kotlin.jvm.internal.o.b(bool2, Boolean.FALSE) ? 0 : 8;
        ul0 ul0Var = this.f108632u;
        if (ul0Var != null) {
            View viewFindViewById = ul0Var.getView().findViewById(ul0Var.b0());
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(i16));
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePromoteBubblePlugin", "showOrHideCloseView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePromoteBubblePlugin", "showOrHideCloseView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            x1(ul0Var);
        }
        ul0 ul0Var2 = this.f108633v;
        if (ul0Var2 != null) {
            View viewFindViewById2 = ul0Var2.getView().findViewById(ul0Var2.b0());
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(Integer.valueOf(i16));
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/plugin/FinderLivePromoteBubblePlugin", "showOrHideCloseView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/finder/live/plugin/FinderLivePromoteBubblePlugin", "showOrHideCloseView", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            x1(ul0Var2);
        }
    }

    public final void F1() {
        String str;
        Object objG;
        com.tencent.mm.protobuf.f fVarB;
        sf2.j5 j5Var = ((zd2.c6) S0().a(zd2.c6.class)).f443668w;
        qd2.t tVar = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        v42 v42Var = new v42();
        v42Var.set(0, Long.valueOf(tVar != null ? tVar.f335623d : 0L));
        v42Var.set(1, tVar != null ? tVar.a() : null);
        v42Var.set(2, tVar != null ? new com.tencent.mm.protobuf.g(tVar.b().toByteArray()) : null);
        if (tVar == null || (str = tVar.f335634r) == null) {
            str = "";
        }
        v42Var.set(4, str);
        v42Var.set(5, ((zd2.c6) S0().a(zd2.c6.class)).L);
        Object obj = "null";
        if (tVar == null || (fVarB = tVar.b()) == null || (objG = ah0.b0.g(fVarB)) == null) {
            objG = "null";
        }
        if (tVar != null) {
            ox1 ox1Var = new ox1();
            com.tencent.mm.protobuf.g gVarA = tVar.a();
            if (gVarA != null) {
                ox1Var.parseFrom(gVarA.g());
            }
            Object objG2 = ah0.b0.g(ox1Var);
            if (objG2 != null) {
                obj = objG2;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(this.f108630s, "[startOrUpdatePollingData] update polling extBUf = " + v42Var.getByteString(1) + ", current_promoting_id = " + v42Var.getLong(0) + ", promote_info_buffer = " + objG + ", ext_buffer = " + obj, null);
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.h(10, v42Var);
    }

    @Override // v52.e5
    public void F2() {
        K0(0);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // aj0.a
    public void I0() {
        ul0 ul0Var = this.f108632u;
        if (ul0Var != null) {
            ul0Var.onPause();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        kotlin.jvm.internal.o.g(status, "status");
        ah0.v.V(new t40(status, bundle, this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() throws JSONException, Resources.NotFoundException {
        super.O0();
        if (!((zd2.v0) P0(zd2.v0.class)).F5) {
            y1(false, false, false);
        }
        ul0 ul0Var = this.f108632u;
        if (ul0Var != null) {
            ul0Var.s();
        }
        md2.k4 k4Var = md2.k4.f304092a;
        qb2.nc.f334695h.f(10);
        this.f108632u = null;
        v1();
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void f1(Configuration configuration) {
        if (v0()) {
            return;
        }
        ViewGroup viewGroup = this.f108628q;
        Point pointB = com.tencent.mm.ui.nk.b(viewGroup.getContext());
        if (pointB.x >= (pointB.y / 3) * 2) {
            ViewGroup.LayoutParams layoutParams = viewGroup.getLayoutParams();
            layoutParams.width = (pointB.x / 2) + ((int) viewGroup.getContext().getResources().getDimension(R.dimen.dl));
            viewGroup.setLayoutParams(layoutParams);
        } else {
            ViewGroup.LayoutParams layoutParams2 = viewGroup.getLayoutParams();
            layoutParams2.width = -1;
            viewGroup.setLayoutParams(layoutParams2);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void i1(Bundle bundle) {
        this.f3734d.postDelayed(new k40(this, bundle), 500L);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void j1(Bundle bundle, long j16) {
        this.f3734d.postDelayed(new l40(this, bundle, j16), 500L);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i
    public void l1(Bundle bundle, Object obj) {
        this.f3734d.postDelayed(new m40(this, bundle, obj), 500L);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    @Override // v52.e5
    public int priority() {
        return 0;
    }

    public final void u1(ul0 ul0Var, ul0 ul0Var2) throws Resources.NotFoundException {
        View view = ul0Var != null ? ul0Var.getView() : null;
        View view2 = ul0Var2.getView();
        ViewGroup viewGroup = this.f108634w;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("promoteBubbleContainer");
            throw null;
        }
        if (viewGroup.getChildCount() == 0 || view == null) {
            if (ul0Var2 instanceof y70) {
                A1(ul0Var, ul0Var2);
                return;
            }
            StringBuilder sb6 = new StringBuilder("[addPromoteBubbleAnim] addView when container cnt = ");
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                throw null;
            }
            sb6.append(viewGroup.getChildCount());
            com.tencent.mm.sdk.platformtools.m2.j(this.f108630s, sb6.toString(), null);
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                throw null;
            }
            viewGroup.addView(view2);
            if (viewGroup != null) {
                viewGroup.requestLayout();
                return;
            } else {
                kotlin.jvm.internal.o.o("promoteBubbleContainer");
                throw null;
            }
        }
        if (ul0Var instanceof y70) {
            z1(ul0Var, new v30(this, ul0Var2, ul0Var, view, view2));
            return;
        }
        View view3 = ul0Var != null ? ul0Var.getView() : null;
        View view4 = ul0Var2.getView();
        if (ul0Var2 instanceof y70) {
            A1(ul0Var, ul0Var2);
            return;
        }
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("promoteBubbleContainer");
            throw null;
        }
        int height = viewGroup.getHeight();
        ViewGroup viewGroup2 = this.f108628q;
        ViewGroup.LayoutParams layoutParams = viewGroup2.getLayoutParams();
        layoutParams.height = height;
        viewGroup2.setLayoutParams(layoutParams);
        viewGroup.addView(view4);
        view4.post(new f40(view3, view4, this, ul0Var2));
    }

    public final void v1() {
        kotlinx.coroutines.q2 q2Var = this.B;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.D = null;
        this.E = null;
    }

    public final void w1(qd2.t tVar) {
        if (md2.k4.f304092a.C1(S0())) {
            return;
        }
        sf2.j5 j5Var = ((zd2.c6) P0(zd2.c6.class)).f443668w;
        qd2.t tVar2 = j5Var instanceof qd2.t ? (qd2.t) j5Var : null;
        long j16 = tVar2 != null ? tVar2.f335623d : 0L;
        String str = "[checkAndLaunchDelayDismissJob] curPromoteDataId = " + j16 + " , remotePromoteDataId = " + tVar.f335623d + " , delay:" + tVar.f335628i;
        String str2 = this.f108630s;
        com.tencent.mm.sdk.platformtools.m2.j(str2, str, null);
        if (j16 == tVar.f335623d && this.f108632u != null) {
            com.tencent.mm.sdk.platformtools.m2.j(str2, "[checkAndLaunchDelayDismissJob] return", null);
            return;
        }
        kotlinx.coroutines.q2 q2Var = this.C;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        qd2.t tVar3 = tVar.f335628i > 0 ? tVar : null;
        if (tVar3 != null) {
            this.C = ld2.u.e(this, null, null, new y30(tVar3, this, tVar, null), 3, null);
        }
    }

    public final void x1(ul0 ul0Var) {
        vh0.p pVar;
        ei0.v0 v0VarY0 = Y0();
        boolean z16 = false;
        if (v0VarY0 != null && (pVar = v0VarY0.D) != null && pVar.f()) {
            z16 = true;
        }
        String str = this.f108630s;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j(str, "[checkLayout] float mode, return.", null);
        } else if (v0()) {
            if (this.F.contains(ul0Var.getClass())) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j(str, "[checkLayout] enter", null);
            ul0Var.getView().post(new z30(ul0Var, this));
        }
    }

    @Override // v52.e5
    public String y() {
        return this.f108630s;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        LiveMutableData liveMutableData = ((zd2.e5) P0(zd2.e5.class)).f443750f;
        liveMutableData.f105769d = true;
        liveMutableData.observe(this, new h40(this));
        LiveMutableData liveMutableData2 = ((h62.h) P0(h62.h.class)).f259271f;
        liveMutableData2.f105769d = true;
        liveMutableData2.observe(this, new i40(this));
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void y1(boolean r31, boolean r32, boolean r33) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 503
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.v40.y1(boolean, boolean, boolean):void");
    }

    public final void z1(ul0 ul0Var, di5.a aVar) throws Resources.NotFoundException {
        if (md2.k4.f304092a.A1()) {
            s3 s3Var = (s3) W0(s3.class);
            if (s3Var != null) {
                s3Var.F1();
            }
        } else {
            ld0 ld0Var = (ld0) W0(ld0.class);
            if (ld0Var != null) {
                ld0Var.J1();
            }
        }
        if (ul0Var != null) {
            ul0Var.t(this, new g40(aVar));
        }
    }
}
