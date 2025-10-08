package ty3;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.improve.view.flexible.FlexibleVideoView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class b implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f368095d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f368096e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FlexibleVideoView f368097f;

    public b(g gVar, View view, FlexibleVideoView flexibleVideoView) {
        this.f368095d = gVar;
        this.f368096e = view;
        this.f368097f = flexibleVideoView;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationCancel", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f368096e.clearAnimation();
        SnsMethodCalculate.markStartTimeMs("access$getControlLayout$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        View view = this.f368095d.f368146e;
        SnsMethodCalculate.markEndTimeMs("access$getControlLayout$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        this.f368097f.setClipBounds(null);
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markEndTimeMs("onAnimationRepeat", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        SnsMethodCalculate.markStartTimeMs("access$getControlLayout$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        View view = this.f368095d.f368146e;
        SnsMethodCalculate.markEndTimeMs("access$getControlLayout$p", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC");
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(4);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/flexible/FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.flexible.FlexibleAnimationUIC$runEnterAnimation$1$onPreDraw$1");
    }
}
