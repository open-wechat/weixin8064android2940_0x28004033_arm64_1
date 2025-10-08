package lb1;

import android.content.DialogInterface;

/* loaded from: classes8.dex */
public final class a3 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k3 f297087d;

    public a3(k3 k3Var) {
        this.f297087d = k3Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.PhoneNumberVerifyCodeDialog", "verify code is error, do send the right code", null);
        k3.d(this.f297087d);
    }
}
