package hr0;

import android.animation.AnimatorSet;
import android.os.CountDownTimer;
import com.tencent.mm.mj_publisher.finder.shoot_composing.ShootComposingPluginLayout;
import xq0.x4;

/* loaded from: classes6.dex */
public final class j0 extends CountDownTimer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ k0 f264457a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(long j16, long j17, k0 k0Var) {
        super(j16, j17);
        this.f264457a = k0Var;
    }

    @Override // android.os.CountDownTimer
    public void onFinish() {
        if (this.f264457a.f264462m) {
            return;
        }
        this.f264457a.f264461i = null;
        g0 g0Var = this.f264457a.f264463n;
        if (g0Var != null) {
            x4 x4Var = (x4) g0Var;
            ShootComposingPluginLayout shootComposingPluginLayout = x4Var.f426820c;
            shootComposingPluginLayout.getRootView().removeView(x4Var.f426819b);
            shootComposingPluginLayout.V0();
        }
    }

    @Override // android.os.CountDownTimer
    public void onTick(long j16) {
        g0 g0Var;
        if (this.f264457a.f264462m || (g0Var = this.f264457a.f264463n) == null) {
            return;
        }
        x4 x4Var = (x4) g0Var;
        AnimatorSet animatorSet = x4Var.f426818a;
        animatorSet.cancel();
        animatorSet.start();
        x4Var.f426819b.setText(String.valueOf(fi5.d.b(j16 / 1000.0f)));
    }
}
