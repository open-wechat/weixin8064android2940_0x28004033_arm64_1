package com.tencent.mm.chatroom.ui;

import android.view.MenuItem;
import com.tencent.mm.autogen.events.TalkRoomServerEvent;

/* loaded from: classes7.dex */
public class x implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61611d;

    public x(ChatroomInfoUI chatroomInfoUI) {
        this.f61611d = chatroomInfoUI;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) throws Throwable {
        com.tencent.mm.storage.e2 e2Var;
        ChatroomInfoUI chatroomInfoUI = this.f61611d;
        if (i16 != 0) {
            chatroomInfoUI.b7(4L);
            return;
        }
        chatroomInfoUI.b7(3L);
        ChatroomInfoUI.N6(chatroomInfoUI, false);
        chatroomInfoUI.getClass();
        TalkRoomServerEvent talkRoomServerEvent = new TalkRoomServerEvent();
        talkRoomServerEvent.f52222g.f213549a = true;
        talkRoomServerEvent.e();
        boolean z16 = !com.tencent.mm.sdk.platformtools.x8.K0(chatroomInfoUI.B) && chatroomInfoUI.B.equals(talkRoomServerEvent.f52223h.f213620a);
        if (!z16 && chatroomInfoUI.C && (e2Var = chatroomInfoUI.G) != null && e2Var.J0().size() > 2) {
            chatroomInfoUI.Y6(0, "");
        } else {
            chatroomInfoUI.X6(z16, "");
        }
    }
}
