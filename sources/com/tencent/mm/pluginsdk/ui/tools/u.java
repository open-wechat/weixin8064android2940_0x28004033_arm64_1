package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class u implements DialogInterface.OnDismissListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181449d;

    public u(AppChooserUI appChooserUI) {
        this.f181449d = appChooserUI;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        this.f181449d.finish();
    }
}
