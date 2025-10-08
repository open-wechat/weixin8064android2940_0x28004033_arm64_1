package bd4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public final class u0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f14617d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ z0 f14618e;

    public u0(View view, z0 z0Var) {
        this.f14617d = view;
        this.f14618e = z0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        Context context;
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        z0 z0Var = this.f14618e;
        String string = null;
        z0Var.f14654j = null;
        View view = z0Var.f14661q;
        if (view != null) {
            StringBuilder sb6 = new StringBuilder();
            sb6.append(z0Var.a());
            View view2 = z0Var.f14661q;
            if (view2 != null && (context = view2.getContext()) != null) {
                string = context.getString(R.string.f49215kc4);
            }
            sb6.append(string);
            view.setContentDescription(sb6.toString());
        }
        View view3 = z0Var.f14661q;
        if (view3 != null) {
            view3.sendAccessibilityEvent(128);
        }
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationStart(animation);
        View view = this.f14617d;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$showCard$2$1$1$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/voip/floatcard/VoipBaseFloatCardManager$showCard$2$1$1$2", "onAnimationStart", "(Landroid/animation/Animator;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
