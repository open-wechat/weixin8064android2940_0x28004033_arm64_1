package lu2;

import android.view.animation.Animation;
import com.tencent.mm.view.MMPAGView;

/* loaded from: classes9.dex */
public class n0 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ o0 f300683a;

    public n0(o0 o0Var) {
        this.f300683a = o0Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        o0 o0Var = this.f300683a;
        if (o0Var.f300685d) {
            x xVar = o0Var.f300686e;
            MMPAGView mMPAGView = xVar.f300717q;
            mMPAGView.setPath("assets://game/game_avatar_star.pag");
            mMPAGView.setVisibility(0);
            mMPAGView.setRepeatCount(1);
            mMPAGView.setProgress(0.0d);
            mMPAGView.g();
            mMPAGView.a(new q0(xVar));
        }
    }
}
