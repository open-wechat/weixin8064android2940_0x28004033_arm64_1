package r51;

import com.tencent.mapsdk.raster.model.CustomLayer;
import com.tencent.mapsdk.raster.model.Marker;
import com.tencent.mm.plugin.location_soso.api.SoSoMapView;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;

/* loaded from: classes11.dex */
public class d3 implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        Set set = f3.f342109b;
        HashSet hashSet = new HashSet(set);
        ((CopyOnWriteArraySet) set).clear();
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            n1 n1Var = (n1) ((y2) it.next());
            n1Var.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s onDestroy", n1Var);
            n1Var.f342197c0.set(true);
            SoSoMapView soSoMapView = n1Var.f342200e;
            soSoMapView.getMap().setOnMapCameraChangeListener(null);
            n1Var.L();
            n1Var.K();
            n1Var.K();
            zc1.k0.b(new j(n1Var));
            n1Var.J();
            n1Var.M();
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) n1Var.M;
            Iterator it5 = concurrentHashMap.values().iterator();
            while (it5.hasNext()) {
                ((CustomLayer) it5.next()).remove();
            }
            concurrentHashMap.clear();
            soSoMapView.getMap().setOnMapPoiClickListener(null);
            soSoMapView.clean();
            soSoMapView.onDestroy();
            a3 a3Var = n1Var.Y;
            if (a3Var != null) {
                Marker marker = a3Var.f342076e;
                if (marker != null) {
                    marker.remove();
                    a3Var.f342076e = null;
                }
                n1Var.Y = null;
            }
            boolean z16 = n1Var.X;
            cd1.b bVar = n1Var.Z;
            if (z16) {
                ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).h("gcj02", bVar, n1Var.u());
                f3.g(n1Var);
            } else if (n1Var.A) {
                ((se.e) ((cd1.c) uc.f.a(cd1.c.class))).h("gcj02", bVar, n1Var.u());
                n1Var.A = false;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Map.DefaultTencentMapView", "unregisterLocation from needGetMyLocation when onDestroy", null);
            }
        }
    }
}
