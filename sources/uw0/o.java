package uw0;

import android.content.DialogInterface;
import com.tencent.mm.msgsubscription.ui.SubscribeMsgDetailUI;

/* loaded from: classes9.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.g0 f376344d;

    public o(SubscribeMsgDetailUI subscribeMsgDetailUI, com.tencent.mm.ui.widget.dialog.g0 g0Var) {
        this.f376344d = g0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f376344d.dismiss();
    }
}
