package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ub implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ b45.e2 f190234d;

    public ub(vb vbVar, b45.e2 e2Var) {
        this.f190234d = e2Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        this.f190234d.f12042c = true;
    }
}
