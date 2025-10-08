package com.tencent.mm.chatroom.ui;

import com.tencent.mm.autogen.mmdata.rpt.DismissChatroomReportStruct;

/* loaded from: classes4.dex */
public class p3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f61449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f61450e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ManageChatroomUI f61451f;

    public p3(ManageChatroomUI manageChatroomUI, long j16, long j17) {
        this.f61451f = manageChatroomUI;
        this.f61449d = j16;
        this.f61450e = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        DismissChatroomReportStruct dismissChatroomReportStruct = new DismissChatroomReportStruct();
        long j16 = this.f61449d;
        dismissChatroomReportStruct.f53127f = j16;
        long j17 = this.f61450e;
        dismissChatroomReportStruct.f53128g = j17;
        ManageChatroomUI manageChatroomUI = this.f61451f;
        dismissChatroomReportStruct.f53126e = manageChatroomUI.f60860q;
        dismissChatroomReportStruct.f53125d = dismissChatroomReportStruct.b("roomUsername", manageChatroomUI.f60859p, true);
        dismissChatroomReportStruct.k();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ManageChatroomUI", "24180 action = " + j16 + ",code = " + j17 + ",mMembersCount = " + manageChatroomUI.f60860q + ",mRoomId = " + manageChatroomUI.f60859p, null);
    }
}
