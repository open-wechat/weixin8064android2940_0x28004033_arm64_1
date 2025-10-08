package com.tencent.mm.plugin.exdevice.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class w2 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ExdeviceFollowsUI f94166d;

    public w2(ExdeviceFollowsUI exdeviceFollowsUI) {
        this.f94166d = exdeviceFollowsUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        tv1.j jVar = this.f94166d.f93732f;
        if (jVar != null) {
            rg0.j1.d().d(jVar);
        }
        dialogInterface.dismiss();
    }
}
