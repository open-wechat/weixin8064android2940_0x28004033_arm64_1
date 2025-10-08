package ly3;

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import com.tencent.mm.plugin.sns.ad.widget.twistad.TwistCoverView;
import com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.component.ka;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class v0 extends y {

    /* renamed from: c, reason: collision with root package name */
    public final AnimatorSet f301403c;

    /* renamed from: d, reason: collision with root package name */
    public final vu3.d f301404d;

    public v0(MMActivity mMActivity, vu3.d dVar, boolean z16) {
        try {
            int i16 = dVar.T.f386201a;
            this.f301409a = mMActivity;
            this.f301404d = dVar;
            View view = dVar.f386235z;
            int height = view.getHeight();
            int width = view.getWidth();
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            int i17 = iArr[0];
            int i18 = iArr[1];
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 1.0f, 0.0f);
            objectAnimatorOfFloat.setDuration(400L);
            int[] iArrC = ka.c(this.f301409a);
            int i19 = iArrC[0];
            int i26 = iArrC[1];
            ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(view, "rotation", 0.0f, z16 ? 90 : -90);
            objectAnimatorOfFloat2.setDuration(400L);
            float f16 = height != 0 ? (i19 * 1.0f) / height : 1.0f;
            ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(view, "scaleX", 1.0f, f16);
            ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(view, "scaleY", 1.0f, f16);
            objectAnimatorOfFloat3.setDuration(400L);
            objectAnimatorOfFloat4.setDuration(400L);
            float f17 = i17 + (width / 2.0f);
            float f18 = i18 + (height / 2.0f);
            ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(view, "translationX", 0.0f, (i19 / 2.0f) - f17);
            ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(view, "translationY", 0.0f, (i26 / 2.0f) - f18);
            objectAnimatorOfFloat5.setDuration(400L);
            objectAnimatorOfFloat6.setDuration(400L);
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat.addUpdateListener(new t0(this, dVar));
            valueAnimatorOfFloat.setDuration(100L);
            AnimatorSet animatorSet = new AnimatorSet();
            this.f301403c = animatorSet;
            animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6, valueAnimatorOfFloat);
            animatorSet.addListener(new u0(this, dVar));
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullCardAnim.simple_twist", "init exp=" + th6.toString(), null);
            b();
        }
    }

    @Override // ly3.y
    public void a(long j16) {
        SnsMethodCalculate.markStartTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew");
        AnimatorSet animatorSet = this.f301403c;
        if (animatorSet != null && !animatorSet.isStarted()) {
            animatorSet.setStartDelay(j16);
            animatorSet.start();
            vz3.l lVar = this.f301404d.T.f386205e;
            if (lVar instanceof vz3.t) {
                vz3.t tVar = (vz3.t) lVar;
                tVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getTwistCoverView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
                TwistCoverView twistCoverView = tVar.f387590q;
                SnsMethodCalculate.markEndTimeMs("getTwistCoverView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
                if (twistCoverView != null && twistCoverView.getVisibility() == 0) {
                    twistCoverView.setAlpha(0.0f);
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("startAnimation", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew");
    }

    public void b() {
        vu3.d dVar = this.f301404d;
        SnsMethodCalculate.markStartTimeMs("resetViewStatus", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew");
        m2.j("MicroMsg.FullCardAnim.simple_twist", "resetViewStatus", null);
        try {
            dVar.f386235z.setScaleX(1.0f);
            dVar.f386235z.setScaleY(1.0f);
            View view = dVar.f386235z;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdSimpleTwistClickAnimationNew", "resetViewStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view.setAlpha(((Float) arrayList.get(0)).floatValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdSimpleTwistClickAnimationNew", "resetViewStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            dVar.f386235z.setRotation(0.0f);
            dVar.f386235z.setTranslationX(0.0f);
            dVar.f386235z.setTranslationY(0.0f);
            View view2 = dVar.f386212c;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList2);
            ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdSimpleTwistClickAnimationNew", "resetViewStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view2.setAlpha(((Float) arrayList2.get(0)).floatValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdSimpleTwistClickAnimationNew", "resetViewStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            View view3 = dVar.f386215f;
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(Float.valueOf(1.0f));
            Collections.reverse(arrayList3);
            ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdSimpleTwistClickAnimationNew", "resetViewStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            view3.setAlpha(((Float) arrayList3.get(0)).floatValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdSimpleTwistClickAnimationNew", "resetViewStatus", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            vz3.l lVar = dVar.T.f386205e;
            if (lVar instanceof vz3.t) {
                vz3.t tVar = (vz3.t) lVar;
                tVar.getClass();
                SnsMethodCalculate.markStartTimeMs("getTwistCoverView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
                TwistCoverView twistCoverView = tVar.f387590q;
                SnsMethodCalculate.markEndTimeMs("getTwistCoverView", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.TwistAdBusiness");
                if (twistCoverView != null) {
                    twistCoverView.setAlpha(1.0f);
                }
            }
        } catch (Throwable th6) {
            m2.e("MicroMsg.FullCardAnim.simple_twist", "resetViewStatus exp=" + th6.toString(), null);
        }
        SnsMethodCalculate.markEndTimeMs("resetViewStatus", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdSimpleTwistClickAnimationNew");
    }
}
