package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes10.dex */
public class c4 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ dv0.q0 f134298d;

    public c4(d4 d4Var, dv0.q0 q0Var) {
        this.f134298d = q0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f134298d);
    }
}
