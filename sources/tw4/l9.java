package tw4;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.ViewPropertyAnimator;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.TalkRoomPopupNavV2;

/* loaded from: classes7.dex */
public final class l9 extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ TalkRoomPopupNavV2 f367722d;

    /* renamed from: e */
    public final /* synthetic */ ViewPropertyAnimator f367723e;

    public l9(TalkRoomPopupNavV2 talkRoomPopupNavV2, ViewPropertyAnimator viewPropertyAnimator) {
        this.f367722d = talkRoomPopupNavV2;
        this.f367723e = viewPropertyAnimator;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        kotlin.jvm.internal.o.g(animation, "animation");
        super.onAnimationEnd(animation);
        TalkRoomPopupNavV2 talkRoomPopupNavV2 = this.f367722d;
        talkRoomPopupNavV2.f186094g.setVisibility(8);
        LinearLayout linearLayout = talkRoomPopupNavV2.f186093f;
        if (linearLayout != null) {
            linearLayout.setBackgroundResource(R.drawable.bce);
        }
        this.f367723e.setListener(null);
    }
}
