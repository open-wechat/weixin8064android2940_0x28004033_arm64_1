package bd4;

import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class h implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f14564d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y f14565e;

    public h(View view, y yVar) {
        this.f14564d = view;
        this.f14565e = yVar;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator animator) {
        kotlin.jvm.internal.o.g(animator, "animator");
        ViewGroup.LayoutParams layoutParams = this.f14564d.getLayoutParams();
        FrameLayout.LayoutParams layoutParams2 = layoutParams instanceof FrameLayout.LayoutParams ? (FrameLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 != null) {
            y yVar = this.f14565e;
            View view = yVar.f14649e;
            TextView textView = view != null ? (TextView) view.findViewById(R.id.kg8) : null;
            if (textView != null) {
                textView.setVisibility(8);
            }
            View view2 = yVar.f14649e;
            View viewFindViewById = view2 != null ? view2.findViewById(R.id.f42519kg4) : null;
            if (viewFindViewById != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view3 = yVar.f14649e;
            View viewFindViewById2 = view3 != null ? view3.findViewById(R.id.kg6) : null;
            if (viewFindViewById2 != null) {
                ArrayList arrayList2 = new ArrayList();
                ThreadLocal threadLocal2 = je0.c.f279565a;
                arrayList2.add(8);
                Collections.reverse(arrayList2);
                ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view4 = yVar.f14649e;
            View viewFindViewById3 = view4 != null ? view4.findViewById(R.id.kfq) : null;
            if (viewFindViewById3 != null) {
                ArrayList arrayList3 = new ArrayList();
                ThreadLocal threadLocal3 = je0.c.f279565a;
                arrayList3.add(8);
                Collections.reverse(arrayList3);
                ie0.a.d(viewFindViewById3, arrayList3.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById3.setVisibility(((Integer) arrayList3.get(0)).intValue());
                ie0.a.f(viewFindViewById3, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            View view5 = yVar.f14649e;
            View viewFindViewById4 = view5 != null ? view5.findViewById(R.id.kfp) : null;
            if (viewFindViewById4 != null) {
                ArrayList arrayList4 = new ArrayList();
                ThreadLocal threadLocal4 = je0.c.f279565a;
                arrayList4.add(8);
                Collections.reverse(arrayList4);
                ie0.a.d(viewFindViewById4, arrayList4.toArray(), "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById4.setVisibility(((Integer) arrayList4.get(0)).intValue());
                ie0.a.f(viewFindViewById4, "com/tencent/mm/plugin/voip/floatcard/AnimatedVoipBaseFloatCardManager$onShowRejectView$sizeAnimator$1$1$1", "onAnimationUpdate", "(Landroid/animation/ValueAnimator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            Object animatedValue = animator.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            layoutParams2.height = ((Integer) animatedValue).intValue();
            Object animatedValue2 = animator.getAnimatedValue();
            kotlin.jvm.internal.o.e(animatedValue2, "null cannot be cast to non-null type kotlin.Int");
            yVar.f14657m = ((Integer) animatedValue2).intValue();
            View view6 = yVar.f14661q;
            if (view6 == null) {
                return;
            }
            view6.setLayoutParams(layoutParams2);
        }
    }
}
