package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class ig implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f187548e;

    public ig(mg mgVar, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelbase.i iVar) {
        this.f187547d = i8Var;
        this.f187548e = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.RevokeMsgComponent", "cancel revoke msg:%s", Long.valueOf(this.f187547d.P0()));
        this.f187548e.e();
    }
}
