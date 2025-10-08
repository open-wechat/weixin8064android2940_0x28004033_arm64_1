package lb1;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes8.dex */
public final class i3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f297155d;

    public i3(k3 k3Var) {
        this.f297155d = k3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "cancel to verify sms", null);
        dialogInterface.dismiss();
        k3 k3Var = this.f297155d;
        k3Var.g();
        k3.a(k3Var, "user cancel");
        View view = k3Var.f297206f;
        if (view != null) {
            view.post(new b3(k3Var));
        }
    }
}
