package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;

/* loaded from: classes7.dex */
public final class j9 implements DialogInterface.OnCancelListener {

    /* renamed from: d */
    public final /* synthetic */ k9 f194888d;

    public j9(k9 k9Var) {
        this.f194888d = k9Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OpenImKefuServiceConversationUI", "startKefuChatting loading cancel", null);
        this.f194888d.f194908a = true;
    }
}
