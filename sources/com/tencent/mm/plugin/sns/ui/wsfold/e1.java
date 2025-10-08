package com.tencent.mm.plugin.sns.ui.wsfold;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import android.view.animation.TranslateAnimation;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.improve.component.o1;
import com.tencent.mm.plugin.sns.ui.improve.component.x1;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLayoutManager;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collections;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.q2;

/* loaded from: classes4.dex */
public final class e1 extends a implements x1 {

    /* renamed from: d */
    public final oh5.g f161501d;

    /* renamed from: e */
    public final oh5.g f161502e;

    /* renamed from: f */
    public final oh5.g f161503f;

    /* renamed from: g */
    public final oh5.g f161504g;

    /* renamed from: h */
    public final oh5.g f161505h;

    /* renamed from: i */
    public final oh5.g f161506i;

    /* renamed from: m */
    public final oh5.g f161507m;

    /* renamed from: n */
    public final oh5.g f161508n;

    /* renamed from: o */
    public final oh5.g f161509o;

    /* renamed from: p */
    public final oh5.g f161510p;

    /* renamed from: q */
    public final oh5.g f161511q;

    /* renamed from: r */
    public boolean f161512r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f161501d = oh5.h.a(new u0(activity));
        this.f161502e = oh5.h.a(new p0(activity));
        this.f161503f = oh5.h.a(new n0(this));
        this.f161504g = oh5.h.a(new a1(this));
        this.f161505h = oh5.h.a(new w0(this));
        this.f161506i = oh5.h.a(new d1(this));
        this.f161507m = oh5.h.a(new m0(this));
        this.f161508n = oh5.h.a(new q0(this));
        this.f161509o = oh5.h.a(new z0(this));
        this.f161510p = oh5.h.a(new v0(this));
        this.f161511q = oh5.h.a(new o0(activity));
    }

    public static final com.tencent.mm.plugin.sns.ui.improve.component.l C3(e1 e1Var) {
        SnsMethodCalculate.markStartTimeMs("access$getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        e1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        com.tencent.mm.plugin.sns.ui.improve.component.l lVar = (com.tencent.mm.plugin.sns.ui.improve.component.l) ((oh5.n) e1Var.f161502e).getValue();
        SnsMethodCalculate.markEndTimeMs("getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        SnsMethodCalculate.markEndTimeMs("access$getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return lVar;
    }

    public static final boolean D3(e1 e1Var) {
        SnsMethodCalculate.markStartTimeMs("access$pageInvalid", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        e1Var.getClass();
        SnsMethodCalculate.markStartTimeMs("pageInvalid", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        boolean z16 = e1Var.getActivity().isDestroyed() || e1Var.getActivity().isFinishing();
        SnsMethodCalculate.markEndTimeMs("pageInvalid", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        SnsMethodCalculate.markEndTimeMs("access$pageInvalid", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return z16;
    }

    @Override // com.tencent.mm.plugin.sns.ui.wsfold.a
    public void B3(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        super.B3(recyclerView, struct, i16);
        F3().c(recyclerView, i16, struct.a());
        if (i16 == 0) {
            int iY = getLayoutManager().y();
            int size = E3().getData().size();
            if (iY != -1 && size - iY <= 3 && size > 0) {
                v vVarI3 = I3();
                vVarI3.getClass();
                SnsMethodCalculate.markStartTimeMs("loadMore", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
                if (vVarI3.J3()) {
                    q2 q2Var = vVarI3.f161588m;
                    if ((q2Var == null || ((b3) q2Var).Q()) ? false : true) {
                        m2.e("MicroMsg.SnsWsFoldDataUIC", "repeat loadmore job", null);
                        SnsMethodCalculate.markEndTimeMs("loadMore", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
                    } else {
                        vVarI3.f161588m = vVarI3.K3(new k(vVarI3, null));
                        SnsMethodCalculate.markEndTimeMs("loadMore", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
                    }
                } else {
                    SnsMethodCalculate.markEndTimeMs("loadMore", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldDataUIC");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.x1
    public void C1(pb3.o0 pendingData) {
        SnsMethodCalculate.markStartTimeMs("afterUpdate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        if (this.f161512r) {
            ImproveLayoutManager layoutManager = getLayoutManager();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldMainUIC", "afterUpdate", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            layoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(layoutManager, "com/tencent/mm/plugin/sns/ui/wsfold/SnsWsFoldMainUIC", "afterUpdate", "(Lcom/tencent/mm/plugin/mvvmlist/MvvmListPendingData;)V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        }
        J3();
        SnsMethodCalculate.markEndTimeMs("afterUpdate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    public final b E3() {
        SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        b bVar = (b) ((oh5.n) this.f161503f).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return bVar;
    }

    public final qz3.d F3() {
        SnsMethodCalculate.markStartTimeMs("getAutoPlayManager", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        qz3.d dVar = (qz3.d) ((oh5.n) this.f161511q).getValue();
        SnsMethodCalculate.markEndTimeMs("getAutoPlayManager", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return dVar;
    }

    public final ImproveLoadingMoreView G3() {
        SnsMethodCalculate.markStartTimeMs("getBottomLoadingView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        ImproveLoadingMoreView improveLoadingMoreView = (ImproveLoadingMoreView) ((oh5.n) this.f161508n).getValue();
        SnsMethodCalculate.markEndTimeMs("getBottomLoadingView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return improveLoadingMoreView;
    }

    public final v I3() {
        SnsMethodCalculate.markStartTimeMs("getDataUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        v vVar = (v) ((oh5.n) this.f161501d).getValue();
        SnsMethodCalculate.markEndTimeMs("getDataUIC", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return vVar;
    }

    public final void J3() {
        SnsMethodCalculate.markStartTimeMs("triggerVideoAutoPlay", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        qz3.d dVarF3 = F3();
        SnsMethodCalculate.markStartTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) ((oh5.n) this.f161509o).getValue();
        SnsMethodCalculate.markEndTimeMs("getRecyclerView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        kotlin.jvm.internal.o.f(wxRecyclerView, "<get-recyclerView>(...)");
        dVarF3.c(wxRecyclerView, 0, getVisibleItemView().a());
        SnsMethodCalculate.markEndTimeMs("triggerVideoAutoPlay", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    public final ImproveLayoutManager getLayoutManager() {
        SnsMethodCalculate.markStartTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        ImproveLayoutManager improveLayoutManager = (ImproveLayoutManager) ((oh5.n) this.f161510p).getValue();
        SnsMethodCalculate.markEndTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return improveLayoutManager;
    }

    public final o1 getVisibleItemView() {
        pz3.a aVar;
        e1 e1Var = this;
        SnsMethodCalculate.markStartTimeMs("getVisibleItemView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        int iW = getLayoutManager().w();
        int iY = getLayoutManager().y();
        ArrayList arrayList = I3().G3().f143239o;
        ArrayList arrayList2 = new ArrayList();
        if (iW <= iY) {
            int i16 = iW;
            while (i16 < arrayList.size()) {
                View viewFindViewByPosition = getLayoutManager().findViewByPosition(i16);
                if (viewFindViewByPosition != null) {
                    int[] iArr = new int[2];
                    viewFindViewByPosition.getLocationOnScreen(iArr);
                    int i17 = iArr[1];
                    SnsMethodCalculate.markStartTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
                    int iIntValue = ((Number) ((oh5.n) e1Var.f161504g).getValue()).intValue();
                    SnsMethodCalculate.markEndTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
                    SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
                    int iIntValue2 = ((Number) ((oh5.n) e1Var.f161505h).getValue()).intValue();
                    SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
                    if (i17 <= iIntValue - iIntValue2 && (aVar = (pz3.a) ph5.n0.Y(arrayList, i16)) != null) {
                        int i18 = iArr[0];
                        arrayList2.add(new com.tencent.mm.plugin.sns.ui.improve.component.g0(i16, aVar, viewFindViewByPosition, new Rect(i18, iArr[1], viewFindViewByPosition.getWidth() + i18, iArr[1] + viewFindViewByPosition.getHeight())));
                    }
                }
                if (i16 == iY) {
                    break;
                }
                i16++;
                e1Var = this;
            }
        }
        m2.j("MicroMsg.SnsWsFoldMainUIC", "getVisibleHolder range:[" + iW + ' ' + iY + "],snapshot size:" + arrayList2.size(), null);
        o1 o1Var = new o1(iW, iY, arrayList2);
        SnsMethodCalculate.markEndTimeMs("getVisibleItemView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        return o1Var;
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.x1
    public void j2(pb3.o0 pendingData) {
        SnsMethodCalculate.markStartTimeMs("beforeUpdate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        this.f161512r = getLayoutManager().getChildCount() <= 1;
        SnsMethodCalculate.markEndTimeMs("beforeUpdate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        SnsMethodCalculate.markStartTimeMs("setupRecyclerView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        WxRecyclerView wxRecyclerView = (WxRecyclerView) findViewById(R.id.txi);
        wxRecyclerView.setItemAnimator(null);
        wxRecyclerView.setLayoutManager(getLayoutManager());
        wxRecyclerView.setAdapter(E3());
        wxRecyclerView.f(new b1(this));
        E3().K(G3(), 2147483646, true);
        ((uz.e) ((vz.e) bv4.n0.c(vz.e.class))).aa(wxRecyclerView, getActivity().getClass().getName());
        G3().b();
        wxRecyclerView.getViewTreeObserver().addOnGlobalLayoutListener(new c1(wxRecyclerView));
        SnsMethodCalculate.markEndTimeMs("setupRecyclerView", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), p1.f293216c, null, new x0(this, null), 2, null);
        s65.a1.h(G3(), new y0(this));
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        qz3.d dVarF3 = F3();
        dVarF3.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        m2.j("MicroMsg.Improve.AutoPlayUtil", "onUIDestroy", null);
        dVarF3.b().c();
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        s65.a1.h(G3(), null);
        SnsMethodCalculate.markStartTimeMs("releaseWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        qz3.w.f341255d = null;
        TranslateAnimation translateAnimation = qz3.w.f341253b;
        if (translateAnimation != null) {
            translateAnimation.cancel();
        }
        qz3.w.f341253b = null;
        TranslateAnimation translateAnimation2 = qz3.w.f341254c;
        if (translateAnimation2 != null) {
            translateAnimation2.cancel();
        }
        qz3.w.f341254c = null;
        SnsMethodCalculate.markEndTimeMs("releaseWindow", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveInteractionUtil");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        super.onPause();
        F3().getClass();
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        m2.j("MicroMsg.Improve.AutoPlayUtil", "onUIPause", null);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        u1.f161409a.h();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
        F3().getClass();
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        m2.j("MicroMsg.Improve.AutoPlayUtil", "onUIResume", null);
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        J3();
        oz3.b0.f323496a.a();
        u1.f161409a.c();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.wsfold.SnsWsFoldMainUIC");
    }
}
