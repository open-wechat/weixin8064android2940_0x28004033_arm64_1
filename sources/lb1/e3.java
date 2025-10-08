package lb1;

import android.content.DialogInterface;
import android.view.View;

/* loaded from: classes8.dex */
public final class e3 implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f297115d;

    public e3(k3 k3Var) {
        this.f297115d = k3Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PhoneNumberVerifyCodeDialog", "cancel to verify sms", null);
        k3 k3Var = this.f297115d;
        k3Var.g();
        View view = k3Var.f297206f;
        if (view != null) {
            view.post(new b3(k3Var));
        }
    }
}
