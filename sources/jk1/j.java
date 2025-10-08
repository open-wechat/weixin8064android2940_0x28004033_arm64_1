package jk1;

import wq4.gq5;
import wq4.hq5;
import wq4.rf3;

/* loaded from: classes3.dex */
public final class j extends com.tencent.mm.modelbase.i {
    public j(rf3 oldSettingResp, boolean z16) {
        kotlin.jvm.internal.o.g(oldSettingResp, "oldSettingResp");
        gq5 gq5Var = new gq5();
        gq5Var.f400176d = oldSettingResp.f409018d;
        gq5Var.f400177e = oldSettingResp.f409020f;
        o[] oVarArr = o.f280520d;
        gq5Var.f400178f = z16 ? 2 : 1;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = gq5Var;
        lVar.f66575b = new hq5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/settimelinesetting";
        lVar.f66577d = 1460;
        k(lVar.a());
    }
}
