package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes.dex */
public final class mt extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final mt f191817d = new mt();

    public mt() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.storage.i8 msg = (com.tencent.mm.storage.i8) obj;
        kotlin.jvm.internal.o.g(msg, "msg");
        bn4.b bVar = new bn4.b();
        String strX1 = msg.X1();
        if (strX1 == null) {
            strX1 = "";
        }
        bVar.fromXml(strX1);
        return Integer.valueOf(bVar.getInteger(bVar.f437858d + 6));
    }
}
