package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class a6 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ l6 f134279d;

    public a6(l6 l6Var) {
        this.f134279d = l6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f134279d.f134449w.finish();
    }
}
