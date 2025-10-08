package ko2;

import android.animation.Animator;
import android.view.View;
import com.tencent.mm.plugin.finder.view.notice.HighLightGreenBgView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class a extends cv3.f {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ HighLightGreenBgView f292580e;

    public a(HighLightGreenBgView highLightGreenBgView) {
        this.f292580e = highLightGreenBgView;
    }

    @Override // cv3.f, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        View view = this.f292580e.f124691e;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Float.valueOf(1.0f));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/view/notice/HighLightGreenBgView$executeHighFlashing$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
        view.setAlpha(((Float) arrayList.get(0)).floatValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/view/notice/HighLightGreenBgView$executeHighFlashing$1$1", "onAnimationEnd", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setAlpha", "(F)V");
    }
}
