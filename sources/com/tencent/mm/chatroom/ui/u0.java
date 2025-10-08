package com.tencent.mm.chatroom.ui;

import com.tencent.mm.autogen.mmdata.rpt.DismissedChatroomInfoReportStruct;

/* loaded from: classes7.dex */
public class u0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f61547d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ChatroomInfoUI f61548e;

    public u0(ChatroomInfoUI chatroomInfoUI, long j16) {
        this.f61548e = chatroomInfoUI;
        this.f61547d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        DismissedChatroomInfoReportStruct dismissedChatroomInfoReportStruct = new DismissedChatroomInfoReportStruct();
        long j16 = this.f61547d;
        dismissedChatroomInfoReportStruct.f53130e = j16;
        ChatroomInfoUI chatroomInfoUI = this.f61548e;
        dismissedChatroomInfoReportStruct.f53129d = dismissedChatroomInfoReportStruct.b("roomUsername", chatroomInfoUI.B, true);
        dismissedChatroomInfoReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChatroomInfoUI", "24182 action = " + j16 + ",UserRole = 0,mRoomId = " + chatroomInfoUI.B, null);
    }
}
