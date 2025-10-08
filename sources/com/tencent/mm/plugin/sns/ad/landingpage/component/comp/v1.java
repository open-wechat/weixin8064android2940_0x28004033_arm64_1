package com.tencent.mm.plugin.sns.ad.landingpage.component.comp;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.sns.model.AdLandingPagesProxy;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes4.dex */
public final class v1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ g2 f153235d;

    public v1(g2 g2Var) {
        this.f153235d = g2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        h0Var.f292782d = view instanceof TextView ? (TextView) view : null;
        SnsMethodCalculate.markStartTimeMs("access$getMBulletCommentList$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        g2 g2Var = this.f153235d;
        List list = g2Var.f153093p0;
        SnsMethodCalculate.markEndTimeMs("access$getMBulletCommentList$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
        Object tag = view != null ? view.getTag() : null;
        Integer num = tag instanceof Integer ? (Integer) tag : null;
        int iIntValue = num != null ? num.intValue() : -1;
        if (list != null) {
            list.size();
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1970, 11);
        if (list == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1");
            return;
        }
        if (iIntValue >= 0 && iIntValue < list.size()) {
            kotlin.jvm.internal.h0 h0Var2 = new kotlin.jvm.internal.h0();
            h0Var2.f292782d = list.get(iIntValue);
            StringBuilder sb6 = new StringBuilder("onCommentClick, feedId=");
            SnsMethodCalculate.markStartTimeMs("access$getMFinderFeedId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            long j16 = g2Var.V;
            SnsMethodCalculate.markEndTimeMs("access$getMFinderFeedId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
            sb6.append(j16);
            sb6.append(", clickComment=");
            sb6.append((String) h0Var2.f292782d);
            com.tencent.mm.sdk.platformtools.m2.j("AdLandingHalfEggCardComponent", sb6.toString(), null);
            g2.O(g2Var, (TextView) h0Var.f292782d, false);
            CharSequence charSequence = (CharSequence) h0Var2.f292782d;
            if (charSequence == null || charSequence.length() == 0) {
                ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1");
                return;
            } else {
                AdLandingPagesProxy adLandingPagesProxy = AdLandingPagesProxy.getInstance();
                SnsMethodCalculate.markStartTimeMs("access$getMFinderFeedId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
                long j17 = g2Var.V;
                SnsMethodCalculate.markEndTimeMs("access$getMFinderFeedId$p", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent");
                adLandingPagesProxy.postBulletComment(j17, (String) h0Var2.f292782d, new u1(g2Var, h0Var2, h0Var));
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/landingpage/component/comp/AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.landingpage.component.comp.AdLandingHalfEggCardComponent$mOnBulletCommentClickListener$1");
    }
}
