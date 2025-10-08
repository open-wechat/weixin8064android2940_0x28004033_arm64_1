package com.tencent.mm.chatroom.ui;

/* loaded from: classes.dex */
public final class i7 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61297d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI) {
        super(0);
        this.f61297d = roomStillNotifyMessageManagerUI;
    }

    @Override // di5.a
    public Object invoke() {
        com.tencent.mm.storage.f2 f2VarA = ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a();
        int i16 = RoomStillNotifyMessageManagerUI.f60933q;
        String strN6 = this.f61297d.N6();
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (strN6 == null) {
            strN6 = "";
        }
        return f2VarA.G0(strN6);
    }
}
