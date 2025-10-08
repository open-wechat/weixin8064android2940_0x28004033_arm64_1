package com.tencent.mm.plugin.sns.ui.improve.component;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.plugin.sns.ui.improve.view.ImproveLayoutManager;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class h1 implements ViewTreeObserver.OnGlobalLayoutListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImproveMainUIC f159025d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f159026e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f159027f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f159028g;

    public h1(ImproveMainUIC improveMainUIC, int i16, int i17, kotlin.jvm.internal.f0 f0Var) {
        this.f159025d = improveMainUIC;
        this.f159026e = i16;
        this.f159027f = i17;
        this.f159028g = f0Var;
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        View view;
        SnsMethodCalculate.markStartTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$restoreRecyclerViewPosition$1");
        ImproveMainUIC improveMainUIC = this.f159025d;
        ImproveLayoutManager layoutManager = improveMainUIC.getLayoutManager();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        int i16 = this.f159027f;
        arrayList.add(Integer.valueOf(i16));
        int i17 = this.f159026e;
        arrayList.add(Integer.valueOf(i17));
        Collections.reverse(arrayList);
        ie0.a.d(layoutManager, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$restoreRecyclerViewPosition$1", "onGlobalLayout", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        int top = 0;
        layoutManager.P(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue());
        ie0.a.f(layoutManager, "com/tencent/mm/plugin/sns/ui/improve/component/ImproveMainUIC$restoreRecyclerViewPosition$1", "onGlobalLayout", "()V", "Undefined", "scrollToPositionWithOffset", "(II)V");
        int iW = improveMainUIC.getLayoutManager().w();
        h3 h3VarO0 = improveMainUIC.getRecycleView().o0(i17);
        if (h3VarO0 != null && (view = h3VarO0.itemView) != null) {
            top = view.getTop();
        }
        StringBuilder sb6 = new StringBuilder("resume recyclerView position:");
        sb6.append(i17);
        sb6.append(" offset:");
        sb6.append(i16);
        sb6.append(" nowPos:");
        sb6.append(iW);
        sb6.append(" nowOffset:");
        sb6.append(top);
        sb6.append(" index:");
        kotlin.jvm.internal.f0 f0Var = this.f159028g;
        int i18 = f0Var.f292775d;
        f0Var.f292775d = i18 + 1;
        sb6.append(i18);
        m2.j("MicroMsg.Improve.MainUIC", sb6.toString(), null);
        if ((iW == i17 && top == i16) || f0Var.f292775d >= 10) {
            improveMainUIC.getRecycleView().getViewTreeObserver().removeOnGlobalLayoutListener(this);
            if (!x8.U0(improveMainUIC.getContext())) {
                SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$restoreRecyclerViewPosition$1");
                return;
            }
            ah0.v.T(200L, new g1(improveMainUIC));
        }
        SnsMethodCalculate.markEndTimeMs("onGlobalLayout", "com.tencent.mm.plugin.sns.ui.improve.component.ImproveMainUIC$restoreRecyclerViewPosition$1");
    }
}
