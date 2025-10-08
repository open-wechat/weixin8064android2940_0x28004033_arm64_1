package d61;

import com.tencent.mm.plugin.appbrand.utils.k3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public final class l {
    public l(kotlin.jvm.internal.i iVar) {
    }

    public final w a(com.tencent.mm.plugin.appbrand.jsapi.l component) {
        kotlin.jvm.internal.o.g(component, "component");
        Map map = w.f208348d;
        w wVar = (w) ((ConcurrentHashMap) map).get(component.getAppId());
        if (wVar != null) {
            return wVar;
        }
        k3 k3Var = new k3(component);
        l lVar = w.f208347c;
        j jVar = w.f208349e;
        String appId = component.getAppId();
        kotlin.jvm.internal.o.f(appId, "getAppId(...)");
        ((k) jVar).getClass();
        w wVar2 = new w(appId, new h(appId, k3Var));
        String appId2 = component.getAppId();
        kotlin.jvm.internal.o.f(appId2, "getAppId(...)");
        ((ConcurrentHashMap) map).put(appId2, wVar2);
        return wVar2;
    }

    public final boolean b(com.tencent.mm.plugin.appbrand.jsapi.l component) {
        kotlin.jvm.internal.o.g(component, "component");
        b bVar = (b) a(component).f208351b;
        if (bVar.f208300d.get()) {
            m2.j("MicroMsg.AppBrand.AbsNFCDiscoverable", "isNFCUsing, isDiscovering, using", null);
            return true;
        }
        kotlin.jvm.internal.o.f(bVar.f208299c, "<get-connectedTech>(...)");
        if (!r5.isEmpty()) {
            m2.j("MicroMsg.AppBrand.AbsNFCDiscoverable", "isNFCUsing, connected, using", null);
            return true;
        }
        m2.j("MicroMsg.AppBrand.AbsNFCDiscoverable", "isNFCUsing, not using", null);
        return false;
    }
}
