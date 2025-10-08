package com.tencent.mm.ui.conversation;

import android.content.DialogInterface;
import com.tencent.mm.R;
import com.tencent.mm.ui.conversation.OpenImKefuServiceConversationUI;
import wq4.m80;
import wq4.oh5;

/* loaded from: classes7.dex */
public final class v9 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f195258d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI f195259e;

    public v9(String str, OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI) {
        this.f195258d = str;
        this.f195259e = openImKefuServiceConversationFmUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.ui.report.e0.a(2, this.f195258d, this.f195259e.f194484i);
        OpenImKefuServiceConversationUI.OpenImKefuServiceConversationFmUI openImKefuServiceConversationFmUI = this.f195259e;
        String str = this.f195258d;
        openImKefuServiceConversationFmUI.getClass();
        com.tencent.mm.storage.i8 i8VarR7 = ((com.tencent.mm.storage.k8) nt0.n8.b().v()).r7(str);
        m80 m80Var = new m80();
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        m80Var.f404751d = oh5Var;
        m80Var.f404753f = i8VarR7.P0();
        ((lv0.b0) nt0.n8.b().x()).f(new s53.h0(8, m80Var));
        openImKefuServiceConversationFmUI.f194485m = false;
        nt0.g9.h(str, new q9(openImKefuServiceConversationFmUI, tw4.e1.P(openImKefuServiceConversationFmUI.thisActivity(), openImKefuServiceConversationFmUI.getString(R.string.f46545yv), openImKefuServiceConversationFmUI.getString(R.string.f46576zq), true, true, new r9(openImKefuServiceConversationFmUI))));
        ((com.tencent.mm.storage.q3) nt0.n8.b().s()).k(this.f195258d);
        ((rd5.t0) rd5.t0.f344539d).g(u9.f195244d);
    }
}
