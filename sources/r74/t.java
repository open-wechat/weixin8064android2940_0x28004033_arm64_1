package r74;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes.dex */
public final class t implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f343000a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f343001b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Activity f343002c;

    public t(String str, String str2, Activity activity) {
        this.f343000a = str;
        this.f343001b = str2;
        this.f343002c = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f343000a;
            if (x8.K0(str2)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", this.f343001b);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("custom_send_text", str);
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", str2);
            oq4.l.v(this.f343002c, ".ui.transmit.MsgRetransmitUI", intent, 1006);
        }
    }
}
