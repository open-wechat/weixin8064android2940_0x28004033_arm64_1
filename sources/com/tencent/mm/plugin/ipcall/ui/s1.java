package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class s1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ IPCallDialUI f134528d;

    public s1(IPCallDialUI iPCallDialUI) {
        this.f134528d = iPCallDialUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        this.f134528d.finish();
    }
}
