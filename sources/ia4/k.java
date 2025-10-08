package ia4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.transvoice.ui.LanguageChoiceLayout;

/* loaded from: classes7.dex */
public class k extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ LanguageChoiceLayout f268963d;

    public k(LanguageChoiceLayout languageChoiceLayout) {
        this.f268963d = languageChoiceLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        this.f268963d.setVisibility(8);
    }
}
