package v95;

import android.animation.Animator;
import android.widget.LinearLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class a implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f380486d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f380487e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380488f;

    public a(WcPayKeyboard wcPayKeyboard, int i16, boolean z16) {
        this.f380488f = wcPayKeyboard;
        this.f380486d = i16;
        this.f380487e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        m2.j("MicroMsg.WcPayKeyBoard", "hide keyboard anim end", null);
        WcPayKeyboard wcPayKeyboard = this.f380488f;
        wcPayKeyboard.f200462w.setVisibility(4);
        LinearLayout linearLayout = wcPayKeyboard.f200462w;
        linearLayout.setTranslationY(linearLayout.getTranslationY() - this.f380486d);
        if (this.f380487e) {
            wcPayKeyboard.setVisibility(8);
        }
        if (wcPayKeyboard.E != null) {
            m2.j("MicroMsg.WcPayKeyBoard", "do nextAction", null);
            wcPayKeyboard.E.run();
            wcPayKeyboard.E = null;
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
