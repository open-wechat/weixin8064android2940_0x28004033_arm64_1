package e41;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class d implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ String f218397a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218398b;

    /* renamed from: c */
    public final /* synthetic */ int f218399c;

    /* renamed from: d */
    public final /* synthetic */ String f218400d;

    /* renamed from: e */
    public final /* synthetic */ e f218401e;

    public d(e eVar, String str, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16, String str2) {
        this.f218401e = eVar;
        this.f218397a = str;
        this.f218398b = lVar;
        this.f218399c = i16;
        this.f218400d = str2;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        m2.j("MicroMsg.JsApiCreateBLEConnection", "appId:%s createBLEConnection result:%s", this.f218397a, mVar);
        int i16 = mVar.f286164a;
        String str = this.f218400d;
        int i17 = this.f218399c;
        e eVar = this.f218401e;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218398b;
        if (i16 != 0) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, eVar.p(mVar.f286165b, mVar.f286166c, map));
            eVar.C(lVar, str, false);
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(27);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        eVar.getClass();
        String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i17, eVar.t("ok", map2));
        eVar.C(lVar, str, true);
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(26);
    }
}
