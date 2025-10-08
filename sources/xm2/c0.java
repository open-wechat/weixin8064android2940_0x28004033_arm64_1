package xm2;

import android.animation.Animator;
import com.tencent.mm.plugin.finder.video.FinderFeedNewSeekBarLayout;

/* loaded from: classes2.dex */
public final class c0 extends z22.z {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderFeedNewSeekBarLayout f424844d;

    public c0(FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout) {
        this.f424844d = finderFeedNewSeekBarLayout;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        FinderFeedNewSeekBarLayout finderFeedNewSeekBarLayout = this.f424844d;
        finderFeedNewSeekBarLayout.setSeekBarVisibility(4);
        finderFeedNewSeekBarLayout.setAlpha(1.0f);
    }
}
