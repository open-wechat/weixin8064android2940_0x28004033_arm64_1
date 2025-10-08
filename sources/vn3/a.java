package vn3;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import wq4.io4;
import wq4.ip4;
import wq4.jo4;
import wq4.jp4;
import wq4.rj5;

/* loaded from: classes8.dex */
public final class a extends i {
    public a(int i16, String url, rj5 searchContactContext) {
        o.g(url, "url");
        o.g(searchContactContext, "searchContactContext");
        io4 io4Var = new io4();
        io4Var.f401768d = i16;
        if (i16 == 1) {
            ip4 ip4Var = new ip4();
            ip4Var.f401797e = url;
            ip4Var.f401796d = searchContactContext;
            io4Var.f401769e = ip4Var;
        } else if (i16 == 2) {
            jp4 jp4Var = new jp4();
            jp4Var.f402610e = url;
            jp4Var.f402609d = searchContactContext;
            io4Var.f401770f = jp4Var;
        }
        m2.j("MicroMsg.CgiScanJoinOpenIMRoomReport", "reportScanOpenIMRoom reportType: " + i16 + ", url: " + url + ", searchContactContext: " + searchContactContext, null);
        l lVar = new l();
        lVar.f66577d = 15693;
        lVar.f66576c = "/cgi-bin/micromsg-bin/openimdatareport";
        lVar.f66574a = io4Var;
        lVar.f66575b = new jo4();
        k(lVar.a());
    }
}
