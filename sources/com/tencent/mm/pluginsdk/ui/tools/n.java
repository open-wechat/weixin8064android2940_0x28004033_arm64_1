package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class n implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181331d;

    public n(AppChooserUI appChooserUI) {
        this.f181331d = appChooserUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        AppChooserUI appChooserUI = this.f181331d;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = appChooserUI.B;
        if (vVar == null || vVar.f180591d == null) {
            return;
        }
        rg0.j1.u().d().w(AppChooserUI.L6(274528, appChooserUI.H, appChooserUI.f180912u), appChooserUI.B.f180591d.activityInfo.packageName);
        f.j(appChooserUI.H, appChooserUI.f180912u);
        appChooserUI.O6(-1, appChooserUI.B.f180591d.activityInfo.packageName, true);
    }
}
