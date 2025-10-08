package gu;

import com.tencent.mm.repairer.config.ecs.RepairerConfigEcsHardcodeGlobalSwitch;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.pigeon.biz_base.ContactInfo;
import wq4.do5;
import wq4.eo5;

/* loaded from: classes12.dex */
public final class r {

    /* renamed from: a */
    public static final r f256012a;

    /* renamed from: b */
    public static final oh5.g f256013b;

    /* renamed from: c */
    public static boolean f256014c;

    /* renamed from: d */
    public static final oh5.g f256015d;

    /* renamed from: e */
    public static final oh5.g f256016e;

    /* renamed from: f */
    public static final boolean f256017f;

    /* renamed from: g */
    public static Integer f256018g;

    static {
        r rVar = new r();
        f256012a = rVar;
        f256013b = oh5.h.a(o.f255983d);
        f256015d = oh5.h.a(p.f255997d);
        f256016e = oh5.h.a(n.f255972d);
        f256017f = rVar.c().h("BizTimeLineShowRedPacketCover");
    }

    /* JADX WARN: Removed duplicated region for block: B:119:0x0169  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.pigeon.biz_base.BizNotifyTipsInfo a() {
        /*
            Method dump skipped, instructions count: 410
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: gu.r.a():com.tencent.pigeon.biz_base.BizNotifyTipsInfo");
    }

    public final ContactInfo b(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(userName, true);
        if (d3VarN == null) {
            Boolean bool = Boolean.FALSE;
            return new ContactInfo(userName, null, bool, bool, 2, null);
        }
        boolean zU2 = d3VarN.u2();
        boolean zZ2 = d3VarN.z2();
        ((o53.a) ((p53.u0) bv4.n0.c(p53.u0.class))).getClass();
        return new ContactInfo(userName, nt0.x1.c(userName), Boolean.valueOf(zU2), Boolean.valueOf(zZ2));
    }

    public final r4 c() {
        return (r4) f256013b.getValue();
    }

    public final boolean d() {
        boolean z16 = f256014c;
        if (z16) {
            return z16;
        }
        boolean zI = bk1.p.f16634a.a().i("BrandServiceRecommendFeedsSvrOpen", false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceRecFeedsDataUtil", "BrandServiceRecommendFeedsSvrOpen = " + zI, null);
        f256014c = zI;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "isBrandServiceRecFeedsOpen svrOpen " + zI, null);
        return f256014c;
    }

    public final boolean e() {
        r4 r4VarC = c();
        String str = l.f255961a;
        String str2 = l.f255961a;
        boolean zI = r4VarC.i(str2, false);
        if (zI) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "[isEnableBrandServiceTimeline] brandServiceDataMigrateCrash:" + zI + " key:" + str2, null);
        }
        v55.c1 c1Var = v55.c1.f378898a;
        if (c1Var.g(new RepairerConfigEcsHardcodeGlobalSwitch()) == 1) {
            return true;
        }
        return ((c1Var.g(new RepairerConfigEcsHardcodeGlobalSwitch()) == 0) || !((Boolean) ((oh5.n) f256016e).getValue()).booleanValue() || zI) ? false : true;
    }

    public final boolean f() {
        return ((g2) ((iu.j) bv4.n0.c(iu.j.class))).sa();
    }

    public final void g(boolean z16) {
        if (!z16) {
            long jP = c().p("LastUpdateSvrTimeStamp", -1L);
            if (jP > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis() - jP;
                boolean z17 = jCurrentTimeMillis > 21600000;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "hy: try update svr switch. since last " + jCurrentTimeMillis + " ms, and limit is 21600000 should update " + z17, null);
                if (!z17) {
                    return;
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandEcsFlutterHelper", "hy: brandservice timeline switch: trigger req", null);
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new do5();
        lVar.f66575b = new eo5();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/timeline/servicetimelineconfirm";
        lVar.f66577d = 25050;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        c().y("LastUpdateSvrTimeStamp", System.currentTimeMillis());
        com.tencent.mm.modelbase.c3.d(oVarA, q.f256002d, false);
    }
}
