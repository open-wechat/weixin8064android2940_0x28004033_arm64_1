package v95;

import android.view.animation.Animation;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class j implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ boolean f380502a;

    /* renamed from: b */
    public final /* synthetic */ WcPayKeyboard f380503b;

    public j(WcPayKeyboard wcPayKeyboard, boolean z16) {
        this.f380503b = wcPayKeyboard;
        this.f380502a = z16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        i iVar = new i(this);
        WcPayKeyboard wcPayKeyboard = this.f380503b;
        wcPayKeyboard.post(iVar);
        wcPayKeyboard.setWindowViewBottomMargin(wcPayKeyboard.f200462w.getHeight());
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
        WcPayKeyboard wcPayKeyboard = this.f380503b;
        wcPayKeyboard.f200462w.setVisibility(0);
        if (this.f380502a) {
            wcPayKeyboard.f200457r.setVisibility(0);
        } else {
            wcPayKeyboard.f200457r.setVisibility(4);
        }
    }
}
