package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public final class o7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61434d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        super(0);
        this.f61434d = roomStillNotifyMessageManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f61434d.getIntent().getStringExtra("RoomInfo_Id");
        return stringExtra == null ? "" : stringExtra;
    }
}
