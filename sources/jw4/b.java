package jw4;

import android.animation.Animator;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ Drawable f284450d;

    /* renamed from: e */
    public final /* synthetic */ c f284451e;

    public b(Drawable drawable, c cVar) {
        this.f284450d = drawable;
        this.f284451e = cVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
        onAnimationEnd(animation);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        this.f284450d.setAlpha(255);
        this.f284451e.f284452d.setBackgroundResource(R.drawable.q2);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
