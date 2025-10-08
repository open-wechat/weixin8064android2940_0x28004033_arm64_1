package e41;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class c0 implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218394a;

    /* renamed from: b */
    public final /* synthetic */ int f218395b;

    /* renamed from: c */
    public final /* synthetic */ d0 f218396c;

    public c0(d0 d0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218396c = d0Var;
        this.f218394a = lVar;
        this.f218395b = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        int i16 = mVar.f286164a;
        d0 d0Var = this.f218396c;
        int i17 = this.f218395b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218394a;
        if (i16 != 0) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, d0Var.p(mVar.f286165b, mVar.f286166c, map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(43);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        d0Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i17, d0Var.t("ok", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(42);
    }
}
