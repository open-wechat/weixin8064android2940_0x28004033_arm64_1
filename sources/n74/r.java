package n74;

import android.animation.Animator;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class r implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f309317e;

    public r(TingCommentFooter tingCommentFooter, boolean z16) {
        this.f309316d = tingCommentFooter;
        this.f309317e = z16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TingCommentFooter tingCommentFooter = this.f309316d;
        tingCommentFooter.getSmileyPanel().setVisibility(4);
        tingCommentFooter.setSmileyIcon(false);
        if (this.f309317e) {
            tingCommentFooter.setFooterMode(0);
        }
        if (tingCommentFooter.getAutoHideWithKeyboard()) {
            tingCommentFooter.setVisibility(8);
        }
        a commentFooterStateListener = tingCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.c();
        }
        a commentFooterStateListener2 = tingCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener2 != null) {
            commentFooterStateListener2.g();
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        a commentFooterStateListener = this.f309316d.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.b();
        }
    }
}
