package k04;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView;

/* loaded from: classes12.dex */
public class d0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ DynamicGridView f285442d;

    public d0(DynamicGridView dynamicGridView) {
        this.f285442d = dynamicGridView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$9");
        int i16 = DynamicGridView.f160271x0;
        SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        DynamicGridView dynamicGridView = this.f285442d;
        dynamicGridView.D = false;
        SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        DynamicGridView.g(dynamicGridView);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$9");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$9");
        int i16 = DynamicGridView.f160271x0;
        SnsMethodCalculate.markStartTimeMs("access$1602", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        DynamicGridView dynamicGridView = this.f285442d;
        dynamicGridView.D = true;
        SnsMethodCalculate.markEndTimeMs("access$1602", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView");
        DynamicGridView.g(dynamicGridView);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.previewimageview.DynamicGridView$9");
    }
}
