package gk;

import android.animation.Animator;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class r implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u f247804d;

    public r(u uVar) {
        this.f247804d = uVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        this.f247804d.C = false;
        animator.removeAllListeners();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        u uVar = this.f247804d;
        uVar.C = true;
        m2.j("MicroMsg.CropArtist", "launchHideNineGridJob >> show box end", null);
        uVar.L();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
        u uVar = this.f247804d;
        uVar.N = true;
        uVar.C = true;
    }
}
