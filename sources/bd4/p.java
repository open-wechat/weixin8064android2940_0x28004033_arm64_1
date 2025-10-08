package bd4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class p extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f14594d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f14595e;

    public p(View view, y yVar) {
        this.f14594d = view;
        this.f14595e = yVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Context context;
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        y yVar = this.f14595e;
        yVar.f14646b = true;
        String string = null;
        yVar.f14654j = null;
        View view = yVar.f14661q;
        if (view != null) {
            if (view != null && (context = view.getContext()) != null) {
                string = context.getString(R.string.kcw);
            }
            view.setContentDescription(string);
        }
        View view2 = yVar.f14661q;
        if (view2 != null) {
            view2.sendAccessibilityEvent(128);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        View view = this.f14594d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$showFinishCard$3$2$positionAnimator$1$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$showFinishCard$3$2$positionAnimator$1$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
