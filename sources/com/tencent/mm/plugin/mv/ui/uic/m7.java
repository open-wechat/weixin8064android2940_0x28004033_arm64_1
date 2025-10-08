package com.tencent.mm.plugin.mv.ui.uic;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import wq4.i72;

/* loaded from: classes9.dex */
public final class m7 implements com.tencent.mm.ui.widget.dialog.g {

    /* renamed from: a */
    public final /* synthetic */ q7 f142480a;

    /* renamed from: b */
    public final /* synthetic */ String f142481b;

    /* renamed from: c */
    public final /* synthetic */ String f142482c;

    /* renamed from: d */
    public final /* synthetic */ kotlin.jvm.internal.h0 f142483d;

    /* renamed from: e */
    public final /* synthetic */ xa3.u f142484e;

    /* renamed from: f */
    public final /* synthetic */ i72 f142485f;

    public m7(q7 q7Var, String str, String str2, kotlin.jvm.internal.h0 h0Var, xa3.u uVar, i72 i72Var) {
        this.f142480a = q7Var;
        this.f142481b = str;
        this.f142482c = str2;
        this.f142483d = h0Var;
        this.f142484e = uVar;
        this.f142485f = i72Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.g
    public final void a(boolean z16, String str, int i16) {
        g8 g8Var;
        q7 q7Var = this.f142480a;
        if (!z16 && (g8Var = q7Var.f142573d) != null) {
            g8Var.a(System.currentTimeMillis(), 1, "2", 10, null);
        }
        if (z16) {
            String str2 = this.f142481b;
            if (x8.K0(str2)) {
                return;
            }
            Intent intent = new Intent();
            intent.putExtra("Retr_Msg_Type", 2);
            intent.putExtra("content_type_forward_to_wework", 11);
            intent.putExtra("Retr_Msg_content", this.f142482c);
            intent.putExtra("Multi_Retr", true);
            intent.putExtra("Retr_go_to_chattingUI", false);
            intent.putExtra("Retr_show_success_tips", true);
            intent.putExtra("Retr_Msg_thumb_path", (String) this.f142483d.f292782d);
            intent.putExtra("custom_send_text", str);
            intent.putExtra("Retr_MsgQuickShare", true);
            intent.putExtra("Select_Conv_User", str2);
            Activity context = q7Var.getContext();
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            oq4.l.w((MMActivity) context, ".ui.transmit.MsgRetransmitUI", intent, 1, new l7(this.f142484e, q7Var, str2, this.f142485f));
        }
    }
}
