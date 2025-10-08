package xd3;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes10.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e f422795d;

    public c(e eVar) {
        this.f422795d = eVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent();
        e eVar = this.f422795d;
        intent.putExtra(oa.b.TRANSACTION_ID, eVar.f422797e.f144003x);
        intent.putExtra("receiver_name", eVar.f422797e.T);
        intent.putExtra("resend_msg_from_flag", 1);
        oq4.l.j(eVar.f422796d, "remittance", ".ui.RemittanceResendMsgUI", intent, null);
    }
}
