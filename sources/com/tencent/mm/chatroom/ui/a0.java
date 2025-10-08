package com.tencent.mm.chatroom.ui;

import android.widget.CheckBox;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class a0 implements b1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ boolean f61081a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61082b;

    public a0(ChatroomInfoUI chatroomInfoUI, boolean z16) {
        this.f61082b = chatroomInfoUI;
        this.f61081a = z16;
    }

    @Override // com.tencent.mm.chatroom.ui.b1
    public void a(CheckBox checkBox) {
        checkBox.setOnClickListener(new z(this));
        checkBox.setChecked(this.f61082b.f60766h);
    }

    @Override // com.tencent.mm.chatroom.ui.b1
    public void b(CheckBox checkBox) throws Throwable {
        com.tencent.mm.storage.e2 e2Var;
        boolean zIsChecked = checkBox.isChecked();
        ChatroomInfoUI chatroomInfoUI = this.f61082b;
        if (zIsChecked) {
            if (!chatroomInfoUI.C || (e2Var = chatroomInfoUI.G) == null || e2Var.J0().size() <= 2) {
                chatroomInfoUI.X6(this.f61081a, chatroomInfoUI.getResources().getString(R.string.hqk));
                return;
            } else {
                chatroomInfoUI.Y6(0, chatroomInfoUI.getResources().getString(R.string.hqk));
                return;
            }
        }
        String str = chatroomInfoUI.B;
        chatroomInfoUI.i7();
        com.tencent.mm.roomsdk.model.factory.a aVarA = ((r80.e) ((s80.e) bv4.n0.c(s80.e.class))).aa(str).a(str, false);
        chatroomInfoUI.U = aVarA;
        aVarA.f181771d = new g0(chatroomInfoUI);
        aVarA.b();
    }
}
