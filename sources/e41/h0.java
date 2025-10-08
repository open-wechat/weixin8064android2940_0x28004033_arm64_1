package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class h0 implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218414a;

    /* renamed from: b */
    public final /* synthetic */ int f218415b;

    /* renamed from: c */
    public final /* synthetic */ g0 f218416c;

    public h0(g0 g0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218416c = g0Var;
        this.f218414a = lVar;
        this.f218415b = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        m2.j("MicroMsg.JsApiStartBluetoothDevicesDiscovery", "[onScanResult]result:%s", mVar);
        int i16 = mVar.f286164a;
        g0 g0Var = this.f218416c;
        int i17 = this.f218415b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218414a;
        if (i16 != 0) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            map.put("isDiscovering", Boolean.FALSE);
            lVar.a(i17, g0Var.p(mVar.f286165b, mVar.f286166c, map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(13);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        map2.put("isDiscovering", Boolean.TRUE);
        g0Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i17, g0Var.t("ok", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(12);
    }
}
