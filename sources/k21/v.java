package k21;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class v extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c0 f285798d;

    public v(c0 c0Var) {
        this.f285798d = c0Var;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        m2.j("MicroMsg.MagicGameLoadingImpl", "[gameload] onAnimationEnd", null);
        ConstraintLayout constraintLayout = this.f285798d.f285762f;
        if (constraintLayout == null) {
            return;
        }
        constraintLayout.setVisibility(4);
    }
}
