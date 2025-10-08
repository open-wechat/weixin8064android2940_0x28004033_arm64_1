package dv3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.ViewGroup;
import android.view.animation.PathInterpolator;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.coroutines.Continuation;
import nr3.f0;
import pw3.x0;

/* loaded from: classes4.dex */
public final class c implements kotlinx.coroutines.flow.k {

    /* renamed from: d */
    public final /* synthetic */ t f216495d;

    /* renamed from: e */
    public final /* synthetic */ SnsInfo f216496e;

    public c(t tVar, SnsInfo snsInfo) {
        this.f216495d = tVar;
        this.f216496e = snsInfo;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1$1");
        f0 f0Var = (f0) obj;
        SnsMethodCalculate.markStartTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1$1");
        t tVar = this.f216495d;
        String strJ = tVar.j();
        StringBuilder sb6 = new StringBuilder("interactType is ");
        sb6.append(f0Var);
        sb6.append(", model snsId is ");
        SnsInfo snsInfo = this.f216496e;
        sb6.append(snsInfo.getSnsId());
        sb6.append(", snsIdStr is ");
        sb6.append(x0.t0(snsInfo.field_snsId));
        m2.j(strJ, sb6.toString(), null);
        if (f0Var == f0.f313625q) {
            SnsMethodCalculate.markStartTimeMs("access$doProductBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            SnsMethodCalculate.markStartTimeMs("doProductBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            AnimatorSet animatorSet = tVar.L;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(tVar.I(), "alpha", 0.0f, 1.0f);
            PathInterpolator pathInterpolator = tVar.f216517J;
            objectAnimatorOfFloat.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat.setDuration(700L);
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(tVar.H(), "alpha", 0.0f, 1.0f);
            objectAnimatorOfFloat2.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat2.setDuration(700L);
            SnsMethodCalculate.markStartTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            ViewGroup viewGroup = (ViewGroup) ((oh5.n) tVar.E).getValue();
            SnsMethodCalculate.markEndTimeMs("getMActionBtnLayout", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewGroup, "translationX", tVar.K, 0.0f);
            objectAnimatorOfFloat3.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat3.setDuration(700L);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(tVar.H(), "translationX", tVar.K, 0.0f);
            objectAnimatorOfFloat4.setInterpolator(pathInterpolator);
            objectAnimatorOfFloat4.setDuration(700L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            tVar.L = animatorSet2;
            animatorSet2.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4);
            AnimatorSet animatorSet3 = tVar.L;
            if (animatorSet3 != null) {
                animatorSet3.addListener(new b(tVar));
            }
            AnimatorSet animatorSet4 = tVar.L;
            if (animatorSet4 != null) {
                animatorSet4.start();
            }
            m2.j(tVar.j(), "doProductBarAnim", null);
            SnsMethodCalculate.markEndTimeMs("doProductBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
            SnsMethodCalculate.markEndTimeMs("access$doProductBarAnim", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent");
        }
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1$1");
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("emit", "com.tencent.mm.plugin.sns.ad.widget.adSingleProduct.AdSingleProductComponent$handlePAGAnimEndNotify$1$1$1");
        return f0Var2;
    }
}
