package gz3;

import android.animation.Animator;
import com.tencent.mm.feature.sns.api.ICoverStatusChanged;
import com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.jvm.internal.o;

/* loaded from: classes4.dex */
public final class e implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ int f257178d;

    /* renamed from: e */
    public final /* synthetic */ SnsImproveCoverLayout f257179e;

    public e(int i16, SnsImproveCoverLayout snsImproveCoverLayout) {
        this.f257178d = i16;
        this.f257179e = snsImproveCoverLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
        o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
        o.g(animation, "animation");
        int i16 = SnsImproveCoverLayout.f159164i;
        SnsMethodCalculate.markStartTimeMs("access$setStage$p", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
        SnsImproveCoverLayout snsImproveCoverLayout = this.f257179e;
        int i17 = this.f257178d;
        snsImproveCoverLayout.f159166e = i17;
        SnsMethodCalculate.markEndTimeMs("access$setStage$p", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout");
        if (i17 == 2) {
            ICoverStatusChanged statusChangedCallback = snsImproveCoverLayout.getStatusChangedCallback();
            if (statusChangedCallback != null) {
                statusChangedCallback.onPostOpen();
            }
        } else {
            ICoverStatusChanged statusChangedCallback2 = snsImproveCoverLayout.getStatusChangedCallback();
            if (statusChangedCallback2 != null) {
                statusChangedCallback2.onPostClose();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
        o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
        o.g(animation, "animation");
        int i16 = this.f257178d;
        SnsImproveCoverLayout snsImproveCoverLayout = this.f257179e;
        if (i16 == 2) {
            ICoverStatusChanged statusChangedCallback = snsImproveCoverLayout.getStatusChangedCallback();
            if (statusChangedCallback != null) {
                statusChangedCallback.onPreOpen();
            }
        } else {
            ICoverStatusChanged statusChangedCallback2 = snsImproveCoverLayout.getStatusChangedCallback();
            if (statusChangedCallback2 != null) {
                statusChangedCallback2.onPreClose();
            }
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.improve.cover.SnsImproveCoverLayout$updateViewHeight$1");
    }
}
