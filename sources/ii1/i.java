package ii1;

import android.animation.Animator;
import com.tencent.mm.plugin.ball.view.ContentFloatBallView;

/* loaded from: classes13.dex */
public final class i implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f270212d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f270213e;

    public i(z zVar, di5.a aVar) {
        this.f270212d = zVar;
        this.f270213e = aVar;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        z.B = true;
        z zVar = this.f270212d;
        z.c(zVar);
        zVar.k();
        ContentFloatBallView contentFloatBallView = zVar.f270243f;
        if (contentFloatBallView != null) {
            ContentFloatBallView.T(contentFloatBallView, 0, false, 2, null);
        }
        ContentFloatBallView contentFloatBallView2 = zVar.f270243f;
        if (contentFloatBallView2 != null) {
            contentFloatBallView2.B(true, false);
        }
        di5.a aVar = this.f270213e;
        if (aVar != null) {
            aVar.invoke();
        }
        zVar.f270250p = false;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
