package cv;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.wechat.mm.brand_service.jni.BrandServiceAffBridge;
import tq4.lf;

/* loaded from: classes12.dex */
public final class n2 {

    /* renamed from: d */
    public static boolean f206285d;

    /* renamed from: e */
    public static boolean f206286e;

    /* renamed from: f */
    public static boolean f206287f;

    /* renamed from: h */
    public static Boolean f206289h;

    /* renamed from: i */
    public static boolean f206290i;

    /* renamed from: j */
    public static boolean f206291j;

    /* renamed from: a */
    public static final n2 f206282a = new n2();

    /* renamed from: b */
    public static final oh5.g f206283b = oh5.h.a(j2.f206247d);

    /* renamed from: c */
    public static final boolean f206284c = m0.f206268a.b();

    /* renamed from: g */
    public static boolean f206288g = true;

    static {
        com.tencent.wechat.mm.brand_service.x.f204079a = l2.f206265a;
        if (com.tencent.mm.sdk.platformtools.a3.q() && ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).sa() && rg0.j1.h() && rg0.j1.a()) {
            ((rd5.t0) rd5.t0.f344539d).a(h2.f206235d);
        }
    }

    public final com.tencent.wechat.mm.brand_service.g a() {
        com.tencent.wechat.mm.brand_service.b bVar;
        if (f206286e && f206290i) {
            bVar = com.tencent.wechat.mm.brand_service.b.f203698b;
        } else {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBrandServiceBridge", "getAffBrandServiceRedDotManagerInstance hasInit=" + f206286e + " zidl2IvokeReady:" + f206290i, null);
            f206291j = true;
            bVar = null;
        }
        if (bVar != null) {
            return bVar.a();
        }
        return null;
    }

    public final com.tencent.wechat.aff.brand_service.u b() {
        if (f206286e) {
            return com.tencent.wechat.aff.brand_service.u.f202671b;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBrandServiceBridge", "getBizManagerInstance hasInit=" + f206286e, null);
        return null;
    }

    public final com.tencent.wechat.mm.brand_service.e0 c() {
        if (f206286e && f206290i) {
            return com.tencent.wechat.mm.brand_service.e0.f203742b;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBrandServiceBridge", "getBrandServiceNotiManagerInstance hasInit=" + f206286e + " zidl2IvokeReady:" + f206290i, null);
        f206291j = true;
        return null;
    }

    public final com.tencent.wechat.aff.brand_service.a d() {
        if (f206286e && f206290i) {
            return com.tencent.wechat.aff.brand_service.a.f202667b;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FlutterBrandServiceBridge", "getReportMgr hasInit=" + f206286e + " zidl2IvokeReady:" + f206290i, null);
        f206291j = true;
        return null;
    }

    public final synchronized void e() {
        if (f206285d) {
            return;
        }
        f206285d = true;
        if (f206286e) {
            return;
        }
        if (rg0.j1.h() && rg0.j1.a()) {
            gu.r rVar = gu.r.f256012a;
            if (!rVar.f()) {
                StringBuilder sb6 = new StringBuilder("init but not use aff ");
                boolean z16 = x8.f182599a;
                sb6.append(new c4());
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterBrandServiceBridge", sb6.toString(), null);
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterBrandServiceBridge", "init resetData= " + f206289h, null);
            ((s01.f) ((y20.i) bv4.n0.c(y20.i.class))).aa();
            ((gu.g2) ((iu.j) bv4.n0.c(iu.j.class))).getClass();
            gu.k.f255954a.b(rVar.e());
            ku.h.f294039a.c();
            String strI = w6.i(q7.b("brand_service_persist"), false);
            String strJ = rg0.j1.b().j();
            BrandServiceAffBridge.INSTANCE.setCallBack(new hu.a());
            if (!w6.k(strI)) {
                w6.v(strI);
            }
            com.tencent.wechat.mm.brand_service.d dVar = new com.tencent.wechat.mm.brand_service.d();
            dVar.f203713d = false;
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            dVar.f203714e = false;
            Boolean bool = f206289h;
            dVar.f203715f = bool != null ? bool.booleanValue() : false;
            dVar.f203716g = f206284c;
            dVar.f203717h = w0.f206350h;
            dVar.f203718i = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_time_empty_list_resort, 0) == 1;
            az.a aVar = az.a.f10359a;
            aVar.getClass();
            dVar.f203719m = ((Number) az.a.f10361c.b(aVar, az.a.f10360b[0])).intValue() == 1 ? com.tencent.wechat.mm.brand_service.e.kBizAffInitConfigAbstractTypeUnreadNotiDigestAlwaysShowInBox : com.tencent.wechat.mm.brand_service.e.kBizAffInitConfigAbstractTypeNone;
            dVar.f203730x = aVar.c();
            dVar.f203731y = aVar.b();
            com.tencent.wechat.aff.brand_service.u.f202671b.f(strI, strJ, lf.f366626g, dVar, i2.f206241a);
            vu.i iVar = vu.i.f386161d;
            com.tencent.wechat.mm.brand_service.e0 e0Var = com.tencent.wechat.mm.brand_service.e0.f203742b;
            e0Var.i("notimsg-edit", new vu.e(iVar));
            e0Var.j("notimsg-insert", new vu.f(iVar));
            e0Var.h("notimsg-del", new vu.g(iVar));
            e0Var.k("notimsg-readed", new vu.h(iVar));
            f206286e = true;
            f206285d = false;
            f();
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FlutterBrandServiceBridge", "hy: account not ready yet!", null);
    }

    public final void f() {
        com.tencent.wechat.mm.brand_service.d dVar = new com.tencent.wechat.mm.brand_service.d();
        az.a aVar = az.a.f10359a;
        dVar.f203720n = aVar.a();
        ki5.v[] vVarArr = az.a.f10360b;
        dVar.f203723q = ((Number) az.a.f10368j.b(aVar, vVarArr[7])).intValue();
        dVar.f203725s = ((Number) az.a.f10371m.b(aVar, vVarArr[10])).intValue();
        dVar.f203726t = ((Number) az.a.f10372n.b(aVar, vVarArr[11])).intValue();
        dVar.f203727u = ((Number) az.a.f10373o.b(aVar, vVarArr[12])).intValue();
        dVar.f203728v = ((Number) az.a.f10374p.b(aVar, vVarArr[13])).intValue();
        dVar.f203730x = aVar.c();
        dVar.f203731y = aVar.b();
        dVar.f203732z = ((Number) az.a.f10382x.b(aVar, vVarArr[20])).intValue();
        dVar.f203729w = (String) az.a.f10380v.b(aVar, vVarArr[18]);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FlutterBrandServiceBridge", "[BRS]updateBSConfig subscribeCountLowerLimit: " + dVar.f203720n + ", requestFrequencyTime: " + dVar.f203723q + ", requestNotifyFrequencyTime: " + dVar.f203725s + "requestMassMsgCount: " + dVar.f203726t + "requestNotifyMsgFrequencyTime: " + dVar.f203727u + "requestMainTabFrequencyTime: " + dVar.f203728v + "isAllowNotifyExpireWithinSpecifiedTime: " + dVar.f203730x + " notifyExpireSpecifiedTime: " + dVar.f203731y + "requestReliableNotifyFrequencyTime: " + dVar.f203732z + "strategyBuffer: " + dVar.f203729w, null);
        com.tencent.wechat.aff.brand_service.u.f202671b.v(dVar, m2.f206278a);
    }
}
