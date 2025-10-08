package com.tencent.mm.ui.chatting.component;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class yf implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188381d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.modelbase.i f188382e;

    public yf(bg bgVar, com.tencent.mm.storage.i8 i8Var, com.tencent.mm.modelbase.i iVar) {
        this.f188381d = i8Var;
        this.f188382e = iVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RemittanceRevokeComponent", "cancel revoke msg:%d", Long.valueOf(this.f188381d.getMsgId()));
        this.f188382e.e();
    }
}
