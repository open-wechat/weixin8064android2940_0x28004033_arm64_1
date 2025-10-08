package pq3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class m extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f330009d;

    public m(p pVar) {
        this.f330009d = pVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doScaleGoneAni$1$1");
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        SnsMethodCalculate.markStartTimeMs("access$getStarIcon", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        View viewD = this.f330009d.d();
        SnsMethodCalculate.markEndTimeMs("access$getStarIcon", "com.tencent.mm.plugin.sns.CommentDetailStarHelper");
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewD, arrayList.toArray(), "com/tencent/mm/plugin/sns/CommentDetailStarHelper$doScaleGoneAni$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewD.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewD, "com/tencent/mm/plugin/sns/CommentDetailStarHelper$doScaleGoneAni$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.CommentDetailStarHelper$doScaleGoneAni$1$1");
    }
}
