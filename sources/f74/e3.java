package f74;

import gf5.hz;
import vj.u9;
import vj.v9;

/* loaded from: classes2.dex */
public final class e3 extends com.tencent.mm.modelbase.i {
    public e3(String listenId) {
        kotlin.jvm.internal.o.g(listenId, "listenId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        hz hzVar = new hz();
        hzVar.f240816d.add(listenId);
        hzVar.f240825p[2] = true;
        byte[] byteArray = hzVar.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenitem";
        lVar.f66577d = 8167;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("TingFlutterPluginHelperImpl", "getListenItemCGI listenId: ".concat(listenId), null);
    }
}
