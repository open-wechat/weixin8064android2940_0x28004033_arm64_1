package com.tencent.mm.plugin.remittance.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class o implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a0 f148540d;

    public o(a0 a0Var) {
        this.f148540d = a0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        z zVar = this.f148540d.f148305b;
        if (zVar != null) {
            zVar.onCancel();
        }
    }
}
