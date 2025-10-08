package ne;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.skyline.ISkylineMapHandler;
import r51.f3;
import r51.o2;
import r51.y2;

/* loaded from: classes11.dex */
public final class c implements ISkylineMapHandler {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.luggage.sdk.jsapi.component.service.x f310527a;

    public c(com.tencent.luggage.sdk.jsapi.component.service.x xVar) {
        this.f310527a = xVar;
    }

    @Override // com.tencent.skyline.ISkylineMapHandler
    public void updateMapCustomCallout(int i16, int i17, double d16, double d17, int i18, byte[] bitmapBytes) {
        kotlin.jvm.internal.o.g(bitmapBytes, "bitmapBytes");
        m2.j("AppServiceSkylineExtensionImpl", "updateMapCustomCallout mapId:" + i16 + " markerId:" + i17 + "  anchorX:" + d16 + " anchorY:" + d17 + " display:" + i18 + " bitmapBytes:" + bitmapBytes, null);
        String appId = this.f310527a.getAppId();
        h7 h7VarL0 = ((com.tencent.mm.plugin.appbrand.service.c0) this.f310527a).l0();
        String strValueOf = String.valueOf(i16);
        StringBuilder sb6 = new StringBuilder();
        sb6.append(h7VarL0.getComponentId());
        sb6.append("&");
        sb6.append(strValueOf);
        y2 y2VarB = f3.b(appId, sb6.toString());
        if (!(!(bitmapBytes.length == 0))) {
            if (y2VarB != null) {
                String strValueOf2 = String.valueOf(i17);
                r51.n1 n1Var = (r51.n1) y2VarB;
                m2.j("MicroMsg.Map.DefaultTencentMapView", "map:%s removeMarkerCallout markerId:%s", n1Var, strValueOf2);
                r51.m1 m1VarZ = n1Var.z(strValueOf2);
                if (m1VarZ == null || m1VarZ.f342163e == null) {
                    return;
                }
                m1VarZ.f342156b.f342279s = null;
                n1Var.I(m1VarZ);
                synchronized (n1Var.f342236w) {
                    m1VarZ.f342163e = null;
                }
                return;
            }
            return;
        }
        Bitmap bitmapC = com.tencent.mm.sdk.platformtools.x.C(bitmapBytes);
        StringBuilder sb7 = new StringBuilder("updateMapCustomCallout mapView:");
        sb7.append(y2VarB);
        sb7.append(" bitmap:");
        sb7.append(bitmapC != null ? Integer.valueOf(bitmapC.getWidth()) : null);
        sb7.append("  ");
        sb7.append(bitmapC != null ? Integer.valueOf(bitmapC.getHeight()) : null);
        m2.j("AppServiceSkylineExtensionImpl", sb7.toString(), null);
        if (y2VarB != null) {
            String strValueOf3 = String.valueOf(i17);
            o2 o2Var = new o2();
            if (bitmapC != null) {
                int iC = zc1.z.c((int) d16);
                int iC2 = zc1.z.c((int) d17);
                r51.m2 m2Var = new r51.m2();
                o2Var.f342279s = m2Var;
                m2Var.f342183s = bitmapC;
                m2Var.f342178n = i18;
                m2Var.f342180p = iC;
                m2Var.f342181q = iC2;
            }
            zc1.k0.b(new r51.a0((r51.n1) y2VarB, strValueOf3, o2Var, (l21.d) this.f310527a.B(l21.d.class)));
        }
    }
}
