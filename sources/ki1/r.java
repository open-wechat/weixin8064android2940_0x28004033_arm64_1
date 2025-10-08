package ki1;

import android.view.ViewPropertyAnimator;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.plugin.ball.view.ContentFloatBallCollapseView;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class r implements p0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289851a;

    public r(ContentFloatBallView contentFloatBallView) {
        this.f289851a = contentFloatBallView;
    }

    @Override // ki1.p0
    public void a(boolean z16) {
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator interpolator;
        ContentFloatBallView contentFloatBallView = this.f289851a;
        if (!((contentFloatBallView.f88002d & 32) != 0)) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FloatBallViewV2", "onIdleStateChange isIdle: " + z16 + " background and ignore", null);
            contentFloatBallView.S = z16;
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FloatBallViewV2", "onIdleStateChange isIdle: " + z16 + ", last: " + contentFloatBallView.S, null);
        if (z16 && !contentFloatBallView.S) {
            ContentFloatBallCollapseView collapseView = contentFloatBallView.getCollapseView();
            if (collapseView != null) {
                float alpha = collapseView.getAlpha();
                ji1.g0.a(collapseView);
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(alpha));
                Collections.reverse(arrayList);
                ie0.a.d(collapseView, arrayList.toArray(), "com/tencent/mm/plugin/ball/util/FloatBallViewUtils", "animateAlpha", "(Landroid/view/View;FFJ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                collapseView.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(collapseView, "com/tencent/mm/plugin/ball/util/FloatBallViewUtils", "animateAlpha", "(Landroid/view/View;FFJ)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                ViewPropertyAnimator viewPropertyAnimatorAnimate = collapseView.animate();
                if (viewPropertyAnimatorAnimate != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.4f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(100L)) != null && (interpolator = duration.setInterpolator(new LinearInterpolator())) != null) {
                    interpolator.start();
                }
            }
        } else if (z16) {
            ji1.g0.a(contentFloatBallView.getCollapseView());
            contentFloatBallView.R(0.4f);
        }
        contentFloatBallView.S = z16;
    }
}
