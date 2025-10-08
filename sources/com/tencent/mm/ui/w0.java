package com.tencent.mm.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class w0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandNotifySettingsUI f197794d;

    public w0(AppBrandNotifySettingsUI appBrandNotifySettingsUI) {
        this.f197794d = appBrandNotifySettingsUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f197794d.finish();
    }
}
