package nd3;

import wq4.lm4;
import wq4.mm4;

/* loaded from: classes2.dex */
public final class a extends com.tencent.mm.modelbase.i {
    public a(String password) {
        kotlin.jvm.internal.o.g(password, "password");
        lm4 lm4Var = new lm4();
        lm4Var.f404239d = password;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = lm4Var;
        lVar.f66575b = new mm4();
        lVar.f66577d = 10744;
        lVar.f66576c = "/cgi-bin/mmpay-bin/offlineenable";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        k(lVar.a());
    }
}
