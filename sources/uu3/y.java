package uu3;

import android.view.View;
import com.google.android.flexbox.FlexboxLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o0 f376082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f376083e;

    public y(o0 o0Var, View view) {
        this.f376082d = o0Var;
        this.f376083e = view;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        FlexboxLayout flexboxLayoutJ;
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$10");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        o0 o0Var = this.f376082d;
        d3 d3VarC = o0Var.C();
        if (d3VarC != null && (flexboxLayoutJ = d3VarC.j()) != null) {
            if (flexboxLayoutJ.getChildCount() > 0) {
                com.tencent.mm.sdk.platformtools.m2.j(o0Var.j(), "on gridElementClick", null);
                View childAt = flexboxLayoutJ.getChildAt(0);
                int i16 = au3.x.f9363a;
                SnsMethodCalculate.markStartTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
                View view2 = this.f376083e;
                Object tag = view2 != null ? view2.getTag(R.id.ptl) : null;
                au3.x xVar = tag instanceof au3.x ? (au3.x) tag : null;
                SnsMethodCalculate.markEndTimeMs("tryGetIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
                SnsMethodCalculate.markStartTimeMs("setIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
                if (childAt != null) {
                    childAt.setTag(R.id.ptl, xVar);
                }
                SnsMethodCalculate.markEndTimeMs("setIAdLandingPageJumpAnimInfoFromView", "com.tencent.mm.plugin.sns.ad.timeline.clicker.actionbutton.IAdLandingPageJumpAnimInfo$Companion");
                if (childAt != null) {
                    childAt.setTag(R.id.mhg, Boolean.TRUE);
                    childAt.performClick();
                }
            } else {
                com.tencent.mm.sdk.platformtools.m2.e(o0Var.j(), "gridElementClick, empty gridElementContainer", null);
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/timeline/item/dynamicview/AbsDynamicComponent$processClickableViews$1$1$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.timeline.item.dynamicview.AbsDynamicComponent$processClickableViews$1$1$10");
    }
}
