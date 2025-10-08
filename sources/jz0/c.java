package jz0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.model.h1;
import wq4.e0;
import wq4.f0;

/* loaded from: classes8.dex */
public class c extends h1 {
    public c(int i16, int i17, int i18, String str, int i19, int i26, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        e0 e0Var = new e0();
        e0Var.f397796d = i16;
        e0Var.f397797e = i17;
        e0Var.f397798f = i18;
        e0Var.f397799g = str;
        e0Var.f397800h = i19;
        e0Var.f397801i = i26;
        e0Var.f397802m = str2;
        lVar.f66574a = e0Var;
        lVar.f66575b = new f0();
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaquerylist";
        lVar.f66577d = 1676;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiAAQueryList", "CgiAAQueryList, limit: %s, offset: %s, type: %s, bill_id: %s, trans_id: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str, str2);
    }

    public c(int i16, int i17, int i18) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        e0 e0Var = new e0();
        e0Var.f397796d = i16;
        e0Var.f397797e = i17;
        e0Var.f397798f = i18;
        lVar.f66574a = e0Var;
        lVar.f66575b = new f0();
        lVar.f66576c = "/cgi-bin/mmpay-bin/newaaquerylist";
        lVar.f66577d = 1676;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        k(lVar.a());
        m2.j("MicroMsg.CgiAAQueryList", "CgiAAQueryList, limit: %s, offset: %s, type: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18));
    }
}
