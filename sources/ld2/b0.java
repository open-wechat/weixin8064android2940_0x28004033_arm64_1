package ld2;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import com.tencent.mm.plugin.finder.live.util.FinderLivePushReplaceLayout;

/* loaded from: classes.dex */
public final class b0 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ FinderLivePushReplaceLayout f297562d;

    public b0(FinderLivePushReplaceLayout finderLivePushReplaceLayout) {
        this.f297562d = finderLivePushReplaceLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        int i16 = FinderLivePushReplaceLayout.f109377d;
        FinderLivePushReplaceLayout finderLivePushReplaceLayout = this.f297562d;
        finderLivePushReplaceLayout.getClass();
        finderLivePushReplaceLayout.post(new a0(finderLivePushReplaceLayout));
    }
}
