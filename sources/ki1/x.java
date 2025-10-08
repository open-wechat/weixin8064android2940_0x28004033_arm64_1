package ki1;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewGroup;
import android.view.WindowManager;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class x extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.a f289887d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ContentFloatBallView f289888e;

    public x(di5.a aVar, ContentFloatBallView contentFloatBallView) {
        this.f289887d = aVar;
        this.f289888e = contentFloatBallView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        di5.a aVar = this.f289887d;
        if (aVar != null) {
            aVar.invoke();
        }
        ContentFloatBallView contentFloatBallView = this.f289888e;
        ViewGroup.LayoutParams layoutParams = contentFloatBallView.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.WindowManager.LayoutParams");
        WindowManager.LayoutParams layoutParams2 = (WindowManager.LayoutParams) layoutParams;
        this.f289888e.A(layoutParams2.x, layoutParams2.y, true, false, true);
        contentFloatBallView.f88012q = false;
    }
}
