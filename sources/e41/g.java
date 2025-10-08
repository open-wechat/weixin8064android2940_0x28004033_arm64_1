package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import ph5.c1;

/* loaded from: classes8.dex */
public final class g implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ String f218405a;

    /* renamed from: b */
    public final /* synthetic */ h f218406b;

    /* renamed from: c */
    public final /* synthetic */ int f218407c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218408d;

    public g(String str, h hVar, int i16, com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        this.f218405a = str;
        this.f218406b = hVar;
        this.f218407c = i16;
        this.f218408d = lVar;
    }

    @Override // k41.d
    public final void a(k41.m mVar) {
        m2.j("MicroMsg.AppBrand.JsApiGetBLEDeviceRSSI", "appId: " + this.f218405a + ", result: " + mVar, new Object[0]);
        int i16 = mVar.f286164a;
        int i17 = this.f218407c;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218408d;
        h hVar = this.f218406b;
        if (i16 != 0) {
            lVar.a(i17, hVar.p(mVar.f286165b, mVar.f286166c, c1.k(new oh5.l("errCode", Integer.valueOf(i16)))));
            return;
        }
        Object obj = mVar.f286167d;
        Integer num = obj instanceof Integer ? (Integer) obj : null;
        if (num != null) {
            m41.a.b(hVar, i17, lVar, c1.h(new oh5.l("RSSI", num)));
            return;
        }
        Map mapK = c1.k(new oh5.l("errCode", -1));
        hVar.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        mapK.put("errno", 1509000);
        lVar.a(i17, hVar.t("fail:internal error", mapK));
    }
}
