package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.tabs.TabLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderHomeTabFeedBackBubbleView;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes2.dex */
public final class cf extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pf f97517d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f97518e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderHomeTabFeedBackBubbleView f97519f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf(pf pfVar, int i16, FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView) {
        super(0);
        this.f97517d = pfVar;
        this.f97518e = i16;
        this.f97519f = finderHomeTabFeedBackBubbleView;
    }

    @Override // di5.a
    public Object invoke() {
        int dimensionPixelOffset;
        int i16;
        ea.i iVar;
        MMActivity activity = this.f97517d.f98556e.f105314g;
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.fl.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        com.tencent.mm.plugin.finder.viewmodel.component.fl flVar = (com.tencent.mm.plugin.finder.viewmodel.component.fl) c1VarA;
        int i17 = this.f97518e;
        com.tencent.mm.plugin.finder.viewmodel.component.pi piVarL3 = flVar.L3(i17);
        View view = (piVarL3 == null || (iVar = piVarL3.f127412a) == null) ? null : iVar.f219940f;
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationInWindow(iArr);
        }
        FinderHomeTabFeedBackBubbleView finderHomeTabFeedBackBubbleView = this.f97519f;
        int width = view != null ? view.getWidth() : finderHomeTabFeedBackBubbleView.getContext().getResources().getDimensionPixelOffset(R.dimen.f36535df);
        int i18 = iArr[0];
        if (i18 > 0) {
            dimensionPixelOffset = (i18 + (width / 2)) - (finderHomeTabFeedBackBubbleView.getWidth() / 2);
        } else {
            int tabCount = ((TabLayout) ((oh5.n) flVar.f126380w).getValue()).getTabCount();
            float f16 = (piVarL3 == null || tabCount <= 0) ? i17 != 1 ? i17 != 3 ? 0.6666667f : 0.33333334f : 0.5f : piVarL3.f127414c / tabCount;
            com.tencent.mm.ui.pg pgVarA = com.tencent.mm.ui.qg.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            System.nanoTime();
            boolean z16 = com.tencent.mm.ui.oj.y() || com.tencent.mm.ui.oj.Q() || com.tencent.mm.ui.oj.A();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            int i19 = pgVarA.f196354a;
            if (!z16 && i19 > (i16 = pgVarA.f196355b)) {
                i19 = i16;
            }
            dimensionPixelOffset = (int) ((i19 * f16) - finderHomeTabFeedBackBubbleView.getContext().getResources().getDimensionPixelOffset(R.dimen.f36506cn));
        }
        StringBuilder sb6 = new StringBuilder("[adjustFeedBackBubbleLayout] attachTabType=");
        sb6.append(i17);
        sb6.append(", width=");
        sb6.append(finderHomeTabFeedBackBubbleView.getWidth());
        sb6.append(" x_value=");
        sb6.append(iArr[0]);
        sb6.append(" targetTabViewWidth=");
        sb6.append(width);
        sb6.append(", startPadding=");
        sb6.append(dimensionPixelOffset);
        sb6.append(" targetTabView is null?=");
        sb6.append(view == null);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedFullMergedHeaderConvert", sb6.toString(), null);
        ViewGroup.LayoutParams layoutParams = finderHomeTabFeedBackBubbleView.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = ((int) finderHomeTabFeedBackBubbleView.getContext().getResources().getDimension(R.dimen.f36438ay)) + ((int) finderHomeTabFeedBackBubbleView.getContext().getResources().getDimension(R.dimen.f36459bj)) + com.tencent.mm.ui.nk.h(finderHomeTabFeedBackBubbleView.getContext());
            marginLayoutParams.leftMargin = dimensionPixelOffset;
        }
        finderHomeTabFeedBackBubbleView.requestLayout();
        return oh5.f0.f319900a;
    }
}
