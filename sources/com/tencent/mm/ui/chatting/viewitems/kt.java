package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public final class kt extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final kt f191690d = new kt();

    public kt() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        com.tencent.mm.storage.i8 msg = (com.tencent.mm.storage.i8) obj;
        kotlin.jvm.internal.o.g(msg, "msg");
        qn4.c cVar = new qn4.c();
        String strX1 = msg.X1();
        if (strX1 == null) {
            strX1 = "";
        }
        cVar.fromXml(strX1);
        return Boolean.valueOf(pz4.b.f331945a.a(cVar.m()));
    }
}
