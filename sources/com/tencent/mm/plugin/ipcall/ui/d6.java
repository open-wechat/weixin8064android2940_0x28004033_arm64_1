package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;

/* loaded from: classes13.dex */
public class d6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l6 f134311d;

    public d6(l6 l6Var) {
        this.f134311d = l6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        l6 l6Var = this.f134311d;
        l6Var.f134449w.finish();
        l6Var.f134449w = null;
    }
}
