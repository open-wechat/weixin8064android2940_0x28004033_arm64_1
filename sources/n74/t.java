package n74;

import android.animation.Animator;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;

/* loaded from: classes3.dex */
public final class t implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TingCommentFooter f309319d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f309320e;

    public t(TingCommentFooter tingCommentFooter, int i16) {
        this.f309319d = tingCommentFooter;
        this.f309320e = i16;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TingCommentFooter tingCommentFooter = this.f309319d;
        tingCommentFooter.setFooterMode(2);
        tingCommentFooter.setSmileyIcon(false);
        tingCommentFooter.getSmileyBtn().setTag(Boolean.FALSE);
        a commentFooterStateListener = tingCommentFooter.getCommentFooterStateListener();
        int i16 = this.f309320e;
        if (commentFooterStateListener != null) {
            commentFooterStateListener.e(i16);
        }
        a commentFooterStateListener2 = tingCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener2 != null) {
            commentFooterStateListener2.a(tingCommentFooter.getEditLayoutMinHeight() + i16);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        TingCommentFooter tingCommentFooter = this.f309319d;
        if (tingCommentFooter.getAutoHideWithKeyboard()) {
            tingCommentFooter.setVisibility(0);
        }
        a commentFooterStateListener = tingCommentFooter.getCommentFooterStateListener();
        if (commentFooterStateListener != null) {
            commentFooterStateListener.h(tingCommentFooter.getEditLayoutMinHeight() + this.f309320e);
        }
    }
}
