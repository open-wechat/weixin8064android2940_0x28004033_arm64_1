package com.tencent.mm.plugin.announcement;

import com.tencent.mm.autogen.mmdata.rpt.ViewRoomDescStruct;
import nt0.b2;

/* loaded from: classes7.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ChatroomNoticeUI f70358d;

    public j(ChatroomNoticeUI chatroomNoticeUI) {
        this.f70358d = chatroomNoticeUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        long j16;
        int i16 = ChatroomNoticeUI.f70316y0;
        ChatroomNoticeUI chatroomNoticeUI = this.f70358d;
        chatroomNoticeUI.j7(4);
        int intExtra = chatroomNoticeUI.getIntent().getIntExtra("from_scene", 0);
        ViewRoomDescStruct viewRoomDescStruct = new ViewRoomDescStruct();
        viewRoomDescStruct.f58706d = viewRoomDescStruct.b("ChatName", chatroomNoticeUI.L, true);
        viewRoomDescStruct.f58709g = b2.G(chatroomNoticeUI.L) ? 0L : 1L;
        viewRoomDescStruct.f58708f = chatroomNoticeUI.N;
        viewRoomDescStruct.f58711i = viewRoomDescStruct.b("NoticeId", "" + chatroomNoticeUI.V, true);
        if (chatroomNoticeUI.Q) {
            j16 = 1;
        } else {
            j16 = chatroomNoticeUI.R ? 2 : 3;
        }
        viewRoomDescStruct.f58707e = j16;
        viewRoomDescStruct.f58712j = chatroomNoticeUI.h7() ? 0L : 1L;
        viewRoomDescStruct.f58710h = intExtra;
        viewRoomDescStruct.k();
        chatroomNoticeUI.runOnUiThread(new i(this));
    }
}
