package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class fc implements DialogInterface.OnClickListener {
    public fc(VoipAddressUI voipAddressUI) {
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
    }
}
