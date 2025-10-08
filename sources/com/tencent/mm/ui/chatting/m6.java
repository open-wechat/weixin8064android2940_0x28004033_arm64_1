package com.tencent.mm.ui.chatting;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class m6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t6 f189720d;

    public m6(t6 t6Var) {
        this.f189720d = t6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        t6 t6Var = this.f189720d;
        t6Var.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingQQMailFooterHandler", "dz[initQQMailDownloadUrlAndMD5]", null);
        ot4.d.b(new q6(t6Var), "QQMailDownloadUrlAndMD5");
    }
}
