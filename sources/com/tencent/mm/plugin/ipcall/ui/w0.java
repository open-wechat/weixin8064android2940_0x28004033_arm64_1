package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class w0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallContactUI f134580d;

    public w0(IPCallContactUI iPCallContactUI) {
        this.f134580d = iPCallContactUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f134580d.finish();
    }
}
