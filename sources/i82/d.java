package i82;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.widget.ImageView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ g f268278d;

    /* renamed from: e */
    public final /* synthetic */ ImageView f268279e;

    public d(g gVar, ImageView imageView) {
        this.f268278d = gVar;
        this.f268279e = imageView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f268278d.f268290a.removeView(this.f268279e);
    }
}
