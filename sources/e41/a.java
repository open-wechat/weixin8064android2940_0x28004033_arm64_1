package e41;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class a implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218391a;

    /* renamed from: b */
    public final /* synthetic */ int f218392b;

    /* renamed from: c */
    public final /* synthetic */ b f218393c;

    public a(b bVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218393c = bVar;
        this.f218391a = lVar;
        this.f218392b = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        int i16 = mVar.f286164a;
        b bVar = this.f218393c;
        int i17 = this.f218392b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218391a;
        if (i16 != 0) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, bVar.p(mVar.f286165b, mVar.f286166c, map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(93);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        bVar.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i17, bVar.t("ok", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(92);
    }
}
