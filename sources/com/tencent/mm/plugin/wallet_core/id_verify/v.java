package com.tencent.mm.plugin.wallet_core.id_verify;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class v implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ RealnameDialogActivity f169497d;

    public v(RealnameDialogActivity realnameDialogActivity) {
        this.f169497d = realnameDialogActivity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f169497d.finish();
    }
}
