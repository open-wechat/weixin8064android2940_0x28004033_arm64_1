package sg3;

import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import yt4.l0;

/* loaded from: classes13.dex */
public class c implements l0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356021a;

    public c(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356021a = facingCreateChatRoomAllInOneUI;
    }

    @Override // yt4.l0
    public void onOp(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356021a;
        if (!zBooleanValue) {
            facingCreateChatRoomAllInOneUI.finish();
            return;
        }
        ru0.e eVar = facingCreateChatRoomAllInOneUI.f145540e;
        if (eVar != null) {
            ((ru0.p) eVar).i(facingCreateChatRoomAllInOneUI.f145558x0, true);
        }
    }
}
