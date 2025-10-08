package com.tencent.mm.pluginsdk.ui.tools;

import android.content.DialogInterface;
import android.content.pm.ResolveInfo;

/* loaded from: classes6.dex */
public class p implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ AppChooserUI f181378d;

    public p(AppChooserUI appChooserUI) {
        this.f181378d = appChooserUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ResolveInfo resolveInfo;
        AppChooserUI appChooserUI = this.f181378d;
        com.tencent.mm.pluginsdk.ui.otherway.v vVar = appChooserUI.B;
        if (vVar == null || (resolveInfo = vVar.f180591d) == null) {
            return;
        }
        appChooserUI.O6(-1, resolveInfo.activityInfo.packageName, false);
    }
}
