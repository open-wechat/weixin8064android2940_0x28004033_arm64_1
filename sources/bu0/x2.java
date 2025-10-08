package bu0;

import android.content.Context;
import com.tencent.matrix.lifecycle.owners.ProcessUIStartedStateOwner;
import com.tencent.mm.autogen.mmdata.rpt.BizQualityReportStruct;
import java.util.HashSet;

@cv4.b
/* loaded from: classes7.dex */
public class x2 extends bv4.w {
    public static final Object A = new Object();

    /* renamed from: z */
    public static long f17973z;

    /* renamed from: d */
    public x f17974d;

    /* renamed from: g */
    public f0 f17977g;

    /* renamed from: v */
    public d f17989v;

    /* renamed from: e */
    public h1 f17975e = null;

    /* renamed from: f */
    public a1 f17976f = null;

    /* renamed from: h */
    public e0 f17978h = null;

    /* renamed from: i */
    public cu0.m f17979i = null;

    /* renamed from: m */
    public com.tencent.mm.storage.u f17980m = null;

    /* renamed from: n */
    public cu0.g f17981n = null;

    /* renamed from: o */
    public cu0.d0 f17982o = null;

    /* renamed from: p */
    public cu0.v f17983p = null;

    /* renamed from: q */
    public cu0.z f17984q = null;

    /* renamed from: r */
    public cu0.y f17985r = null;

    /* renamed from: s */
    public q f17986s = null;

    /* renamed from: t */
    public com.tencent.mm.storage.h1 f17987t = null;

    /* renamed from: u */
    public com.tencent.mm.storage.n1 f17988u = null;

    /* renamed from: w */
    public e f17990w = null;

    /* renamed from: x */
    public com.tencent.mm.storage.x0 f17991x = null;

    /* renamed from: y */
    public final com.tencent.matrix.lifecycle.h f17992y = new w2(this);

    public static cu0.d0 Ba() {
        rg0.j1.b().c();
        if (cb().f17982o == null) {
            cb().f17982o = new cu0.d0(rg0.j1.u().f345459f);
        }
        return cb().f17982o;
    }

    public static a1 Ca() {
        rg0.j1.b().c();
        if (cb().f17976f == null) {
            cb().f17976f = new a1();
        }
        return cb().f17976f;
    }

    public static cu0.g Fa() {
        rg0.j1.b().c();
        if (cb().f17981n == null) {
            cb().f17981n = new cu0.g(rg0.j1.u().f345459f);
        }
        return cb().f17981n;
    }

    public static q Ia() {
        rg0.j1.b().c();
        if (cb().f17986s == null) {
            cb().f17986s = new q(rg0.j1.u().f345459f);
        }
        return cb().f17986s;
    }

    public static x Ka() {
        rg0.j1.b().c();
        if (cb().f17974d == null) {
            cb().f17974d = new x(rg0.j1.u().f345459f);
        }
        return cb().f17974d;
    }

    public static e0 Ma() {
        boolean z16;
        rg0.j1.b().c();
        if (cb().f17978h == null) {
            cb().f17978h = new e0();
            e0 e0Var = cb().f17978h;
            e0Var.getClass();
            rg0.j1.n().f345592b.a(675, e0Var);
            rg0.j1.n().f345592b.a(672, e0Var);
            rg0.j1.n().f345592b.a(674, e0Var);
            synchronized (e0Var.f17812d) {
                e0Var.f17816h.clear();
            }
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_kf_guide_appbrand_enable, 0) != 1) {
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                z16 = false;
            } else {
                z16 = true;
            }
            c0 c0Var = e0Var.f17813e;
            c0Var.f17798a = z16;
            c0Var.f17799b = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_biz_kf_guide_appbrand_appid, "wx3591b9dad10767f7", true);
            c0Var.f17800c = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_biz_kf_guide_appbrand_path, "pages/profile/profile.html", true);
            c0Var.f17801d = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_kf_guide_appbrand_version_type, 0);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizKFService", "initKFGuideAppBrandConfig: %s", c0Var);
        }
        return cb().f17978h;
    }

    public static f0 Na() {
        rg0.j1.b().c();
        if (cb().f17977g == null) {
            cb().f17977g = new f0(rg0.j1.u().f345459f);
        }
        return cb().f17977g;
    }

    public static com.tencent.mm.storage.x0 Pa() {
        rg0.j1.b().c();
        if (cb().f17991x == null) {
            cb().f17991x = new com.tencent.mm.storage.x0(rg0.j1.u().f345459f);
        }
        return cb().f17991x;
    }

    public static com.tencent.mm.storage.h1 Ra() {
        rg0.j1.b().c();
        if (cb().f17987t == null) {
            synchronized (A) {
                if (cb().f17987t == null) {
                    xu4.a0 a0VarAa = ((com.tencent.mm.plugin.biz.q) bv4.n0.c(com.tencent.mm.plugin.biz.q.class)).aa();
                    if (a0VarAa != null) {
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1378L, 23L, 1L, false);
                        BizQualityReportStruct bizQualityReportStruct = new BizQualityReportStruct();
                        bizQualityReportStruct.f52713d = 2L;
                        bizQualityReportStruct.k();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreBiz", "newBizDb create ok!", null);
                    } else {
                        a0VarAa = rg0.j1.u().f345459f;
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1378L, 22L, 1L, false);
                        BizQualityReportStruct bizQualityReportStruct2 = new BizQualityReportStruct();
                        bizQualityReportStruct2.f52713d = 1L;
                        bizQualityReportStruct2.k();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreBiz", "newBizDb is null!", null);
                    }
                    try {
                        cb().f17987t = new com.tencent.mm.storage.h1(a0VarAa);
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreBiz", "create bizTimeLineInfoStorage success!", null);
                    } catch (Throwable th6) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.SubCoreBiz", "create bizTimeLineInfoStorage fail! %s", th6.getMessage());
                        BizQualityReportStruct bizQualityReportStruct3 = new BizQualityReportStruct();
                        bizQualityReportStruct3.f52713d = 3L;
                        bizQualityReportStruct3.k();
                        cb().f17987t = new com.tencent.mm.storage.h1(rg0.j1.u().f345459f);
                    }
                }
            }
        }
        return cb().f17987t;
    }

    public static com.tencent.mm.storage.n1 Sa() {
        rg0.j1.b().c();
        if (cb().f17988u == null) {
            cb().f17988u = new com.tencent.mm.storage.n1(rg0.j1.u().f345459f);
        }
        return cb().f17988u;
    }

    public static h1 Ta() {
        rg0.j1.b().c();
        if (cb().f17975e == null) {
            cb().f17975e = new h1();
        }
        return cb().f17975e;
    }

    public static com.tencent.mm.storage.u aa() {
        rg0.j1.b().c();
        if (cb().f17980m == null) {
            cb().f17980m = new com.tencent.mm.storage.u(rg0.j1.u().f345459f);
        }
        return cb().f17980m;
    }

    public static x2 cb() {
        return (x2) bv4.n0.c(x2.class);
    }

    public static d da() {
        if (cb().f17989v == null) {
            cb().f17989v = new d();
        }
        return cb().f17989v;
    }

    public static e fa() {
        rg0.j1.b().c();
        if (cb().f17990w == null) {
            cb().f17990w = new e(rg0.j1.u().f345459f);
        }
        return cb().f17990w;
    }

    public static cu0.v ga() {
        rg0.j1.b().c();
        if (cb().f17983p == null) {
            cb().f17983p = new cu0.v(rg0.j1.u().f345459f);
        }
        return cb().f17983p;
    }

    public static long hb() {
        Object objM;
        if (f17973z == 0 && (objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_NEED_TO_UPDATE_CONVERSATION_TIME_DIVIDER_LONG, null)) != null && (objM instanceof Long)) {
            long jLongValue = ((Long) objM).longValue();
            f17973z = jLongValue;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreBiz", "temp session needUpdateTime : %d.(get from ConfigStorage)", Long.valueOf(jLongValue));
        }
        if (f17973z == 0) {
            f17973z = System.currentTimeMillis();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_NEED_TO_UPDATE_CONVERSATION_TIME_DIVIDER_LONG, Long.valueOf(f17973z));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SubCoreBiz", "temp session needUpdateTime is 0, so get current time : %d.", Long.valueOf(f17973z));
        }
        return f17973z;
    }

    public static cu0.y ma() {
        rg0.j1.b().c();
        if (cb().f17985r == null) {
            cb().f17985r = new cu0.y();
        }
        return cb().f17985r;
    }

    public static cu0.z sa() {
        rg0.j1.b().c();
        if (cb().f17984q == null) {
            cb().f17984q = new cu0.z();
        }
        return cb().f17984q;
    }

    public static cu0.m ya() {
        rg0.j1.b().c();
        if (cb().f17979i == null) {
            cb().f17979i = new cu0.m(rg0.j1.u().f345459f);
        }
        return cb().f17979i;
    }

    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        super.onAccountInitialized(context);
        v0 v0Var = v0.f17957a;
        v0.f17958b.d(s0.f17936a);
        sv.h hVar = (sv.h) ((xj.i) bv4.n0.c(xj.i.class));
        hVar.getClass();
        com.tencent.wechat.iam.biz.o.f203015b.c(new sv.c(hVar));
        ProcessUIStartedStateOwner.INSTANCE.addLifecycleCallback(this.f17992y);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        a1 a1Var = this.f17976f;
        if (a1Var != null) {
            a1Var.getClass();
        }
        e0 e0Var = this.f17978h;
        if (e0Var != null) {
            e0Var.getClass();
            rg0.j1.n().f345592b.s(675, e0Var);
            rg0.j1.n().f345592b.s(672, e0Var);
            rg0.j1.n().f345592b.s(674, e0Var);
            synchronized (e0Var.f17812d) {
                e0Var.f17816h.clear();
            }
            ((HashSet) e0Var.f17815g).clear();
        }
        v0 v0Var = v0.f17957a;
        v0.f17959c = "";
        v0.f17960d = null;
        ProcessUIStartedStateOwner.INSTANCE.removeLifecycleCallback(this.f17992y);
    }
}
