package m44;

import wq4.if3;
import wq4.jf3;

/* loaded from: classes.dex */
public final class e1 extends com.tencent.mm.modelbase.i {
    public e1(String guardianUserName, int i16, String str) {
        kotlin.jvm.internal.o.g(guardianUserName, "guardianUserName");
        oh5.g gVarA = oh5.h.a(new d1(guardianUserName, i16, str));
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = (if3) ((oh5.n) gVarA).getValue();
        lVar.f66575b = new jf3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getteenagermodeprebindguardianinfo";
        lVar.f66577d = 6232;
        k(lVar.a());
    }
}
