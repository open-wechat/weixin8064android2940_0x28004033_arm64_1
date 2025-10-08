package com.tencent.mm.plugin.setting.ui.setting;

import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class af implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lp3.w f151386d;

    public af(bf bfVar, lp3.w wVar) {
        this.f151386d = wVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f151386d);
    }
}
