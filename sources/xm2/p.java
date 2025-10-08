package xm2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.video.FinderAudioVolumeController;

/* loaded from: classes9.dex */
public final class p implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioVolumeController f425110d;

    public p(FinderAudioVolumeController finderAudioVolumeController) {
        this.f425110d = finderAudioVolumeController;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f425110d.f122719h = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
