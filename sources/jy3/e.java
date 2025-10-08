package jy3;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class e extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f284712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f f284713e;

    public e(f fVar, boolean z16) {
        this.f284713e = fVar;
        this.f284712d = z16;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation$2");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
        f fVar = this.f284713e;
        fVar.f284716q = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
        c cVar = fVar.f284699d;
        if (cVar != null) {
            cVar.onAnimationEnd();
        }
        if (!this.f284712d) {
            View view = fVar.f284697b;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeEnterAnimation$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeEnterAnimation$2", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationEnd", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation$2");
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        SnsMethodCalculate.markStartTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation$2");
        long jCurrentTimeMillis = System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
        f fVar = this.f284713e;
        fVar.f284715p = jCurrentTimeMillis;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation");
        FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) fVar.f284697b.getLayoutParams();
        layoutParams.leftMargin = fVar.f284700e;
        layoutParams.topMargin = fVar.f284701f;
        ViewGroup viewGroup = (ViewGroup) fVar.f284697b.getParent();
        if (this.f284712d) {
            layoutParams.rightMargin = (viewGroup.getWidth() - (fVar.f284707l - fVar.f284705j)) - layoutParams.leftMargin;
            layoutParams.bottomMargin = (viewGroup.getHeight() - (fVar.f284706k - fVar.f284704i)) - layoutParams.topMargin;
        } else {
            layoutParams.rightMargin = (viewGroup.getWidth() - fVar.f284702g) - layoutParams.leftMargin;
            layoutParams.bottomMargin = (viewGroup.getHeight() - fVar.f284703h) - layoutParams.topMargin;
        }
        fVar.f284697b.setLayoutParams(layoutParams);
        View view = fVar.f284697b;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeEnterAnimation$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/sns/ui/animation/SnsAdNativeEnterAnimation$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c cVar = fVar.f284699d;
        if (cVar != null) {
            cVar.onAnimationStart();
        }
        SnsMethodCalculate.markEndTimeMs("onAnimationStart", "com.tencent.mm.plugin.sns.ui.animation.SnsAdNativeEnterAnimation$2");
    }
}
