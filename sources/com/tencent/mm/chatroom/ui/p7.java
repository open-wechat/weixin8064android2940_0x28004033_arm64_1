package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public final class p7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61457d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        super(0);
        this.f61457d = roomStillNotifyMessageManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder();
        RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61457d;
        sb6.append(roomStillNotifyMessageManagerUI.getPackageName());
        sb6.append("_preferences");
        return roomStillNotifyMessageManagerUI.getSharedPreferences(sb6.toString(), 0);
    }
}
