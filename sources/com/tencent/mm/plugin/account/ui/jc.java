package com.tencent.mm.plugin.account.ui;

import android.content.DialogInterface;

/* loaded from: classes11.dex */
public class jc implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ tc f69639d;

    public jc(tc tcVar) {
        this.f69639d = tcVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f69639d.f69839d.finish();
        vz0.m0.a(vz0.l0.NONE);
    }
}
