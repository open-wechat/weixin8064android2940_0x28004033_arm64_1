package e41;

import java.util.HashMap;

/* loaded from: classes8.dex */
public class l0 implements k41.d {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsapi.l f218424a;

    /* renamed from: b */
    public final /* synthetic */ int f218425b;

    /* renamed from: c */
    public final /* synthetic */ m0 f218426c;

    public l0(m0 m0Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, int i16) {
        this.f218426c = m0Var;
        this.f218424a = lVar;
        this.f218425b = i16;
    }

    @Override // k41.d
    public void a(k41.m mVar) {
        int i16 = mVar.f286164a;
        m0 m0Var = this.f218426c;
        int i17 = this.f218425b;
        com.tencent.mm.plugin.appbrand.jsapi.l lVar = this.f218424a;
        if (i16 != 0) {
            HashMap map = new HashMap();
            map.put("errCode", Integer.valueOf(mVar.f286164a));
            lVar.a(i17, m0Var.p(mVar.f286165b, mVar.f286166c, map));
            com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(58);
            return;
        }
        HashMap map2 = new HashMap();
        map2.put("errCode", 0);
        m0Var.getClass();
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map2.put("errno", 0);
        lVar.a(i17, m0Var.t("ok", map2));
        com.tencent.mm.plugin.appbrand.jsapi.bluetooth.l.a(58);
    }
}
