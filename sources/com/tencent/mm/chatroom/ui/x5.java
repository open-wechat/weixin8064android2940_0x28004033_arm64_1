package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public final class x5 implements kt4.a {

    /* renamed from: d */
    public final /* synthetic */ RoomAccessVerifyApplicationUI f61617d;

    public x5(RoomAccessVerifyApplicationUI roomAccessVerifyApplicationUI) {
        this.f61617d = roomAccessVerifyApplicationUI;
    }

    @Override // at4.a
    public void onChanged(Object obj) {
        kt4.c it = (kt4.c) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomAccessVerifyApplicationUI", "notify, " + it.f294026b, null);
        ah0.v.V(new w5(this.f61617d));
    }
}
