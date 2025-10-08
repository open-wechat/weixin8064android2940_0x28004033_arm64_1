package r74;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.jx;
import s74.m0;

/* loaded from: classes9.dex */
public final class n implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f342986a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jx f342987b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f342988c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f342989d;

    public n(String str, jx jxVar, String str2, Activity activity) {
        this.f342986a = str;
        this.f342987b = jxVar;
        this.f342988c = str2;
        this.f342989d = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f342986a;
            if (x8.K0(str2)) {
                return;
            }
            String strK = x74.d.k(this.f342987b);
            String strSa = ((m0) ((qa0.t) n0.c(qa0.t.class))).sa(strK == null ? "" : strK);
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", this.f342988c);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_thumb_path", strSa);
            intent.putExtra("Retr_Msg_thumb_url", strK);
            intent.putExtra("custom_send_text", str);
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", str2);
            oq4.l.v(this.f342989d, ".ui.transmit.MsgRetransmitUI", intent, 1001);
        }
    }
}
