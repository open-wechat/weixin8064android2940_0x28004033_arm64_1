package m44;

import wq4.c6;
import wq4.d6;

/* loaded from: classes2.dex */
public final class z0 extends com.tencent.mm.modelbase.i {
    public z0(String wardUserName, int i16, String businessKey, long j16) {
        kotlin.jvm.internal.o.g(wardUserName, "wardUserName");
        kotlin.jvm.internal.o.g(businessKey, "businessKey");
        oh5.g gVarA = oh5.h.a(new y0(wardUserName, i16, businessKey, j16));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = (c6) ((oh5.n) gVarA).getValue();
        lVar.f66575b = new d6();
        lVar.f66576c = "/cgi-bin/micromsg-bin/agreeteenagermodeauthorization";
        lVar.f66577d = 6216;
        k(lVar.a());
    }
}
