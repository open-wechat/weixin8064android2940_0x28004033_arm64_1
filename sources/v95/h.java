package v95;

import android.view.animation.Animation;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class h implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f380499a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380500b;

    public h(WcPayKeyboard wcPayKeyboard, boolean z16) {
        this.f380500b = wcPayKeyboard;
        this.f380499a = z16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        WcPayKeyboard wcPayKeyboard = this.f380500b;
        wcPayKeyboard.f200462w.setVisibility(4);
        if (this.f380499a) {
            wcPayKeyboard.setVisibility(8);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
