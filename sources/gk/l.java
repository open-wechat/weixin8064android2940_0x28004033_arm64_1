package gk;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class l implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f247795d;

    public l(u uVar) {
        this.f247795d = uVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m2.j("MicroMsg.CropArtist", "onAnimationEnd to launch hide nine gird", null);
        this.f247795d.L();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
