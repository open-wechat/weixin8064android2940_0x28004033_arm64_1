package qa1;

import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;
import com.tencent.mm.sdk.platformtools.m2;
import ge.n;
import ib1.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import na1.h;

/* loaded from: classes8.dex */
public final class e extends h {

    /* renamed from: d */
    public l f334050d;

    public static void d(Map map, Map map2) {
        HashMap map3 = new HashMap();
        map.put("plugins", map3);
        if (map2 == null || map2.isEmpty()) {
            return;
        }
        for (Map.Entry entry : map2.entrySet()) {
            HashMap map4 = new HashMap();
            map4.put("fg", ((AppRuntimeApiPermissionBundle) entry.getValue()).f82296d);
            map4.put("bg", ((AppRuntimeApiPermissionBundle) entry.getValue()).f82297e);
            map3.put((String) entry.getKey(), map4);
        }
    }

    @Override // na1.h
    public void a() {
        ib1.g gVar;
        if (this.f334050d == null || this.f309532a.getRuntime() == null || (gVar = ((n) this.f309532a.getRuntime()).O1) == null) {
            return;
        }
        l lVar = this.f334050d;
        synchronized (gVar.f269103e) {
            ((ArrayList) gVar.f269109k).remove(lVar);
        }
    }

    @Override // na1.h
    public void b() {
        ib1.g gVar = ((n) this.f309532a.getRuntime()).O1;
        if (gVar == null) {
            m2.e("MicroMsg.ProxyOnPermissionUpdateListener", "AppRuntimeApiPermissionController null", null);
            return;
        }
        d dVar = new d(this);
        this.f334050d = dVar;
        synchronized (gVar.f269103e) {
            ((ArrayList) gVar.f269109k).add(dVar);
        }
    }
}
