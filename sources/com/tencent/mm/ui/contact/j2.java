package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes.dex */
public class j2 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ContactRemarkInfoModUI f194035d;

    public j2(ContactRemarkInfoModUI contactRemarkInfoModUI) {
        this.f194035d = contactRemarkInfoModUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ContactRemarkInfoModUI contactRemarkInfoModUI = this.f194035d;
        contactRemarkInfoModUI.T6(1L);
        ContactRemarkInfoModUI.K6(contactRemarkInfoModUI);
    }
}
