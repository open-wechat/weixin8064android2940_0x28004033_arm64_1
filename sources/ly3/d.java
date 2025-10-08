package ly3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.SnsAdBreakFrameVideoView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import nr3.f4;

/* loaded from: classes4.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ List f301329d;

    /* renamed from: e */
    public final /* synthetic */ au3.x f301330e;

    /* renamed from: f */
    public final /* synthetic */ f f301331f;

    /* renamed from: g */
    public final /* synthetic */ View f301332g;

    public d(List list, au3.x xVar, f fVar, View view) {
        this.f301329d = list;
        this.f301330e = xVar;
        this.f301331f = fVar;
        this.f301332g = view;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$4");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AdCommonBackAnimation", "onAnimation end", null);
        View view = this.f301332g;
        Float fValueOf = Float.valueOf(1.0f);
        view.setScaleX(1.0f);
        view.setScaleY(1.0f);
        View view2 = this.f301332g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(fValueOf);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonBackAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view2.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonBackAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        List list = this.f301329d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view3 = (View) list.get(i16);
            if (view3 != null) {
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(fValueOf);
                Collections.reverse(arrayList2);
                ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonBackAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view3.setAlpha(((Float) arrayList2.get(0)).floatValue());
                ie0.a.f(view3, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonBackAnimation$4", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        f fVar = this.f301331f;
        x xVar = fVar.f301406b;
        if (xVar != null) {
            xVar.onAnimationEnd();
        }
        SnsMethodCalculate.markStartTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        boolean z16 = fVar.f301341d;
        SnsMethodCalculate.markEndTimeMs("isDetail", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation");
        if (!z16) {
            jy3.a.b(this.f301330e.b(), false);
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$4");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsAdBreakFrameVideoView snsAdBreakFrameVideoView;
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$4");
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.AdCommonBackAnimation", "onAnimation start", null);
        List list = this.f301329d;
        int size = list.size();
        for (int i16 = 0; i16 < size; i16++) {
            View view = (View) list.get(i16);
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(0.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonBackAnimation$4", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/animation/timeline/AdCommonBackAnimation$4", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
            }
        }
        au3.u uVarA = this.f301330e.a();
        if (uVarA != null) {
            SnsMethodCalculate.markStartTimeMs("backAnimStart", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createFullCardAdLandingPageJumpAnimInfo$1$backAnimListener$1");
            vu3.d dVar = ((f4) uVarA).f313631a;
            vu3.c cVar = dVar.T;
            if (cVar != null && cVar.f386208h && (snsAdBreakFrameVideoView = dVar.f386226q) != null) {
                snsAdBreakFrameVideoView.g(true);
                dVar.f386226q.f();
                m2.j("ClickActionHelper", "mSnsAdBreakFrameVideoView restart", null);
            }
            SnsMethodCalculate.markEndTimeMs("backAnimStart", "com.tencent.mm.plugin.sns.ad.helper.ClickActionHelper$createFullCardAdLandingPageJumpAnimInfo$1$backAnimListener$1");
        }
        x xVar = this.f301331f.f301406b;
        if (xVar != null) {
            xVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.timeline.AdCommonBackAnimation$4");
    }
}
