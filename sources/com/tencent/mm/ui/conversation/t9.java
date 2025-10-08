package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;

/* loaded from: classes7.dex */
public final class t9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f195226d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195227e;

    public t9(String str, OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f195226d = str;
        this.f195227e = openImKefuServiceConversationFmUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f195227e;
        com.tencent.mm.storage.p3 p3Var = openImKefuServiceConversationFmUI.f194484i;
        String str = this.f195226d;
        com.tencent.mm.ui.report.e0.a(4, str, p3Var);
        openImKefuServiceConversationFmUI.getClass();
        ((ox0.t1) ((mx0.y) bv4.n0.c(mx0.y.class))).da(str, new w9(openImKefuServiceConversationFmUI));
    }
}
