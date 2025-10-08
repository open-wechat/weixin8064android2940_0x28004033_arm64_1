package x45;

import android.animation.Animator;
import com.tencent.mm.R;
import com.tencent.mm.ui.websearch.WebSearchTipPreference;

/* loaded from: classes9.dex */
public class a implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WebSearchTipPreference f419991d;

    public a(WebSearchTipPreference webSearchTipPreference) {
        this.f419991d = webSearchTipPreference;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        WebSearchTipPreference webSearchTipPreference = this.f419991d;
        if (webSearchTipPreference.h() != null) {
            webSearchTipPreference.h().setBackground(webSearchTipPreference.Q1.getResources().getDrawable(R.drawable.azm));
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animator) {
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animator) {
    }
}
