package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;
import android.os.Bundle;

/* loaded from: classes10.dex */
public class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.wallet_core.h f169469d;

    /* renamed from: e */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169470e;

    public s0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI, com.tencent.mm.wallet_core.h hVar) {
        this.f169470e = switchRealnameVerifyModeUI;
        this.f169469d = hVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Bundle bundle = this.f169469d.f200444c;
        bundle.putInt("real_name_verify_mode", 3);
        bundle.putString("verify_card_flag", "1");
        com.tencent.mm.wallet_core.a.d(this.f169470e, bundle);
    }
}
