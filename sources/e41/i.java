package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class i implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ String f218417a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e f218418b;

    /* renamed from: c */
    public final /* synthetic */ String f218419c;

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218420d;

    /* renamed from: e */
    public final /* synthetic */ int f218421e;

    /* renamed from: f */
    public final /* synthetic */ j f218422f;

    public i(j jVar, String str, com.tencent.mm.plugin.appbrand.jsapi.bluetooth.e eVar, String str2, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218422f = jVar;
        this.f218417a = str;
        this.f218418b = eVar;
        this.f218419c = str2;
        this.f218420d = lVar;
        this.f218421e = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        m2.j("MicroMsg.JsApiGetBLEDeviceServices", "appId:%s getBLEDeviceServices result:%s", this.f218417a, mVar);
        int i16 = mVar.f286164a;
        int i17 = this.f218421e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218420d;
        j jVar = this.f218422f;
        if (i16 == 0) {
            jVar.C(lVar, i17, this.f218418b.j(this.f218419c, false));
        } else {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, jVar.p(mVar.f286165b, mVar.f286166c, map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(138);
        }
    }
}
