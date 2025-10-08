package com.tencent.mm.chatroom.ui;

import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;

/* loaded from: classes7.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61591d;

    public w0(ChatroomInfoUI chatroomInfoUI) {
        this.f61591d = chatroomInfoUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        ChatroomInfoUI chatroomInfoUI = this.f61591d;
        com.tencent.mm.storage.e2 e2VarG0 = f2VarA.G0(chatroomInfoUI.B);
        chatroomInfoUI.G = e2VarG0;
        if (e2VarG0 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomInfoUI", "member is null", null);
            return;
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(e2VarG0.field_roomowner)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.ChatroomInfoUI", "roomowner is null", null);
            return;
        }
        chatroomInfoUI.f60771p.sendEmptyMessage(0);
        chatroomInfoUI.C = chatroomInfoUI.G.field_roomowner.equals(nt0.w1.s());
        if (chatroomInfoUI.f60765g) {
            return;
        }
        ContactListExpandPreference contactListExpandPreference = chatroomInfoUI.f60775t;
        String str = chatroomInfoUI.G.field_roomowner;
        zw.f fVar = contactListExpandPreference.L;
        if (fVar != null) {
            ((xp4.t1) fVar).f426119f.D = str;
        }
    }

    public String toString() {
        return super.toString() + "|onNotifyChange";
    }
}
