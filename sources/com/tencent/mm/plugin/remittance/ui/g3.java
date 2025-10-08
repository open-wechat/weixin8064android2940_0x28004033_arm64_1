package com.tencent.mm.plugin.remittance.ui;

import android.content.Intent;

/* loaded from: classes10.dex */
public class g3 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ h3 f148419a;

    public g3(h3 h3Var) {
        this.f148419a = h3Var;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            Intent intent = new Intent();
            h3 h3Var = this.f148419a;
            intent.putExtra(oa.b.TRANSACTION_ID, h3Var.f148431b.Z);
            RemittanceDetailUI remittanceDetailUI = h3Var.f148431b;
            intent.putExtra("transfer_id", remittanceDetailUI.f148066x0);
            intent.putExtra("receiver_name", remittanceDetailUI.f148060u1);
            intent.putExtra("resend_msg_from_flag", 3);
            intent.putExtra("is_open_im", remittanceDetailUI.f148072z1 ? 1 : 0);
            remittanceDetailUI.getClass();
            oq4.l.j(remittanceDetailUI, "remittance", ".ui.RemittanceResendMsgUI", intent, null);
        }
    }
}
