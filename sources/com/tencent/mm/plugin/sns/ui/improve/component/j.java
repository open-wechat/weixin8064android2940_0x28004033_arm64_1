package com.tencent.mm.plugin.sns.ui.improve.component;

import android.graphics.Rect;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.e8;
import com.tencent.mm.plugin.sns.ui.improve.component.data.ImproveDataUIC;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLayoutManager;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveOverScrollView;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveRecyclerView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public class j extends UIComponent {
    public static final a Companion = new a(null);
    private static final String TAG = "MicroMsg.Improve.BaseUIC";
    private final oh5.g actionBarHeight$delegate;
    private final oh5.g dispatcher$delegate;
    private boolean isActive;
    private final oh5.g layoutManager$delegate;
    private final androidx.lifecycle.y lifecycleOwner;
    private final oh5.g navigationBarHeight$delegate;
    private final oh5.g overScrollView$delegate;
    private final oh5.g recycleView$delegate;
    private final oh5.g screenHeight$delegate;
    private final oh5.g statusBarHeight$delegate;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.lifecycleOwner = activity;
        this.screenHeight$delegate = oh5.h.a(new h(this));
        this.navigationBarHeight$delegate = oh5.h.a(new e(this));
        this.statusBarHeight$delegate = oh5.h.a(new i(this));
        this.actionBarHeight$delegate = oh5.h.a(new b(this));
        this.recycleView$delegate = oh5.h.a(new g(this));
        this.layoutManager$delegate = oh5.h.a(new d(this));
        this.dispatcher$delegate = oh5.h.a(new c(activity));
        this.overScrollView$delegate = oh5.h.a(new f(this));
    }

    public static /* synthetic */ Object onScrollStateChanged$suspendImpl(j jVar, RecyclerView recyclerView, o1 o1Var, int i16, Continuation<? super oh5.f0> continuation) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged$suspendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged$suspendImpl", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return f0Var;
    }

    public final int getActionBarHeight() {
        SnsMethodCalculate.markStartTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        int iIntValue = ((Number) this.actionBarHeight$delegate.getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getActionBarHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return iIntValue;
    }

    public final yk5.d getDispatcher() {
        SnsMethodCalculate.markStartTimeMs("getDispatcher", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        yk5.d dVar = (yk5.d) this.dispatcher$delegate.getValue();
        SnsMethodCalculate.markEndTimeMs("getDispatcher", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return dVar;
    }

    public final ImproveLayoutManager getLayoutManager() {
        SnsMethodCalculate.markStartTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        ImproveLayoutManager improveLayoutManager = (ImproveLayoutManager) this.layoutManager$delegate.getValue();
        SnsMethodCalculate.markEndTimeMs("getLayoutManager", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return improveLayoutManager;
    }

    public final androidx.lifecycle.y getLifecycleOwner() {
        SnsMethodCalculate.markStartTimeMs("getLifecycleOwner", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        androidx.lifecycle.y yVar = this.lifecycleOwner;
        SnsMethodCalculate.markEndTimeMs("getLifecycleOwner", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return yVar;
    }

    public final int getNavigationBarHeight() {
        SnsMethodCalculate.markStartTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        int iIntValue = ((Number) this.navigationBarHeight$delegate.getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getNavigationBarHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return iIntValue;
    }

    public final ImproveOverScrollView getOverScrollView() {
        SnsMethodCalculate.markStartTimeMs("getOverScrollView", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        Object value = this.overScrollView$delegate.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImproveOverScrollView improveOverScrollView = (ImproveOverScrollView) value;
        SnsMethodCalculate.markEndTimeMs("getOverScrollView", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return improveOverScrollView;
    }

    public final ImproveRecyclerView getRecycleView() {
        SnsMethodCalculate.markStartTimeMs("getRecycleView", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        Object value = this.recycleView$delegate.getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        ImproveRecyclerView improveRecyclerView = (ImproveRecyclerView) value;
        SnsMethodCalculate.markEndTimeMs("getRecycleView", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return improveRecyclerView;
    }

    public final int getScreenHeight() {
        SnsMethodCalculate.markStartTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        int iIntValue = ((Number) this.screenHeight$delegate.getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getScreenHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return iIntValue;
    }

    public final int getStatusBarHeight() {
        SnsMethodCalculate.markStartTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        int iIntValue = ((Number) this.statusBarHeight$delegate.getValue()).intValue();
        SnsMethodCalculate.markEndTimeMs("getStatusBarHeight", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return iIntValue;
    }

    public final o1 getVisibleItemView() {
        pz3.a aVar;
        SnsMethodCalculate.markStartTimeMs("getVisibleItemView", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        int iW = getLayoutManager().w();
        int iY = getLayoutManager().y();
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        ArrayList arrayList = ((ImproveDataUIC) d05.z.f207384a.a(activity).a(ImproveDataUIC.class)).F3().f143239o;
        ArrayList arrayList2 = new ArrayList();
        int iMax = Integer.max(iW, 1);
        if (iMax <= iY) {
            while (true) {
                int i16 = iMax - 1;
                if (i16 < arrayList.size()) {
                    View viewFindViewByPosition = getLayoutManager().findViewByPosition(iMax);
                    if (viewFindViewByPosition != null) {
                        int[] iArr = new int[2];
                        viewFindViewByPosition.getLocationOnScreen(iArr);
                        if (iArr[1] <= getScreenHeight() - getNavigationBarHeight() && (aVar = (pz3.a) ph5.n0.Y(arrayList, i16)) != null) {
                            int i17 = iArr[0];
                            arrayList2.add(new g0(iMax, aVar, viewFindViewByPosition, new Rect(i17, iArr[1], viewFindViewByPosition.getWidth() + i17, iArr[1] + viewFindViewByPosition.getHeight())));
                        }
                    }
                    if (iMax == iY) {
                        break;
                    }
                    iMax++;
                } else {
                    break;
                }
            }
        }
        m2.j(TAG, "getVisibleHolder range:[" + iW + ' ' + iY + "],snapshot size:" + arrayList2.size(), null);
        o1 o1Var = new o1(iW, iY, arrayList2);
        SnsMethodCalculate.markEndTimeMs("getVisibleItemView", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return o1Var;
    }

    public final boolean isActive() {
        SnsMethodCalculate.markStartTimeMs("isActive", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        boolean z16 = this.isActive;
        SnsMethodCalculate.markEndTimeMs("isActive", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return z16;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        super.onPause();
        this.isActive = false;
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        this.isActive = true;
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
    }

    public Object onScrollStateChanged(RecyclerView recyclerView, o1 o1Var, int i16, Continuation<? super oh5.f0> continuation) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        Object objOnScrollStateChanged$suspendImpl = onScrollStateChanged$suspendImpl(this, recyclerView, o1Var, i16, continuation);
        SnsMethodCalculate.markEndTimeMs("onScrollStateChanged", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return objOnScrollStateChanged$suspendImpl;
    }

    public void onScrollStateChangedInMain(RecyclerView recyclerView, o1 struct, int i16) {
        SnsMethodCalculate.markStartTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(struct, "struct");
        SnsMethodCalculate.markEndTimeMs("onScrollStateChangedInMain", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
    }

    public void onScrolled(RecyclerView recyclerView, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        SnsMethodCalculate.markEndTimeMs("onScrolled", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
    }

    public final boolean resumePage() {
        SnsMethodCalculate.markStartTimeMs("resumePage", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        boolean z16 = getIntent().getBooleanExtra("sns_resume_state", true) && l4.cb().c();
        m2.j(TAG, "resumePage:" + z16, null);
        if (z16) {
            d6 d6VarJc = l4.Jc();
            e8 e8VarCb = l4.cb();
            e8VarCb.getClass();
            SnsMethodCalculate.markStartTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            long j16 = e8VarCb.f158464i;
            SnsMethodCalculate.markEndTimeMs("getTimeLastId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            d6VarJc.u(j16, -1);
            d6 d6VarJc2 = l4.Jc();
            e8 e8VarCb2 = l4.cb();
            e8VarCb2.getClass();
            SnsMethodCalculate.markStartTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            long j17 = e8VarCb2.f158465j;
            SnsMethodCalculate.markEndTimeMs("getTimeFirstId", "com.tencent.mm.plugin.sns.ui.ResumeSnsControl");
            d6VarJc2.t(j17);
        }
        SnsMethodCalculate.markEndTimeMs("resumePage", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        return z16;
    }

    public final void setActive(boolean z16) {
        SnsMethodCalculate.markStartTimeMs("setActive", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
        this.isActive = z16;
        SnsMethodCalculate.markEndTimeMs("setActive", "com.tencent.mm.plugin.sns.ui.improve.component.BaseSnsTimelineUIC");
    }
}
