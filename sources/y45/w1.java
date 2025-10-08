package y45;

import android.view.animation.Animation;
import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes10.dex */
public class w1 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ x1 f429953a;

    public w1(x1 x1Var, MMSwitchBtn mMSwitchBtn) {
        this.f429953a = x1Var;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        x1 x1Var = this.f429953a;
        MMSwitchBtn mMSwitchBtn = x1Var.f429964g;
        boolean z16 = mMSwitchBtn.f197967x;
        int i16 = x1Var.f429961d;
        if (z16 != (i16 == 1)) {
            boolean z17 = i16 == 1;
            mMSwitchBtn.f197967x = z17;
            if (mMSwitchBtn.P) {
                u1 u1Var = mMSwitchBtn.N;
                if (u1Var != null) {
                    u1Var.onStatusChange(z17);
                }
            } else {
                mMSwitchBtn.post(new v1(this));
            }
        }
        x1Var.f429964g.f197958o = false;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
