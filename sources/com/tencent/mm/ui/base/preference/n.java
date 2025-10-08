package com.tencent.mm.ui.base.preference;

import android.content.DialogInterface;

/* loaded from: classes9.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EditPreference f186254d;

    public n(EditPreference editPreference) {
        this.f186254d = editPreference;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.widget.dialog.g0 g0Var = this.f186254d.M;
        if (g0Var != null) {
            g0Var.dismiss();
        }
    }
}
