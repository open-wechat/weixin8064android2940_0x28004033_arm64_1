package f74;

import gf5.fx;
import vj.u9;
import vj.v9;

/* loaded from: classes2.dex */
public final class i extends com.tencent.mm.modelbase.i {
    public i(String categoryId) {
        kotlin.jvm.internal.o.g(categoryId, "categoryId");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        fx fxVar = new fx();
        fxVar.f240131e = categoryId;
        fxVar.f240139p[4] = true;
        byte[] byteArray = fxVar.toByteArray();
        kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
        lVar.f66574a = new u9(byteArray);
        lVar.f66575b = new v9();
        lVar.f66576c = "/cgi-bin/mmlistenappsvr/listencategories";
        lVar.f66577d = 6264;
        k(lVar.a());
        com.tencent.mm.sdk.platformtools.m2.j("TingFlutterPluginHelperImpl", "getListenCategoriesCGI categoryId: ".concat(categoryId), null);
    }
}
