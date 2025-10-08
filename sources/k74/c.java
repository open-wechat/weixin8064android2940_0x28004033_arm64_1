package k74;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.fz;
import gf5.hz;
import kotlin.jvm.internal.o;
import vj.u9;
import vj.v9;

/* loaded from: classes2.dex */
public final class c extends i {
    public c(fz listenItem) {
        o.g(listenItem, "listenItem");
        l lVar = new l();
        hz hzVar = new hz();
        hzVar.f240822m = listenItem;
        boolean[] zArr = hzVar.f240825p;
        zArr[8] = true;
        hzVar.f240817e = 2;
        zArr[3] = true;
        byte[] byteArray = hzVar.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenitem";
        lVar.f66577d = 8167;
        k(lVar.a());
        m2.j("MicroMsg.TingFetchListenItemCGI", "fetchListenItem listenId: " + listenItem.getListenId() + ", title: " + listenItem.getTitle(), null);
    }
}
