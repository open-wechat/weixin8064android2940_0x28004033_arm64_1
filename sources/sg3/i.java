package sg3;

import android.content.res.Resources;
import android.view.animation.Animation;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;

/* loaded from: classes13.dex */
public class i implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Animation f356027a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356028b;

    public i(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI, Animation animation) {
        this.f356028b = facingCreateChatRoomAllInOneUI;
        this.f356027a = animation;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws Resources.NotFoundException {
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356028b;
        facingCreateChatRoomAllInOneUI.f145547o.b();
        facingCreateChatRoomAllInOneUI.f145547o.startAnimation(this.f356027a);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
