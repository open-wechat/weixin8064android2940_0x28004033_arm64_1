package v95;

import android.animation.AnimatorSet;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class t implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380514d;

    public t(WcPayKeyboard wcPayKeyboard) {
        this.f380514d = wcPayKeyboard;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = WcPayKeyboard.S;
        WcPayKeyboard wcPayKeyboard = this.f380514d;
        wcPayKeyboard.setVisibility(0);
        wcPayKeyboard.f200462w.setVisibility(4);
        wcPayKeyboard.f200462w.post(new g(wcPayKeyboard, false));
        AnimatorSet animatorSet = wcPayKeyboard.f200463x.Q;
        if (animatorSet != null) {
            animatorSet.start();
        }
    }
}
