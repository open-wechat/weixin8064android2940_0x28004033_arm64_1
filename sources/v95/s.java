package v95;

import android.animation.AnimatorSet;
import android.content.res.Resources;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380513d;

    public s(WcPayKeyboard wcPayKeyboard) {
        this.f380513d = wcPayKeyboard;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        WcPayKeyboard wcPayKeyboard = this.f380513d;
        AnimatorSet animatorSet = wcPayKeyboard.f200463x.M;
        if (animatorSet != null) {
            animatorSet.start();
        }
        wcPayKeyboard.j(false);
    }
}
