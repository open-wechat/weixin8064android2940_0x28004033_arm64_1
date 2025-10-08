package com.tencent.mm.chatroom.ui;

/* loaded from: classes7.dex */
public final class u5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ RoomAccessVerifyApplicationUI f61554d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(RoomAccessVerifyApplicationUI roomAccessVerifyApplicationUI) {
        super(0);
        this.f61554d = roomAccessVerifyApplicationUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(kotlin.jvm.internal.o.b(((com.tencent.mm.storage.e2) ((oh5.n) this.f61554d.f60899f).getValue()).field_roomowner, nt0.w1.s()));
    }
}
