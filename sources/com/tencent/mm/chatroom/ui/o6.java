package com.tencent.mm.chatroom.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes7.dex */
public class o6 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q6 f61433d;

    public o6(q6 q6Var) {
        this.f61433d = q6Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        q6 q6Var = this.f61433d;
        q6Var.f61484a.f60916r = true;
        Intent intent = new Intent();
        intent.putExtra("Chat_User", q6Var.f61484a.f60910i.h1());
        intent.addFlags(67108864);
        oq4.l.u(q6Var.f61484a, ".ui.chatting.ChattingUI", intent, null);
    }
}
