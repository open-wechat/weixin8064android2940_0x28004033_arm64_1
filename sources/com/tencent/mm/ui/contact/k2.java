package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class k2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194050d;

    public k2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194050d = contactRemarkInfoModUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194050d;
        contactRemarkInfoModUI.T6(2L);
        contactRemarkInfoModUI.S6();
        contactRemarkInfoModUI.finish();
    }
}
