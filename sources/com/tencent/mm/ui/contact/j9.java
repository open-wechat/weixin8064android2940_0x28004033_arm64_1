package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class j9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f194044d;

    public j9(SelectContactUI selectContactUI) {
        this.f194044d = selectContactUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f194044d.I1 = false;
    }
}
