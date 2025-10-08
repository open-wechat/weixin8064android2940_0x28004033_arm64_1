package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class l3 extends py4.c {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l3(nx4.c ui6, com.tencent.mm.storage.i8 msg) {
        super(ui6, msg);
        kotlin.jvm.internal.o.g(ui6, "ui");
        kotlin.jvm.internal.o.g(msg, "msg");
    }

    @Override // py4.c, pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // py4.a
    public boolean i() {
        return true;
    }

    @Override // py4.c
    public tz4.a k() {
        return zu4.o.f(this.f331873e) ? new t3() : new p3();
    }
}
