package com.tencent.mm.chatroom.ui;

import com.tencent.mm.pluginsdk.ui.applet.ContactListExpandPreference;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ List f61301d;

    /* renamed from: e */
    public final /* synthetic */ k f61302e;

    public j(k kVar, List list) {
        this.f61302e = kVar;
        this.f61301d = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        k kVar = this.f61302e;
        ChatroomInfoUI chatroomInfoUI = kVar.f61326d;
        int i16 = chatroomInfoUI.D;
        ChatroomInfoUI chatroomInfoUI2 = kVar.f61326d;
        if (i16 <= 1) {
            ((com.tencent.mm.ui.base.preference.h0) chatroomInfoUI.f60767i).m("del_selector_btn", true);
            ContactListExpandPreference contactListExpandPreference = chatroomInfoUI2.f60775t;
            contactListExpandPreference.a0(true);
            contactListExpandPreference.b0(false);
            contactListExpandPreference.d0(false);
        } else {
            ContactListExpandPreference contactListExpandPreference2 = chatroomInfoUI.f60775t;
            contactListExpandPreference2.a0(true);
            contactListExpandPreference2.b0(chatroomInfoUI2.g7());
            contactListExpandPreference2.d0(false);
        }
        ContactListExpandPreference contactListExpandPreference3 = chatroomInfoUI2.f60775t;
        String str = chatroomInfoUI2.B;
        boolean z16 = chatroomInfoUI2.f60770o;
        xp4.d2 d2Var = new xp4.d2() { // from class: com.tencent.mm.chatroom.ui.j$$a
            @Override // xp4.d2
            public final void a() {
                final j jVar = this.f61303a;
                jVar.getClass();
                ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.chatroom.ui.j$$c
                    @Override // java.lang.Runnable
                    public final void run() {
                        j jVar2 = jVar;
                        jVar2.getClass();
                        xp4.u1.L = xp4.u1.K;
                        k kVar2 = jVar2.f61302e;
                        ChatroomInfoUI chatroomInfoUI3 = kVar2.f61326d;
                        boolean z17 = ChatroomInfoUI.Y;
                        chatroomInfoUI3.p7();
                        ChatroomInfoUI chatroomInfoUI4 = kVar2.f61326d;
                        chatroomInfoUI4.k7();
                        chatroomInfoUI4.c7();
                    }
                });
            }
        };
        zw.f fVar = contactListExpandPreference3.L;
        if (fVar != null) {
            xp4.t1 t1Var = (xp4.t1) fVar;
            t1Var.f426123j = str;
            List arrayList = this.f61301d;
            if (arrayList == null) {
                arrayList = new ArrayList(0);
            }
            xp4.u1 u1Var = t1Var.f426119f;
            u1Var.f426152z = true;
            u1Var.f426135f = arrayList;
            u1Var.F = z16;
            u1Var.f426134e = d2Var;
            t1Var.a(str);
        }
        chatroomInfoUI2.f60775t.c0(true);
        chatroomInfoUI2.getListView().postOnAnimation(new Runnable() { // from class: com.tencent.mm.chatroom.ui.j$$b
            @Override // java.lang.Runnable
            public final void run() {
                k kVar2 = this.f61304d.f61302e;
                kVar2.f61326d.getListView().smoothScrollToPositionFromTop(((com.tencent.mm.ui.base.preference.h0) kVar2.f61326d.f60767i).o("roominfo_contact_anchor"), 0, 0);
            }
        });
    }
}
