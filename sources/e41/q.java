package e41;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class q implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218431a;

    /* renamed from: b */
    public final /* synthetic */ int f218432b;

    /* renamed from: c */
    public final /* synthetic */ s f218433c;

    public q(s sVar, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218433c = sVar;
        this.f218431a = lVar;
        this.f218432b = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        int i16 = mVar.f286164a;
        s sVar = this.f218433c;
        int i17 = this.f218432b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218431a;
        if (i16 != 0) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, sVar.p(mVar.f286165b, mVar.f286166c, map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(43);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        sVar.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i17, sVar.t("ok", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(42);
    }
}
