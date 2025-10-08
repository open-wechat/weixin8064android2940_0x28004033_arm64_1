package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public class d9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SeeRoomMemberUI f61204d;

    public d9(SeeRoomMemberUI seeRoomMemberUI) {
        this.f61204d = seeRoomMemberUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        SeeRoomMemberUI seeRoomMemberUI = this.f61204d;
        seeRoomMemberUI.f60996e.scrollListBy(seeRoomMemberUI.f61011w);
    }
}
