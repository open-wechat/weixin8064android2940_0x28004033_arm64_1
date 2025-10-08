package com.tencent.mm.plugin.record.ui;

import android.content.DialogInterface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class k0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l0 f146207d;

    public k0(l0 l0Var) {
        this.f146207d = l0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        m2.j("MicroMsg.RecordMsgDetailUI", "revoke history alert: click i know", null);
        RecordMsgDetailUI.this.finish();
    }
}
