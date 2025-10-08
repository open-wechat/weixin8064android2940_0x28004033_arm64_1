package l51;

import com.tencent.mm.plugin.appbrand.v0;
import com.tencent.mm.plugin.appbrand.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes8.dex */
public class i extends v0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f295855d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g f295856e;

    public i(g gVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f295856e = gVar;
        this.f295855d = lVar;
    }

    @Override // com.tencent.mm.plugin.appbrand.v0
    public void c() {
        m2.j("MicroMsg.JsApiStartBeaconDiscovery", "onDestroy", null);
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f295855d;
        x0.e(lVar.getAppId(), this);
        d dVar = (d) ((ConcurrentHashMap) e.f295843a).get(lVar.getAppId());
        if (dVar != null) {
            dVar.a();
            e.a(lVar.getAppId());
        }
        this.f295856e.f295846g = null;
    }
}
