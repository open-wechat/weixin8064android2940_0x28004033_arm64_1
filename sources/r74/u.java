package r74;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import f74.u4;
import gf5.kb0;
import s74.m0;

/* loaded from: classes9.dex */
public final class u implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f343003a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kb0 f343004b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f343005c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f343006d;

    public u(String str, kb0 kb0Var, String str2, Activity activity) {
        this.f343003a = str;
        this.f343004b = kb0Var;
        this.f343005c = str2;
        this.f343006d = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f343003a;
            if (x8.K0(str2)) {
                return;
            }
            qa0.t tVar = (qa0.t) n0.c(qa0.t.class);
            kb0 kb0Var = this.f343004b;
            String strSa = ((m0) tVar).sa(u4.d(kb0Var));
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", this.f343005c);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_thumb_path", strSa);
            intent.putExtra("Retr_Msg_thumb_url", u4.d(kb0Var));
            intent.putExtra("custom_send_text", str);
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", str2);
            oq4.l.v(this.f343006d, ".ui.transmit.MsgRetransmitUI", intent, 1001);
        }
    }
}
