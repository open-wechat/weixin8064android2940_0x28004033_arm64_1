package eq4;

import android.animation.Animator;
import com.tencent.mm.pluginsdk.ui.seekbar.ExpandableHeroSeekBarView;
import com.tencent.mm.pluginsdk.ui.seekbar.SuspendableHeroSeekBarView;

/* loaded from: classes4.dex */
public final class m implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExpandableHeroSeekBarView f223206d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f223207e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f223208f;

    public m(ExpandableHeroSeekBarView expandableHeroSeekBarView, boolean z16, boolean z17) {
        this.f223206d = expandableHeroSeekBarView;
        this.f223207e = z16;
        this.f223208f = z17;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        ExpandableHeroSeekBarView expandableHeroSeekBarView = this.f223206d;
        SuspendableHeroSeekBarView mediaControlBar = expandableHeroSeekBarView.getMediaControlBar();
        boolean z16 = this.f223207e;
        mediaControlBar.setVisibility(z16 ? 4 : 0);
        if (z16) {
            expandableHeroSeekBarView.c(this.f223208f);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        this.f223206d.getMediaControlBar().setVisibility(0);
    }
}
