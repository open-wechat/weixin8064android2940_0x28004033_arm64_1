package com.tencent.mm.chatroom.ui;

import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import java.util.List;

/* loaded from: classes7.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f61265d;

    /* renamed from: e */
    public final /* synthetic */ i f61266e;

    public h(i iVar, List list) {
        this.f61266e = iVar;
        this.f61265d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        i iVar = this.f61266e;
        ChatroomInfoUI chatroomInfoUI = iVar.f61286d;
        if (chatroomInfoUI.D <= 1) {
            ((com.tencent.mm.ui.base.preference.h0) chatroomInfoUI.f60767i).m("del_selector_btn", true);
            ContactListExpandPreference contactListExpandPreference = iVar.f61286d.f60775t;
            contactListExpandPreference.a0(true);
            contactListExpandPreference.b0(false);
            contactListExpandPreference.d0(false);
        } else {
            ContactListExpandPreference contactListExpandPreference2 = chatroomInfoUI.f60775t;
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(iVar.f61286d.g7());
            contactListExpandPreference2.d0(false);
        }
        ChatroomInfoUI chatroomInfoUI2 = iVar.f61286d;
        chatroomInfoUI2.f60775t.W(chatroomInfoUI2.B, this.f61265d, chatroomInfoUI2.f60770o);
        iVar.f61286d.f60775t.c0(true);
    }
}
