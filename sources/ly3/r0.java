package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.video.SnsTimelineVideoView;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class r0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ vu3.d f301389d;

    /* renamed from: e */
    public final /* synthetic */ s0 f301390e;

    public r0(s0 s0Var, vu3.d dVar) {
        this.f301390e = s0Var;
        this.f301389d = dVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$4");
        m2.j("MicroMsg.FullCardAnim.click", "onAnimation end", null);
        View view = this.f301389d.f386235z;
        Float fValueOf = Float.valueOf(1.0f);
        view.setScaleX(1.0f);
        this.f301389d.f386235z.setScaleY(1.0f);
        View view2 = this.f301389d.f386235z;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(fValueOf);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdClickAnimationNew$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdClickAnimationNew$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view3 = this.f301389d.f386212c;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(fValueOf);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdClickAnimationNew$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdClickAnimationNew$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        View view4 = this.f301389d.f386215f;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(fValueOf);
        Collections.reverse(arrayList3);
        ie0.a.d(view4, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdClickAnimationNew$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view4.setAlpha(((Float) arrayList3.get(0)).floatValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/sns/ui/animation/timeline/FullCardAdClickAnimationNew$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        x xVar = this.f301390e.f301410b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        this.f301389d.T.f386204d = false;
        vu3.d dVar = this.f301389d;
        if (dVar.T.f386203c) {
            SnsTimelineVideoView snsTimelineVideoView = dVar.f386232w;
            if (snsTimelineVideoView != null) {
                snsTimelineVideoView.J(0, false);
            }
        } else if (dVar.f386224o.f158536g.getVisibility() == 0) {
            SnsAdTimelineVideoView snsAdTimelineVideoView = this.f301389d.f386224o.f158536g;
            snsAdTimelineVideoView.getClass();
            SnsMethodCalculate.markStartTimeMs("replayVideos", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
            f4.a aVar = snsAdTimelineVideoView.A;
            if (aVar != null) {
                aVar.accept(Boolean.TRUE);
            }
            snsAdTimelineVideoView.k(0, false);
            SnsMethodCalculate.markEndTimeMs("replayVideos", "com.tencent.mm.plugin.sns.ui.widget.SnsAdTimelineVideoView");
            m2.j("MicroMsg.FullCardAnim.click", "seek newVideoView to 0", null);
        }
        vz3.l lVar = this.f301389d.T.f386205e;
        if (lVar != null) {
            lVar.e();
        }
        cv3.f fVar = this.f301389d.T.f386206f;
        if (fVar != null) {
            fVar.onAnimationEnd(animator);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$4");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$4");
        m2.j("MicroMsg.FullCardAnim.click", "onAnimation start", null);
        x xVar = this.f301390e.f301410b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.FullCardAdClickAnimationNew$4");
    }
}
