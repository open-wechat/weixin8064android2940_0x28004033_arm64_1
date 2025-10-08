package m44;

import wq4.ah;
import wq4.bh;

/* loaded from: classes2.dex */
public final class b1 extends com.tencent.mm.modelbase.i {
    public b1(String wardUserName, String ticket, int i16) {
        kotlin.jvm.internal.o.g(wardUserName, "wardUserName");
        kotlin.jvm.internal.o.g(ticket, "ticket");
        oh5.g gVarA = oh5.h.a(new a1(wardUserName, ticket, i16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = (ah) ((oh5.n) gVarA).getValue();
        lVar.f66575b = new bh();
        lVar.f66576c = "/cgi-bin/micromsg-bin/bindteenagermodeguardian";
        lVar.f66577d = 4225;
        k(lVar.a());
    }
}
