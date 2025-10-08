package com.tencent.mm.ui.contact;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class t6 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ dv0.j0 f194245d;

    public t6(OnlyChatContactMgrUI onlyChatContactMgrUI, dv0.j0 j0Var) {
        this.f194245d = j0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.n().f345592b.d(this.f194245d);
    }
}
