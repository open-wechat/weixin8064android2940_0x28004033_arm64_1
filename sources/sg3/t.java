package sg3;

import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.ui.widget.dialog.s1;

/* loaded from: classes13.dex */
public class t implements s1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356039a;

    public t(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356039a = facingCreateChatRoomAllInOneUI;
    }

    @Override // com.tencent.mm.ui.widget.dialog.s1
    public void a(boolean z16, String str, boolean z17) {
        if (z16) {
            return;
        }
        this.f356039a.finish();
    }
}
