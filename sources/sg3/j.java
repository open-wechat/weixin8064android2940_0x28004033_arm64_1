package sg3;

import android.view.animation.Animation;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.plugin.pwdgroup.ui.widget.MMKeyBoardView;

/* loaded from: classes13.dex */
public class j implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356029a;

    public j(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356029a = facingCreateChatRoomAllInOneUI;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) {
        MMKeyBoardView mMKeyBoardView = this.f356029a.f145552s;
        if (mMKeyBoardView != null) {
            mMKeyBoardView.setKeyBoardEnable(true);
        }
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
