package com.tencent.mm.app.plugin;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.ui.widget.dialog.t1;

/* loaded from: classes.dex */
public class d0 implements t1 {

    /* renamed from: a */
    public final /* synthetic */ Bundle f51049a;

    public d0(URISpanHandlerSet.TransferUriSpanHandler transferUriSpanHandler, Bundle bundle) {
        this.f51049a = bundle;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        if (z16) {
            Bundle bundle = this.f51049a;
            String string = bundle.getString(oa.b.TRANSACTION_ID);
            String string2 = bundle.getString("transfer_id");
            String string3 = bundle.getString("receiver_name");
            Intent intent = new Intent();
            intent.putExtra(oa.b.TRANSACTION_ID, string);
            intent.putExtra("transfer_id", string2);
            intent.putExtra("receiver_name", string3);
            intent.putExtra("resend_msg_from_flag", 3);
            intent.putExtra("is_open_im", bundle.getInt("is_open_im"));
            oq4.l.j(a3.f181960a, "remittance", ".ui.RemittanceResendMsgUI", intent, null);
        }
    }
}
