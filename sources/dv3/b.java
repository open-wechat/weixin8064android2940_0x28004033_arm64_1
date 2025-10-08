package dv3;

import android.animation.Animator;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class b implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f216494d;

    public b(t tVar) {
        this.f216494d = tVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAdBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        t tVar = this.f216494d;
        FrameLayout frameLayoutI = tVar.I();
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAdBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        if (frameLayoutI != null) {
            frameLayoutI.setAlpha(1.0f);
        }
        ImageView imageViewZ = t.z(tVar);
        if (imageViewZ != null) {
            imageViewZ.setAlpha(1.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markStartTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) tVar.E).getValue();
        SnsMethodCalculate.markEndTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        if (viewGroup != null) {
            viewGroup.setTranslationX(0.0f);
        }
        ImageView imageViewZ2 = t.z(tVar);
        if (imageViewZ2 != null) {
            imageViewZ2.setTranslationX(0.0f);
        }
        m2.j(tVar.j(), "doProductBarAnim, onAnimationEnd", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getMSnsAdBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        t tVar = this.f216494d;
        FrameLayout frameLayoutI = tVar.I();
        SnsMethodCalculate.markEndTimeMs("access$getMSnsAdBarContainer", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        if (frameLayoutI != null) {
            frameLayoutI.setAlpha(0.0f);
        }
        ImageView imageViewZ = t.z(tVar);
        if (imageViewZ != null) {
            imageViewZ.setAlpha(0.0f);
        }
        SnsMethodCalculate.markStartTimeMs("access$getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markStartTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        ViewGroup viewGroup = (ViewGroup) ((oh5.n) tVar.E).getValue();
        SnsMethodCalculate.markEndTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        SnsMethodCalculate.markEndTimeMs("access$getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        if (viewGroup != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMAnimOffset$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            float f16 = tVar.K;
            SnsMethodCalculate.markEndTimeMs("access$getMAnimOffset$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            viewGroup.setTranslationX(f16);
        }
        ImageView imageViewZ2 = t.z(tVar);
        if (imageViewZ2 != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMAnimOffset$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            float f17 = tVar.K;
            SnsMethodCalculate.markEndTimeMs("access$getMAnimOffset$p", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            imageViewZ2.setTranslationX(f17);
        }
        m2.j(tVar.j(), "doProductBarAnim, onAnimationStart", null);
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$doProductBarAnim$1");
    }
}
