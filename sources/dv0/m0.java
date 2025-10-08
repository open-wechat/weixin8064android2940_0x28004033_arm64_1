package dv0;

import android.os.Looper;
import android.os.SystemClock;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import r53.i3;
import tq4.kh;
import tq4.lh;
import tq4.og;
import tq4.pg;
import wq4.b20;
import wq4.nh5;
import wq4.u56;
import wq4.vi4;
import wq4.wi4;

/* loaded from: classes11.dex */
public class m0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final WeakReference f216376d;

    /* renamed from: e */
    public final StringBuilder f216377e;

    /* renamed from: f */
    public final ev0.t f216378f;

    public m0(com.tencent.mm.modelbase.v0 v0Var) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        StringBuilder sb6 = new StringBuilder();
        this.f216377e = sb6;
        ev0.t tVar = new ev0.t(this);
        this.f216378f = tVar;
        trackState().h(1000);
        m5.a.a("newinit", 10086);
        Integer numValueOf = Integer.valueOf(hashCode());
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "NetSceneInit hash:%d stack:%s", numValueOf, new c4());
        sb6.append("stack:" + new c4() + " time:" + x8.i1());
        this.f216376d = new WeakReference(v0Var);
        ev0.a0 a0VarA = tVar.a();
        a0VarA.getClass();
        a0VarA.f224092f = SystemClock.elapsedRealtime();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int K(com.tencent.mm.network.s sVar, nh5 nh5Var, nh5 nh5Var2) {
        int i16;
        this.f216377e.append(" lastd:" + this.lastdispatch + " dotime:" + x8.i1() + " net:" + w4.i(a3.f181960a));
        ev0.z zVar = new ev0.z();
        ev0.t tVar = this.f216378f;
        tVar.getClass();
        if (nh5Var2 == null) {
            Object objL = rg0.j1.u().d().l(8198, null);
            nh5Var2 = yy0.j1.a(x8.h(objL instanceof String ? (String) objL : null));
        }
        if (nh5Var == null) {
            Object objL2 = rg0.j1.u().d().l(8197, null);
            nh5Var = yy0.j1.a(x8.h(objL2 instanceof String ? (String) objL2 : null));
        }
        og reqObj = zVar.getReqObj();
        if (reqObj != null) {
            Object objL3 = rg0.j1.u().d().l(16, null);
            if (x8.q1(objL3 instanceof Integer ? (Integer) objL3 : null) == 0 || (nh5Var != null && nh5Var.f405658d > 0)) {
                i16 = (e2.f216291a.a().length == 0) != false ? 3 : 4;
            } else {
                i16 = 7;
            }
            reqObj.setSceneStatus(i16);
        }
        vi4 vi4Var = tVar.f224126m;
        vi4Var.f412553e = nh5Var;
        vi4Var.f412554f = nh5Var2;
        vi4Var.f412556h = ((Boolean) ((oh5.n) ev0.t.D).getValue()).booleanValue() ? 1 : 0;
        og reqObj2 = zVar.getReqObj();
        kh khVar = reqObj2 instanceof kh ? (kh) reqObj2 : null;
        if (khVar != null) {
            khVar.f366619a = vi4Var;
        }
        ((oh5.n) ev0.t.G).getValue();
        String str = "onNewInitDoScene isGetExptBeforeInit:" + ev0.t.A.b() + " ForceToInitContact:" + vi4Var.f412556h + " hash:%d time:%d count:%d user%s lan:%s status:%d cur[%s] max[%s]";
        Object[] objArr = new Object[8];
        objArr[0] = Integer.valueOf(tVar.hashCode());
        objArr[1] = Long.valueOf(tVar.a().a());
        objArr[2] = Integer.valueOf(tVar.f224121e);
        objArr[3] = vi4Var.f412552d;
        objArr[4] = vi4Var.f412555g;
        og reqObj3 = zVar.getReqObj();
        objArr[5] = reqObj3 != null ? Integer.valueOf(reqObj3.getSceneStatus()) : null;
        objArr[6] = x8.l(yy0.j1.d(vi4Var.f412553e));
        objArr[7] = x8.l(yy0.j1.d(vi4Var.f412554f));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", str, objArr);
        tVar.f224136w = System.currentTimeMillis();
        tVar.f224121e++;
        trackState().h(1002);
        return dispatch(sVar, zVar, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public void cancel() {
        boolean z16 = x8.f182599a;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.NetSceneInit.dkInit", "init cancel by :%s", new c4());
        super.cancel();
        this.f216378f.f224125i = true;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        trackState().h(1001);
        ev0.t tVar = this.f216378f;
        tVar.getClass();
        ((com.tencent.mm.plugin.messenger.foundation.u1) ((i3) rg0.j1.s(i3.class))).fa().n0(true);
        ev0.a0 a0VarA = tVar.a();
        a0VarA.getClass();
        a0VarA.f224089c = new eo.j();
        a0VarA.f224090d = SystemClock.elapsedRealtime();
        a0VarA.f224091e = 0L;
        Object objL = rg0.j1.u().d().l(2, null);
        String str = objL instanceof String ? (String) objL : null;
        vi4 vi4Var = tVar.f224126m;
        vi4Var.f412552d = str;
        nh5.a.g("by DK: req.UserName is null", !x8.K0(str));
        vi4Var.f412555g = com.tencent.mm.sdk.platformtools.k2.d();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "onNewInitStartScene() called", null);
        tVar.f224124h = u0Var;
        return K(sVar, null, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public String getInfo() {
        return this.f216377e.toString();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getPriority() {
        return 99;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 139;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        boolean z16;
        boolean z17;
        trackState().h(1010);
        boolean z18 = rg0.j1.e().a() == Looper.myLooper();
        this.f216377e.append(" endtime:" + x8.i1());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "summerinit onGYNetEnd [%d, %d, %s], tid:%d isWorker:%s", Integer.valueOf(i17), Integer.valueOf(i18), str, Integer.valueOf(i16), Boolean.valueOf(z18));
        ev0.t tVar = this.f216378f;
        tVar.getClass();
        tVar.f224135v += System.currentTimeMillis() - tVar.f224136w;
        if (i17 == 4 && (i18 == -100 || i18 == -2023)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneInit.dkInit", "onGYNetEnd ERROR hash:%d [%d,%d] KICK OUT : %s", Integer.valueOf(tVar.hashCode()), Integer.valueOf(i17), Integer.valueOf(i18), str);
            tVar.c(i17, i18, str);
            z16 = true;
        } else {
            z16 = false;
        }
        if (!z16) {
            m0 m0Var = tVar.f224120d;
            if ((i17 == 0 && i18 == 0) || (i17 == 4 && i18 == -17)) {
                z17 = false;
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneInit.dkInit", "onGYNetEnd ERROR retry:%d hash:%d [%d,%d] %s", Integer.valueOf(tVar.f224122f), Integer.valueOf(tVar.hashCode()), Integer.valueOf(i17), Integer.valueOf(i18), str);
                int i19 = tVar.f224122f;
                if (i19 > 0) {
                    tVar.f224122f = i19 - 1;
                    if (m0Var.K(m0Var.dispatcher(), null, null) == -1) {
                        tVar.c(3, -1, "");
                    }
                } else {
                    tVar.c(3, -1, "");
                }
                z17 = true;
            }
            if (!z17) {
                pg respObj = v0Var != null ? v0Var.getRespObj() : null;
                lh lhVar = respObj instanceof lh ? (lh) respObj : null;
                wi4 wi4Var = lhVar != null ? lhVar.f366632a : null;
                if (wi4Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneInit.dkInit", "resp is null", null);
                } else {
                    tVar.f224127n += wi4Var.f413452h;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "onProcessResp hash:%d time:%d cmdSum:%d doscenecount:%d conFlag:%d", Integer.valueOf(tVar.hashCode()), Long.valueOf(tVar.a().a()), Integer.valueOf(tVar.f224127n), Integer.valueOf(tVar.f224121e), Integer.valueOf(wi4Var.f413450f));
                    Iterator it = wi4Var.f413453i.iterator();
                    while (it.hasNext()) {
                        b20 b20Var = (b20) it.next();
                        try {
                            if (b20Var.f395256d == 208) {
                                u56 u56Var = new u56();
                                u56Var.parseFrom(yy0.j1.d(b20Var.f395257e));
                                int i26 = u56Var.f411364d;
                                rg0.j1.u().d().x(y2.USERINFO_SYNC_CONTROL_USE_INIT_CONTACT_INT_SYNC, Integer.valueOf(i26));
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "processSyncControl() useInitContact:%s", Integer.valueOf(i26));
                            }
                        } catch (Throwable th6) {
                            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneInit.dkInit", th6, "processSyncControl() err", new Object[0]);
                        }
                    }
                    nl.h hVar = nl.h.f312545a;
                    wi4 wi4Var2 = wi4Var;
                    tVar.e(new ev0.x(i17, i18, str, wi4Var, 0, 16, null));
                    if ((wi4Var2.f413450f & 7) == 0 || m0Var.securityLimitCountReach()) {
                        boolean zB = tVar.b();
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "NewInit FINISH onGYNetEnd hash:%d time:%d netCnt:%d isNeedBatchGetContact:" + zB + " initCount:" + tVar.f224121e + " initDoSceneCost:" + tVar.f224135v, Integer.valueOf(tVar.hashCode()), Long.valueOf(tVar.a().a()), Integer.valueOf(tVar.f224121e));
                        if (zB) {
                            int i27 = com.tencent.mm.sdk.platformtools.z.f182623h;
                            if ((i27 == 788529167 || i27 == 788529166) || vs4.c.a()) {
                                zs4.b.g(ev0.j.f224107d);
                            }
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneInit.dkInit", "tryBatchGetContact() called", null);
                            ExecutorService executorServiceNewFixedThreadPool = Executors.newFixedThreadPool(1, ev0.r.f224117d);
                            kotlin.jvm.internal.o.d(executorServiceNewFixedThreadPool);
                            kotlinx.coroutines.f2 f2Var = new kotlinx.coroutines.f2(executorServiceNewFixedThreadPool);
                            LifecycleScope lifecycleScope = rg0.j1.b().f345549g.f345451e;
                            if (lifecycleScope != null) {
                                kotlinx.coroutines.l.d(lifecycleScope, f2Var, null, new ev0.q(tVar, f2Var, null), 2, null);
                            }
                        } else {
                            tVar.d(true);
                        }
                    } else if (m0Var.K(m0Var.dispatcher(), wi4Var2.f413448d, wi4Var2.f413449e) == -1) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneInit.dkInit", "doScene Failed stop init", null);
                        tVar.d(false);
                    }
                }
            }
        }
        trackState().h(1011);
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean profileEnabled() {
        return au0.t0.f9252a.b();
    }

    @Override // com.tencent.mm.modelbase.n1
    public int securityLimitCount() {
        return 4000;
    }

    @Override // com.tencent.mm.modelbase.n1
    public com.tencent.mm.modelbase.p1 securityVerificationChecked(com.tencent.mm.network.v0 v0Var) {
        return com.tencent.mm.modelbase.p1.EOk;
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }
}
