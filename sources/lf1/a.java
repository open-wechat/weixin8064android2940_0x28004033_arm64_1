package lf1;

import android.app.Activity;
import android.content.Intent;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.x8;
import gf5.jx;
import oq4.l;
import qa0.t;
import s74.m0;

/* loaded from: classes9.dex */
public final class a implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f298021a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ jx f298022b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f298023c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f298024d;

    public a(String str, jx jxVar, String str2, Activity activity) {
        this.f298021a = str;
        this.f298022b = jxVar;
        this.f298023c = str2;
        this.f298024d = activity;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        if (z16) {
            String str2 = this.f298021a;
            if (x8.K0(str2)) {
                return;
            }
            String strK = x74.d.k(this.f298022b);
            String strSa = ((m0) ((t) n0.c(t.class))).sa(strK == null ? "" : strK);
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("Retr_Msg_content", this.f298023c);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_thumb_path", strSa);
            intent.putExtra("Retr_Msg_thumb_url", strK);
            intent.putExtra("custom_send_text", str);
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", str2);
            l.v(this.f298024d, ".ui.transmit.MsgRetransmitUI", intent, 1001);
        }
    }
}
