package tw4;

import android.view.animation.Animation;
import com.tencent.mm.ui.base.TalkRoomPopupNav;

/* loaded from: classes7.dex */
public class h9 implements Animation.AnimationListener {

    /* renamed from: a */
    public final /* synthetic */ TalkRoomPopupNav f367678a;

    public h9(TalkRoomPopupNav talkRoomPopupNav) {
        this.f367678a = talkRoomPopupNav;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        TalkRoomPopupNav talkRoomPopupNav = this.f367678a;
        talkRoomPopupNav.f186107w = null;
        talkRoomPopupNav.f186094g.setVisibility(8);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
