package k74;

import com.tencent.mm.modelbase.i;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.fz;
import gf5.iw;
import gf5.vc0;
import kotlin.jvm.internal.o;
import vj.u9;
import vj.v9;

/* loaded from: classes2.dex */
public final class b extends i {
    public b(fz listenItem, vc0 scene) {
        o.g(listenItem, "listenItem");
        o.g(scene, "scene");
        l lVar = new l();
        iw iwVar = new iw();
        iwVar.f241112d = 2;
        boolean[] zArr = iwVar.f241120o;
        zArr[7] = true;
        iwVar.f241118m = scene.f245476d;
        zArr[8] = true;
        iwVar.f241113e = listenItem;
        zArr[2] = true;
        iwVar.f241116h = false;
        zArr[4] = true;
        byte[] byteArray = iwVar.toByteArray();
        o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listenaddtoplaylist";
        lVar.f66577d = 10585;
        k(lVar.a());
        m2.j("MicroMsg.TingAddToPlayListCGI", "addToPlayListCgi request listenType: " + listenItem.f240146e + ", listenId: " + listenItem.getListenId() + ", scene: " + scene, null);
    }
}
