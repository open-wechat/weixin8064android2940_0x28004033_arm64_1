package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class eh implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ServiceNotifySettingsUI f195443d;

    public eh(ServiceNotifySettingsUI serviceNotifySettingsUI) {
        this.f195443d = serviceNotifySettingsUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f195443d.finish();
    }
}
