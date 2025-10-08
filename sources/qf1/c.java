package qf1;

import android.animation.Animator;
import com.tencent.mm.plugin.audio.view.BizAudioPlayerDraggableLayout;

/* loaded from: classes14.dex */
public final class c extends a {

    /* renamed from: d */
    public final /* synthetic */ BizAudioPlayerDraggableLayout f336446d;

    public c(BizAudioPlayerDraggableLayout bizAudioPlayerDraggableLayout) {
        this.f336446d = bizAudioPlayerDraggableLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f336446d.setSettling(false);
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f336446d.setSettling(false);
    }
}
