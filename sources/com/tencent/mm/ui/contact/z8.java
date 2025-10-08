package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class z8 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ xp4.d4 f194333d;

    public z8(SayHiEditUI sayHiEditUI, xp4.d4 d4Var) {
        this.f194333d = d4Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        xp4.d4 d4Var = this.f194333d;
        if (d4Var.f425940y != null) {
            rg0.j1.d().d(d4Var.f425940y);
        }
    }
}
