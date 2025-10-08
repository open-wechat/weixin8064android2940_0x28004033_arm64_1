package com.tencent.mm.plugin.sns.ui.improve.component;

import android.app.Activity;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.e8;
import com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.component.header.ImproveHeaderUIC;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveEmptyView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLayoutManager;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLoadingMoreView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.e3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.Metadata;
import kotlinx.coroutines.q2;
import tw4.u7;
import wq4.mv5;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\bB\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007\u00a8\u0006\t"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC;", "Lcom/tencent/mm/plugin/sns/ui/improve/component/j;", "Lcom/tencent/mm/plugin/sns/ui/improve/component/x1;", "Lcom/tencent/mm/modelbase/u0;", "Landroidx/appcompat/app/AppCompatActivity;", EnvConsts.ACTIVITY_MANAGER_SRVNAME, "<init>", "(Landroidx/appcompat/app/AppCompatActivity;)V", "com/tencent/mm/plugin/sns/ui/improve/component/i0", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class ImproveMainUIC extends j implements x1, com.tencent.mm.modelbase.u0 {

    /* renamed from: t */
    public static final i0 f158905t = new i0(null);

    /* renamed from: d */
    public final oh5.g f158906d;

    /* renamed from: e */
    public final oh5.g f158907e;

    /* renamed from: f */
    public final oh5.g f158908f;

    /* renamed from: g */
    public final oh5.g f158909g;

    /* renamed from: h */
    public int f158910h;

    /* renamed from: i */
    public q2 f158911i;

    /* renamed from: m */
    public q2 f158912m;

    /* renamed from: n */
    public h0 f158913n;

    /* renamed from: o */
    public final oh5.g f158914o;

    /* renamed from: p */
    public final oh5.g f158915p;

    /* renamed from: q */
    public final ImproveHeaderUIC f158916q;

    /* renamed from: r */
    public int f158917r;

    /* renamed from: s */
    public r3 f158918s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImproveMainUIC(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f158906d = oh5.h.a(new s0(activity));
        this.f158907e = oh5.h.a(new m0(activity));
        this.f158908f = oh5.h.a(new j0(this));
        this.f158909g = oh5.h.a(new l0(activity));
        this.f158910h = -1;
        this.f158913n = h0.f159022d;
        this.f158914o = oh5.h.a(new n0(this));
        this.f158915p = oh5.h.a(new t0(this));
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(ImproveHeaderUIC.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        this.f158916q = (ImproveHeaderUIC) c1VarA;
        this.f158917r = -1;
    }

    public static final l B3(ImproveMainUIC improveMainUIC) {
        SnsMethodCalculate.markStartTimeMs("access$getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        improveMainUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        l lVar = (l) improveMainUIC.f158907e.getValue();
        SnsMethodCalculate.markEndTimeMs("getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markEndTimeMs("access$getAvoidLeakUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return lVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0026  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x010a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object C3(com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC r18, kotlin.coroutines.Continuation r19) {
        /*
            Method dump skipped, instructions count: 283
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC.C3(com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object D3(com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC r13, kotlin.coroutines.Continuation r14) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC.D3(com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void E3(ImproveMainUIC improveMainUIC, RecyclerView recyclerView, int i16) {
        SnsMethodCalculate.markStartTimeMs("access$onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        improveMainUIC.getClass();
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        m2.j("MicroMsg.Improve.MainUIC", "onScrollStateChanged newState:" + i16, null);
        if (improveMainUIC.P3()) {
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        } else {
            AppCompatActivity activity = improveMainUIC.getActivity();
            kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
            SnsMethodCalculate.markStartTimeMs("getUIComponents", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
            HashSet<UIComponent> uiComponents = ((ImproveSnsTimelineUI) activity).getUiComponents();
            SnsMethodCalculate.markEndTimeMs("getUIComponents", "com.tencent.mm.plugin.sns.ui.improve.ImproveSnsTimelineUI");
            o1 visibleItemView = improveMainUIC.getVisibleItemView();
            for (UIComponent uIComponent : uiComponents) {
                if (uIComponent instanceof j) {
                    ((j) uIComponent).onScrollStateChangedInMain(recyclerView, visibleItemView, i16);
                }
            }
            d05.e.launch$default(improveMainUIC, improveMainUIC.getDispatcher(), null, new d1(uiComponents, recyclerView, visibleItemView, i16, null), 2, null);
            SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        }
        SnsMethodCalculate.markEndTimeMs("access$onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.x1
    public void C1(pb3.o0 pendingData) {
        Object next;
        SnsMethodCalculate.markStartTimeMs("afterUpdate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        Iterator it = pendingData.f326468c.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            pb3.b bVar = (pb3.b) next;
            if (bVar.f326391a == pb3.c.f326400d && bVar.f326392b == 0 && bVar.f326393c > 0) {
                break;
            }
        }
        pb3.b bVar2 = (pb3.b) next;
        StringBuilder sb6 = new StringBuilder("afterUpdate mode:");
        sb6.append(this.f158913n);
        sb6.append(" job:");
        q2 q2Var = this.f158912m;
        sb6.append(q2Var != null ? Boolean.valueOf(q2Var.a()) : null);
        sb6.append(" insertTopList:");
        sb6.append(bVar2 != null ? Integer.valueOf(bVar2.f326393c) : null);
        sb6.append(" falut:");
        sb6.append(L3().E3());
        m2.j("MicroMsg.Improve.MainUIC", sb6.toString(), null);
        if (this.f158913n == h0.f159023e && bVar2 != null) {
            ImproveRecyclerView recycleView = getRecycleView();
            int i16 = bVar2.f326393c + 1;
            int i17 = this.f158917r;
            recycleView.getClass();
            SnsMethodCalculate.markStartTimeMs("forceScrollToPosition", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView");
            recycleView.e1();
            recycleView.q0(0, 0);
            recycleView.f1(i16, i17, 0);
            SnsMethodCalculate.markEndTimeMs("forceScrollToPosition", "com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView");
            if (!L3().E3()) {
                getRecycleView().post(new k0(this));
            }
        }
        SnsMethodCalculate.markEndTimeMs("afterUpdate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    public final void F3(int i16) {
        SnsMethodCalculate.markStartTimeMs("changeFooterContent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        switch (i16) {
            case 2147483645:
                if (M3().getParent() == null) {
                    I3().K(M3(), 2147483645, false);
                }
                M3().setVisibility(0);
                K3().setVisibility(4);
                break;
            case 2147483646:
                if (K3().getVisibility() != 0) {
                    K3().setVisibility(0);
                    M3().setVisibility(8);
                    break;
                }
                break;
        }
        SnsMethodCalculate.markEndTimeMs("changeFooterContent", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x001a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void G3() {
        /*
            r9 = this;
            java.lang.String r0 = "checkLoadFront"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            kotlinx.coroutines.q2 r2 = r9.f158912m
            if (r2 == 0) goto L1a
            r3 = 0
            if (r2 == 0) goto L18
            kotlinx.coroutines.b3 r2 = (kotlinx.coroutines.b3) r2
            boolean r2 = r2.Q()
            r4 = 1
            if (r2 != r4) goto L18
            r3 = r4
        L18:
            if (r3 == 0) goto L2e
        L1a:
            kotlinx.coroutines.o0 r2 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r4 = kotlinx.coroutines.internal.b0.f293133a
            r5 = 0
            com.tencent.mm.plugin.sns.ui.improve.component.r0 r6 = new com.tencent.mm.plugin.sns.ui.improve.component.r0
            r2 = 0
            r6.<init>(r9, r2)
            r7 = 2
            r8 = 0
            r3 = r9
            kotlinx.coroutines.q2 r2 = d05.e.launch$default(r3, r4, r5, r6, r7, r8)
            r9.f158912m = r2
        L2e:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC.G3():void");
    }

    public final y1 I3() {
        SnsMethodCalculate.markStartTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        y1 y1Var = (y1) ((oh5.n) this.f158908f).getValue();
        SnsMethodCalculate.markEndTimeMs("getAdapter", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return y1Var;
    }

    public final qz3.d J3() {
        SnsMethodCalculate.markStartTimeMs("getAutoPlayManager", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        qz3.d dVar = (qz3.d) ((oh5.n) this.f158909g).getValue();
        SnsMethodCalculate.markEndTimeMs("getAutoPlayManager", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return dVar;
    }

    public final ImproveLoadingMoreView K3() {
        SnsMethodCalculate.markStartTimeMs("getBottomLoadingView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        ImproveLoadingMoreView improveLoadingMoreView = (ImproveLoadingMoreView) ((oh5.n) this.f158914o).getValue();
        SnsMethodCalculate.markEndTimeMs("getBottomLoadingView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return improveLoadingMoreView;
    }

    public final ImproveDataUIC L3() {
        SnsMethodCalculate.markStartTimeMs("getDataUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        ImproveDataUIC improveDataUIC = (ImproveDataUIC) this.f158906d.getValue();
        SnsMethodCalculate.markEndTimeMs("getDataUIC", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return improveDataUIC;
    }

    public final ImproveEmptyView M3() {
        SnsMethodCalculate.markStartTimeMs("getEmptyView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        ImproveEmptyView improveEmptyView = (ImproveEmptyView) ((oh5.n) this.f158915p).getValue();
        SnsMethodCalculate.markEndTimeMs("getEmptyView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return improveEmptyView;
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x0022  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object N3(androidx.recyclerview.widget.RecyclerView r18, com.tencent.mm.plugin.sns.ui.improve.component.o1 r19, int r20, kotlin.coroutines.Continuation r21) {
        /*
            Method dump skipped, instructions count: 398
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC.N3(androidx.recyclerview.widget.RecyclerView, com.tencent.mm.plugin.sns.ui.improve.component.o1, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean O3() {
        SnsMethodCalculate.markStartTimeMs("isUnreadMode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        boolean z16 = this.f158913n == h0.f159023e;
        SnsMethodCalculate.markEndTimeMs("isUnreadMode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return z16;
    }

    public final boolean P3() {
        SnsMethodCalculate.markStartTimeMs("pageInvalid", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        boolean z16 = getActivity().isDestroyed() || getActivity().isFinishing();
        SnsMethodCalculate.markEndTimeMs("pageInvalid", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        return z16;
    }

    public final void Q3() {
        SnsMethodCalculate.markStartTimeMs("showEndLineView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        ((rd5.t0) rd5.t0.f344539d).B(new j1(this));
        SnsMethodCalculate.markEndTimeMs("showEndLineView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    public final void R3(h0 mode, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("switchReadMode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        kotlin.jvm.internal.o.g(mode, "mode");
        m2.o("MicroMsg.Improve.MainUIC", "switchReadMode cur:" + this.f158913n + " target:" + mode, new Object[0]);
        this.f158913n = mode;
        boolean z17 = mode == h0.f159023e;
        if (!z17) {
            y1 y1VarI3 = I3();
            y1VarI3.getClass();
            SnsMethodCalculate.markStartTimeMs("setOnUpdateCallback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
            y1VarI3.I = null;
            SnsMethodCalculate.markEndTimeMs("setOnUpdateCallback", "com.tencent.mm.plugin.sns.ui.improve.component.SnsRecyclerAdapter");
        }
        getRecycleView().setNestedScrollingEnabled(!z17);
        ImproveHeaderUIC improveHeaderUIC = this.f158916q;
        if (z17) {
            improveHeaderUIC.showUnreadHeader();
        } else {
            improveHeaderUIC.showNormalHeader();
        }
        if (z17 && z16) {
            getRecycleView().a1(0, 100, null);
        }
        SnsMethodCalculate.markEndTimeMs("switchReadMode", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.x1
    public void j2(pb3.o0 pendingData) {
        View view;
        SnsMethodCalculate.markStartTimeMs("beforeUpdate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        kotlin.jvm.internal.o.g(pendingData, "pendingData");
        h3 h3VarO0 = getRecycleView().o0(1);
        this.f158917r = (h3VarO0 == null || (view = h3VarO0.itemView) == null) ? 0 : view.getTop();
        SnsMethodCalculate.markEndTimeMs("beforeUpdate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        m2.j("MicroMsg.Improve.MainUIC", "onCreate " + hashCode(), null);
        SnsMethodCalculate.markStartTimeMs("setupRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        getRecycleView().setAdapter(I3());
        getRecycleView().setLayoutManager(new ImproveLayoutManager(getContext()));
        getRecycleView().setItemAnimator(null);
        this.f158916q.addHeader(I3());
        getRecycleView().f(new i1(this));
        I3().K(K3(), 2147483646, true);
        if (resumePage()) {
            e8 e8VarCb = l4.cb();
            e8VarCb.getClass();
            SnsMethodCalculate.markStartTimeMs("getMode", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            h0 h0Var = e8VarCb.f158467l;
            SnsMethodCalculate.markEndTimeMs("getMode", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            if (h0Var == null) {
                h0Var = h0.f159022d;
            }
            this.f158913n = h0Var;
            if (!L3().E3()) {
                this.f158913n = h0.f159022d;
            }
        }
        R3(this.f158913n, false);
        ((uz.e) ((vz.e) bv4.n0.c(vz.e.class))).aa(getRecycleView(), getActivity().getClass().getName());
        SnsMethodCalculate.markEndTimeMs("setupRecyclerView", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markStartTimeMs("handleToolBarDoubleClick", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        ((MMActivity) activity).setTitleBarDoubleClickListener(new b1(this));
        SnsMethodCalculate.markEndTimeMs("handleToolBarDoubleClick", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        SnsMethodCalculate.markStartTimeMs("restorePositionInfo", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        mt3.u1.b(26, 1, resumePage() ? 1 : 2);
        if (resumePage()) {
            SnsMethodCalculate.markStartTimeMs("restoreRecyclerViewPosition", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            e8 e8VarCb2 = l4.cb();
            e8VarCb2.getClass();
            SnsMethodCalculate.markStartTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            int i16 = e8VarCb2.f158462g;
            SnsMethodCalculate.markEndTimeMs("getPosition", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            e8 e8VarCb3 = l4.cb();
            e8VarCb3.getClass();
            SnsMethodCalculate.markStartTimeMs("getTopY", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            int i17 = e8VarCb3.f158463h;
            SnsMethodCalculate.markEndTimeMs("getTopY", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            ImproveLayoutManager layoutManager = getLayoutManager();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Collections.reverse(arrayList);
            ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC", "restoreRecyclerViewPosition", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            layoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
            ie0.a.f(layoutManager, "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC", "restoreRecyclerViewPosition", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
            getRecycleView().getViewTreeObserver().addOnGlobalLayoutListener(new h1(this, i16, i17, new kotlin.jvm.internal.f0()));
            SnsMethodCalculate.markEndTimeMs("restoreRecyclerViewPosition", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        }
        SnsMethodCalculate.markEndTimeMs("restorePositionInfo", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        rg0.j1.n().f345592b.a(218, this);
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        View view;
        View view2;
        SnsMethodCalculate.markStartTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        m2.j("MicroMsg.Improve.MainUIC", "onDestroy " + hashCode(), null);
        qz3.d dVarJ3 = J3();
        dVarJ3.getClass();
        SnsMethodCalculate.markStartTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        m2.j("MicroMsg.Improve.AutoPlayUtil", "onUIDestroy", null);
        dVarJ3.b().c();
        SnsMethodCalculate.markEndTimeMs("onUIDestroy", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        SnsMethodCalculate.markStartTimeMs("savePositionInfo", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        int iW = getLayoutManager().w();
        h3 h3VarO0 = getRecycleView().o0(iW);
        int top = (h3VarO0 == null || (view2 = h3VarO0.itemView) == null) ? 0 : view2.getTop();
        m2.j("MicroMsg.Improve.MainUIC", "save recyclerView position:" + iW + " offset:" + top + " height:" + ((h3VarO0 == null || (view = h3VarO0.itemView) == null) ? null : Integer.valueOf(view.getHeight())), null);
        e8 e8VarCb = l4.cb();
        h0 h0Var = this.f158913n;
        e8VarCb.getClass();
        SnsMethodCalculate.markStartTimeMs("setMode", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        e8VarCb.f158467l = h0Var;
        SnsMethodCalculate.markEndTimeMs("setMode", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        e8 e8VarCb2 = l4.cb();
        e8VarCb2.getClass();
        SnsMethodCalculate.markStartTimeMs("pausePositionEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        boolean z16 = x8.f182599a;
        e8VarCb2.f158456a = SystemClock.elapsedRealtime();
        e8VarCb2.f158462g = iW;
        e8VarCb2.f158463h = top;
        SnsMethodCalculate.markEndTimeMs("pausePositionEvent", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
        SnsMethodCalculate.markEndTimeMs("savePositionInfo", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        rg0.j1.n().f345592b.s(218, this);
        SnsMethodCalculate.markStartTimeMs("reset", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        StringBuilder sb6 = new StringBuilder("reset >> ");
        SnsInfo snsInfo = az3.c.f10472b;
        sb6.append(snsInfo != null ? snsInfo.getLocalid() : null);
        m2.j("MicroMsg.ImproveSnsSecurityPassFooterHelper", sb6.toString(), null);
        az3.c.f10472b = null;
        az3.c.f10473c = null;
        az3.c.f10474d = false;
        SnsMethodCalculate.markEndTimeMs("reset", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        e3 e3Var = e3.f161263a;
        SnsMethodCalculate.markStartTimeMs("reportCommentTimelineSession", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        StringBuilder sb7 = new StringBuilder("reportCommentTimelineSession >> ");
        sb7.append(e3.f161266d);
        sb7.append(", ");
        HashMap map = e3.f161265c;
        sb7.append(map.size());
        vc5.g.c("MicroMsg.SnsSessionCmtReportManager", sb7.toString());
        String strSa = ((by1.g) ((iw1.f0) bv4.n0.c(iw1.f0.class))).sa();
        kotlin.jvm.internal.o.f(strSa, "requestSessionId(...)");
        e3Var.d(1, strSa, map);
        map.clear();
        SnsMethodCalculate.markEndTimeMs("reportCommentTimelineSession", "com.tencent.mm.plugin.sns.ui.widget.SnsSessionCmtReportManager");
        SnsMethodCalculate.markEndTimeMs("onDestroy", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        super.onPause();
        J3().getClass();
        SnsMethodCalculate.markStartTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        m2.j("MicroMsg.Improve.AutoPlayUtil", "onUIPause", null);
        SnsMethodCalculate.markEndTimeMs("onUIPause", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.h();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        super.onResume();
        J3().getClass();
        SnsMethodCalculate.markStartTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        m2.j("MicroMsg.Improve.AutoPlayUtil", "onUIResume", null);
        SnsMethodCalculate.markEndTimeMs("onUIResume", "com.tencent.mm.plugin.sns.ui.improve.util.ImproveAutoPlayManager");
        ImproveRecyclerView recycleView = getRecycleView();
        g4.p0.a(recycleView, new c1(recycleView, this));
        getRecycleView().requestLayout();
        az3.c cVar = az3.c.f10471a;
        Activity context = getContext();
        SnsMethodCalculate.markStartTimeMs("showRetryPostAlert$default", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        cVar.c(context, null);
        SnsMethodCalculate.markEndTimeMs("showRetryPostAlert$default", "com.tencent.mm.plugin.sns.ui.improve.component.footer.ImproveSnsSecurityPassFooterHelper");
        e3.f161263a.f(1);
        com.tencent.mm.plugin.sns.ui.widget.u1.f161409a.c();
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) throws Exception {
        String str2;
        SnsMethodCalculate.markStartTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        StringBuilder sb6 = new StringBuilder("onSceneEnd: errType=");
        sb6.append(i16);
        sb6.append(", errCode=");
        sb6.append(i17);
        sb6.append(", scene type:");
        sb6.append(n1Var != null ? Integer.valueOf(n1Var.getType()) : null);
        m2.j("MicroMsg.Improve.DataUIC", sb6.toString(), null);
        if (n1Var != null && n1Var.getType() == 218) {
            r3 r3Var = this.f158918s;
            if (!(r3Var != null && r3Var.isShowing())) {
                SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
                return;
            }
            SnsMethodCalculate.markStartTimeMs("hideOpDialog", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            StringBuilder sb7 = new StringBuilder("hideOpDialog: dialog null=");
            sb7.append(this.f158918s == null);
            m2.j("MicroMsg.Improve.MainUIC", sb7.toString(), null);
            r3 r3Var2 = this.f158918s;
            if (r3Var2 != null) {
                r3Var2.dismiss();
            }
            this.f158918s = null;
            SnsMethodCalculate.markEndTimeMs("hideOpDialog", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
            com.tencent.mm.plugin.sns.model.q2 q2Var = (com.tencent.mm.plugin.sns.model.q2) n1Var;
            int iO = q2Var.O();
            if (iO == 4 || iO == 6) {
                if (i16 == 0 && i17 == 0) {
                    u7.i(getActivity(), getActivity().getResources().getString(R.string.md7), R.raw.icons_filled_done);
                    SnsMethodCalculate.markStartTimeMs("getCommentUsername", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                    mv5 mv5Var = q2Var.f154829i;
                    if (mv5Var == null) {
                        SnsMethodCalculate.markEndTimeMs("getCommentUsername", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                        str2 = "";
                    } else {
                        String str3 = mv5Var.f405204d;
                        SnsMethodCalculate.markEndTimeMs("getCommentUsername", "com.tencent.mm.plugin.sns.model.NetSceneSnsObjectOp");
                        str2 = str3;
                    }
                    if (!x8.D0(str2, nt0.w1.s())) {
                        com.tencent.mm.plugin.sns.storage.q1 q1VarO0 = l4.Qb().O0(q2Var.P(), q2Var.M(), q2Var.O() == 6 ? 10 : 9);
                        if (q1VarO0 != null) {
                            q1VarO0.D0();
                            l4.Qb().update(q1VarO0.systemRowid, q1VarO0);
                        }
                    }
                } else {
                    u7.i(getActivity(), getActivity().getResources().getString(R.string.md6), R.raw.icons_outlined_error);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("onSceneEnd", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x001e  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009c  */
    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object onScrollStateChanged(androidx.recyclerview.widget.RecyclerView r15, com.tencent.mm.plugin.sns.ui.improve.component.o1 r16, int r17, kotlin.coroutines.Continuation r18) {
        /*
            r14 = this;
            r0 = r14
            r1 = r18
            java.lang.String r2 = "onScrollStateChanged"
            java.lang.String r3 = "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r3)
            boolean r4 = r1 instanceof com.tencent.mm.plugin.sns.ui.improve.component.e1
            if (r4 == 0) goto L1e
            r4 = r1
            com.tencent.mm.plugin.sns.ui.improve.component.e1 r4 = (com.tencent.mm.plugin.sns.ui.improve.component.e1) r4
            int r5 = r4.f159007g
            r6 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r5 & r6
            if (r7 == 0) goto L1e
            int r5 = r5 - r6
            r4.f159007g = r5
            goto L23
        L1e:
            com.tencent.mm.plugin.sns.ui.improve.component.e1 r4 = new com.tencent.mm.plugin.sns.ui.improve.component.e1
            r4.<init>(r14, r1)
        L23:
            java.lang.Object r1 = r4.f159005e
            uh5.a r5 = uh5.a.f373049d
            int r6 = r4.f159007g
            r7 = 1
            if (r6 == 0) goto L41
            if (r6 != r7) goto L36
            java.lang.Object r4 = r4.f159004d
            com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC r4 = (com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC) r4
            kotlin.ResultKt.throwOnFailure(r1)
            goto L8c
        L36:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r4 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r4)
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            throw r1
        L41:
            kotlin.ResultKt.throwOnFailure(r1)
            java.util.ArrayList r1 = r16.a()
            boolean r1 = r1.isEmpty()
            r1 = r1 ^ r7
            if (r1 == 0) goto L78
            hz3.e r1 = hz3.e.f265863a
            java.util.ArrayList r1 = r16.a()
            java.lang.Object r1 = ph5.n0.g0(r1)
            com.tencent.mm.plugin.sns.ui.improve.component.g0 r1 = (com.tencent.mm.plugin.sns.ui.improve.component.g0) r1
            pz3.a r1 = r1.a()
            nz3.p r1 = r1.k()
            java.lang.String r1 = r1.getUserName()
            if (r1 != 0) goto L6b
            java.lang.String r1 = ""
        L6b:
            java.lang.String r6 = "setLastSnsUsername"
            java.lang.String r8 = "com.tencent.mm.plugin.sns.ui.improve.finder.FinderTierManager"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r8)
            hz3.e.f265871i = r1
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r8)
        L78:
            r4.f159004d = r0
            r4.f159007g = r7
            r1 = r15
            r6 = r16
            r8 = r17
            java.lang.Object r1 = r14.N3(r15, r6, r8, r4)
            if (r1 != r5) goto L8b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r5
        L8b:
            r4 = r0
        L8c:
            kotlinx.coroutines.q2 r1 = r4.f158911i
            if (r1 == 0) goto L9c
            kotlinx.coroutines.b3 r1 = (kotlinx.coroutines.b3) r1
            boolean r1 = r1.Q()
            if (r1 != r7) goto L99
            goto L9a
        L99:
            r7 = 0
        L9a:
            if (r7 == 0) goto Lb0
        L9c:
            kotlinx.coroutines.o0 r1 = kotlinx.coroutines.p1.f293214a
            kotlinx.coroutines.f3 r9 = kotlinx.coroutines.internal.b0.f293133a
            r10 = 0
            com.tencent.mm.plugin.sns.ui.improve.component.f1 r11 = new com.tencent.mm.plugin.sns.ui.improve.component.f1
            r1 = 0
            r11.<init>(r4, r1)
            r12 = 2
            r13 = 0
            r8 = r4
            kotlinx.coroutines.q2 r1 = d05.e.launch$default(r8, r9, r10, r11, r12, r13)
            r4.f158911i = r1
        Lb0:
            r4.G3()
            oh5.f0 r1 = oh5.f0.f319900a
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r3)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC.onScrollStateChanged(androidx.recyclerview.widget.RecyclerView, com.tencent.mm.plugin.sns.ui.improve.component.o1, int, kotlin.coroutines.Continuation):java.lang.Object");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    public void onScrollStateChangedInMain(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        super.onScrollStateChangedInMain(recyclerView, struct, i16);
        J3().c(recyclerView, i16, struct.a());
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }

    @Override // com.tencent.mm.plugin.sns.ui.improve.component.j
    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        super.onScrolled(recyclerView, i16, i17);
        if (recyclerView.getScrollState() == 1) {
            G3();
        }
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC");
    }
}
