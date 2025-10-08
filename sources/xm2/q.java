package xm2;

import android.animation.Animator;
import android.content.Context;
import com.tencent.mm.plugin.finder.video.FinderAudioVolumeController;
import com.tencent.mm.plugin.finder.video.FinderThumbPlayerProxy;
import com.tencent.mm.plugin.finder.viewmodel.component.FinderVideoRecycler;
import com.tencent.mm.plugin.finder.viewmodel.component.ia0;

/* loaded from: classes9.dex */
public final class q implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ FinderAudioVolumeController f425120d;

    /* renamed from: e */
    public final /* synthetic */ Context f425121e;

    public q(FinderAudioVolumeController finderAudioVolumeController, Context context) {
        this.f425120d = finderAudioVolumeController;
        this.f425121e = context;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        FinderAudioVolumeController finderAudioVolumeController = this.f425120d;
        finderAudioVolumeController.f122722n = "";
        o9 o9VarF3 = ((FinderVideoRecycler) ((ia0) d05.u.f207372a.e(pp2.f5.class).c(ia0.class))).F3(this.f425121e);
        FinderThumbPlayerProxy finderThumbPlayerProxy = o9VarF3 instanceof FinderThumbPlayerProxy ? (FinderThumbPlayerProxy) o9VarF3 : null;
        if (finderThumbPlayerProxy != null) {
            finderThumbPlayerProxy.setVolume(1.0f);
        }
        finderAudioVolumeController.f122719h = true;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
