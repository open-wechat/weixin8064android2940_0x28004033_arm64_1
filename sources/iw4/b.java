package iw4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.ui.anim.content.AnimTextView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AnimTextView f274840d;

    public b(AnimTextView animTextView) {
        this.f274840d = animTextView;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        super.onAnimationEnd(animation);
        this.f274840d.f185585q = false;
    }
}
