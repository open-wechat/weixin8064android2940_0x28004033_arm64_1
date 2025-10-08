package cl3;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.plugin.repairer.ui.RepairerChatroomDebugUI;

/* loaded from: classes.dex */
public final class c0 implements ns4.b {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RepairerChatroomDebugUI f24775a;

    public c0(RepairerChatroomDebugUI repairerChatroomDebugUI) {
        this.f24775a = repairerChatroomDebugUI;
    }

    @Override // ns4.b
    public final void a(int i16, int i17, String str, ns4.b bVar) {
        RepairerChatroomDebugUI repairerChatroomDebugUI = this.f24775a;
        if (i16 == 0 && i17 == 0) {
            Toast.makeText((Context) repairerChatroomDebugUI, (CharSequence) "GetChatRoomInfo\u6210\u529f", 0).show();
        } else {
            Toast.makeText((Context) repairerChatroomDebugUI, (CharSequence) "GetChatRoomInfo\u5931\u8d25", 0).show();
        }
    }
}
