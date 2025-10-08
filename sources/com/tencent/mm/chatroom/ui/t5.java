package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public final class t5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomAccessVerifyApplicationUI f61538d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t5(RoomAccessVerifyApplicationUI roomAccessVerifyApplicationUI) {
        super(0);
        this.f61538d = roomAccessVerifyApplicationUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(((com.tencent.mm.storage.e2) ((oh5.n) this.f61538d.f60899f).getValue()).O0(nt0.w1.s()));
    }
}
