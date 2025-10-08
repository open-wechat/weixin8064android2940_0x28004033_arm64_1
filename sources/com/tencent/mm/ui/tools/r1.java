package com.tencent.mm.ui.tools;

import android.content.DialogInterface;

/* loaded from: classes3.dex */
public class r1 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CropImageNewUI f197382d;

    public r1(CropImageNewUI cropImageNewUI) {
        this.f197382d = cropImageNewUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Throwable {
        CropImageNewUI.M6(this.f197382d, false);
    }
}
