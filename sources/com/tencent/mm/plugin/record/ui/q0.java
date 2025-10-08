package com.tencent.mm.plugin.record.ui;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class q0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ r0 f146244d;

    public q0(r0 r0Var) {
        this.f146244d = r0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        RecordMsgDetailUI.X6(this.f146244d.f146250d.f146257e);
        dialogInterface.dismiss();
    }
}
