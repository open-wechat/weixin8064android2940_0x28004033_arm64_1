package sg3;

import android.content.res.Resources;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class s implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356038d;

    public s(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356038d = facingCreateChatRoomAllInOneUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() throws Resources.NotFoundException {
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356038d;
        facingCreateChatRoomAllInOneUI.f145542g = false;
        facingCreateChatRoomAllInOneUI.Q6(u.Unknow);
        return true;
    }
}
