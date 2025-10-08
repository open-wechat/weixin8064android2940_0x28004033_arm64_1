package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ SwitchRealnameVerifyModeUI f169475d;

    public t0(SwitchRealnameVerifyModeUI switchRealnameVerifyModeUI) {
        this.f169475d = switchRealnameVerifyModeUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f169475d.finish();
    }
}
