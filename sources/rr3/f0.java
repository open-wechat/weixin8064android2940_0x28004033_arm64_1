package rr3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class f0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RandomPickCardView f348777d;

    public f0(RandomPickCardView randomPickCardView) {
        this.f348777d = randomPickCardView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$mOnClickListener$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (view == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$mOnClickListener$1");
            return;
        }
        Object tag = view.getTag();
        c0 c0Var = tag instanceof c0 ? (c0) tag : null;
        RandomPickCardView randomPickCardView = this.f348777d;
        if (c0Var == null) {
            m2.e(randomPickCardView.getTAG(), "onClick, vh=null", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$mOnClickListener$1");
            return;
        }
        if (!randomPickCardView.isEnabled()) {
            m2.e(randomPickCardView.getTAG(), "onClick, !isEnabled", null);
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$mOnClickListener$1");
            return;
        }
        s sVarH = c0Var.h();
        if (sVarH != null) {
            int i16 = RandomPickCardView.f152963p;
            SnsMethodCalculate.markStartTimeMs("access$getMOnItemClickListener$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView");
            d0 d0Var = randomPickCardView.f152972o;
            SnsMethodCalculate.markEndTimeMs("access$getMOnItemClickListener$p", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView");
            if (d0Var != null) {
                d0Var.a(view, sVarH, c0Var.i());
            }
        } else {
            m2.e(randomPickCardView.getTAG(), "onClick, itemData=null", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ad/helper/randompickcard/RandomPickCardView$mOnClickListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ad.helper.randompickcard.RandomPickCardView$mOnClickListener$1");
    }
}
