package sg3;

import android.os.Message;
import com.tencent.mm.plugin.pwdgroup.ui.FacingCreateChatRoomAllInOneUI;
import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes7.dex */
public class l extends q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FacingCreateChatRoomAllInOneUI f356031a;

    public l(FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI) {
        this.f356031a = facingCreateChatRoomAllInOneUI;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        FacingCreateChatRoomAllInOneUI facingCreateChatRoomAllInOneUI = this.f356031a;
        if (i16 != 10001) {
            if (i16 != 10002) {
                return;
            }
            FacingCreateChatRoomAllInOneUI.K6(facingCreateChatRoomAllInOneUI, 1);
        } else {
            y yVar = facingCreateChatRoomAllInOneUI.B;
            if (yVar != null) {
                yVar.a(facingCreateChatRoomAllInOneUI.f145559y);
            }
        }
    }
}
