package com.tencent.mm.chatroom.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;

/* loaded from: classes13.dex */
public class m3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.c4 f61377d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f61378e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ n3 f61379f;

    public m3(n3 n3Var, com.tencent.mm.ui.widget.dialog.c4 c4Var, int i16) {
        this.f61379f = n3Var;
        this.f61377d = c4Var;
        this.f61378e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        n3 n3Var = this.f61379f;
        com.tencent.mm.ui.widget.dialog.c4 c4Var = this.f61377d;
        if (c4Var != null && (context = n3Var.f61405a) != null && (context instanceof Activity) && !((Activity) context).isDestroyed()) {
            c4Var.cancel();
        }
        i3 i3Var = (i3) n3Var.f61406b;
        i3Var.getClass();
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        j3 j3Var = i3Var.f61290a;
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(j3Var.f61312d.f60859p);
        int i16 = (int) (e2VarG0.field_chatroomStatus | 2);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "dealDelChatroomBtn, state = " + i16, null);
        e2VarG0.field_chatroomStatus = i16;
        nt0.s1.L(e2VarG0);
        Intent intent = new Intent();
        intent.putExtra("dismiss_chatroom", true);
        ManageChatroomUI manageChatroomUI = j3Var.f61312d;
        manageChatroomUI.setResult(-1, intent);
        manageChatroomUI.N6(4L, this.f61378e);
        manageChatroomUI.finish();
    }
}
