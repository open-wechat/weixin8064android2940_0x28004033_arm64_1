package ti1;

import android.content.Context;
import android.content.Intent;
import c70.i3;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.feature.performance.o4;
import com.tencent.mm.feature.performance.r3;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import gl0.w1;
import java.util.List;
import java.util.Map;
import wq4.b4;
import wq4.oh5;

@cv4.b
/* loaded from: classes11.dex */
public final class q0 extends bv4.w implements co4.q {

    /* renamed from: d */
    public final oh5.g f364728d;

    /* renamed from: e */
    public final oh5.g f364729e;

    public q0() {
        oh5.i iVar = oh5.i.f319903d;
        this.f364728d = oh5.h.b(iVar, i0.f364699d);
        this.f364729e = oh5.h.b(iVar, p0.f364726d);
    }

    public void Ba(long j16) {
        m2.j("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect onHandleVoip: " + j16, null);
        m2.j("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect storeLastVoipHandled: " + j16, null);
        fa().putLong("voip-handle-" + j16, System.currentTimeMillis());
        ((rd5.t0) rd5.t0.f344539d).g(new k0(this, j16, System.currentTimeMillis()));
    }

    public void Ca() {
        boolean z16;
        com.tencent.mm.booter.notification.v vVar = com.tencent.mm.booter.notification.v.f60607a;
        if (a3.q() && rg0.j1.a()) {
            mh0.g gVar = mh0.g.f304931a;
            r4 r4VarA = gVar.d().a();
            int iN = r4VarA != null ? r4VarA.n("___LightPush_Lash_Refreshed_Version___", -1) : -1;
            if (iN < 0) {
                m2.j("MicroMsg.LightPushKV", "isLightPushKVRefreshed = false, last = " + iN + ", current = 0", null);
                z16 = false;
            } else {
                m2.j("MicroMsg.LightPushKV", "isLightPushKVRefreshed = true, last = " + iN + ", current = 0", null);
                z16 = true;
            }
            if (z16) {
                m2.j("MicroMsg.LightPushNotificationSync", "isLightPushKVRefreshed", null);
            } else {
                m2.j("MicroMsg.LightPushNotificationSync", "refreshNotificationCriticalData", null);
                r4 r4VarA2 = gVar.d().a();
                if (r4VarA2 != null) {
                    r4VarA2.d();
                }
                r4 r4VarA3 = ((mh0.c) ((oh5.n) mh0.g.f304932b).getValue()).a();
                if (r4VarA3 != null) {
                    r4VarA3.d();
                }
                r4 r4VarA4 = gVar.e().a();
                if (r4VarA4 != null) {
                    r4VarA4.d();
                }
                try {
                    vVar.a();
                    vVar.b();
                    vVar.c();
                    r4 r4VarA5 = gVar.d().a();
                    if (r4VarA5 != null) {
                        r4VarA5.x("___LightPush_Lash_Refreshed_Version___", 0);
                    }
                } catch (Throwable th6) {
                    m2.n("MicroMsg.LightPushNotificationSync", th6, "", new Object[0]);
                }
            }
        }
        pl.b bVar = pl.f.f328105a.f328108f;
        synchronized (bVar) {
            bVar.f328103d = null;
        }
    }

    public void Fa(long j16) {
        m2.j("MicroMsg.proc.LightPushServiceImpl", "voipInviteInspect onShowVoip: " + j16, null);
        boolean z16 = x8.f182599a;
        ((rd5.t0) rd5.t0.f344539d).g(new l0(this, j16, System.currentTimeMillis()));
    }

    public void Ia(String action) {
        int iIntValue;
        kotlin.jvm.internal.o.g(action, "action");
        ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
        bv4.m mVarC = bv4.n0.c(i3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        i3 i3Var = (i3) mVarC;
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        i3.y5(i3Var, "type_pull_up", 0L, null, PROCESS_MAIN, action, 6, null);
        if (nl.k.j(nl.k.L, null, 1, null) && !ph5.c0.i("push_init", "notify_voip_req", "check_alive").contains(action)) {
            m2.s("MicroMsg.proc.FeatureService", "pullUpMainProc skip, emergent actions only within rule-recycle-heavy: ".concat(action), null);
            return;
        }
        if (v9.f182561c && !gl0.p1.f254161d.a().j(PROCESS_MAIN)) {
            w1 w1Var = gl0.a3.f254075d;
            w1Var.a().getClass();
            Integer numValueOf = Integer.valueOf(r4.G().getInt("battery-accproclife-lastpid-recycle-test", -1));
            if (!(numValueOf.intValue() > 0)) {
                numValueOf = null;
            }
            if (numValueOf != null && (iIntValue = numValueOf.intValue()) == w1Var.a().h()) {
                m2.s("MicroMsg.proc.FeatureService", "pullUpMainProc skip, emergent actions only within rule-recycle-test: " + action + ", lastMainProcPid=" + iIntValue, null);
                return;
            }
        }
        CoreService.f(4, action);
        gl0.p1.f254161d.a().getClass();
        m2.j("MicroMsg.proc.Manager", "#pullUpProc: ".concat(action), null);
        com.tencent.mm.ipcinvoker.d0.d(PROCESS_MAIN, new IPCString(action), gl0.e1.class, new gl0.m1(System.currentTimeMillis()));
        gl0.x0.f254243a.a("pullUp", new o4(action));
    }

    public boolean aa(b4 b4Var, Map map, PString pString) {
        mh0.b bVar;
        oh5 oh5Var;
        if (map != null && b4Var != null && b4Var.f395284e != null) {
            if ((map.get(".msgsource.enterprise_info.bizchat_id") != null) && b4Var.f395293q != null) {
                m2.j("MicroMsg.proc.LightPushServiceImpl", "Received biz chat msg, pull up main process to deal with it.", null);
                if (pString != null) {
                    pString.value = "abort-by-bizchat";
                }
                return true;
            }
            String str = b4Var.f395284e.f406577d;
            kotlin.jvm.internal.o.f(str, "toString(...)");
            String forcePushId = str.concat("@wxcontact");
            mh0.g gVar = mh0.g.f304931a;
            kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
            Object[] objArr = new Object[2];
            objArr[0] = forcePushId;
            r4 r4VarA = gVar.e().a();
            objArr[1] = r4VarA != null ? r4VarA.t(forcePushId, "") : null;
            m2.j("MicroMsg.LightPushKV", "getLightPushForceNotifyData name = %s, value = %s", objArr);
            r4 r4VarA2 = gVar.e().a();
            String strT = r4VarA2 != null ? r4VarA2.t(forcePushId, "") : null;
            if (x8.K0(strT)) {
                bVar = null;
            } else {
                bVar = new mh0.b("", 0L, 0L, 0, 0);
                kotlin.jvm.internal.o.d(strT);
                bVar.b(strT);
            }
            if ((bVar == null || bVar.d() || !bVar.c()) ? false : true) {
                m2.j("MicroMsg.proc.LightPushServiceImpl", "Received force notify message, pull up main process to deal with it.", null);
                if (pString != null) {
                    pString.value = "abort-by-force-notify";
                }
                return true;
            }
            if (b4Var.f395286g == 318767153 && (oh5Var = b4Var.f395287h) != null) {
                String str2 = oh5Var.f406577d;
                kotlin.jvm.internal.o.f(str2, "toString(...)");
                if (wk5.n0.y(str2, "forcePushId", false)) {
                    m2.j("MicroMsg.proc.LightPushServiceImpl", "Received force notify message with type MM_DATA_APPMSG_DYEING_TEMPLATE, pull up main process to deal with it.", null);
                    if (pString != null) {
                        pString.value = "abort-by-force-push-appmsg";
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public void da(Intent intent, String from) {
        kotlin.jvm.internal.o.g(intent, "intent");
        kotlin.jvm.internal.o.g(from, "from");
        ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
        long longExtra = intent.getLongExtra("notfiy_recv_time", 0L);
        if (longExtra > 0) {
            boolean z16 = x8.f182599a;
            long jCurrentTimeMillis = System.currentTimeMillis();
            ((rd5.t0) rd5.t0.f344539d).g(new r3(jCurrentTimeMillis - longExtra, jCurrentTimeMillis, longExtra, intent, from));
        }
    }

    public r4 fa() {
        r4 r4VarH = r4.H("acc-proc-life-stats.bin");
        kotlin.jvm.internal.o.f(r4VarH, "getMMKV(...)");
        return r4VarH;
    }

    public final List ga() {
        return (List) this.f364728d.getValue();
    }

    public boolean ma(int i16) {
        return i16 == 322 || i16 == 326 || i16 == 327 || i16 == 323 || i16 == 328 || i16 == 138 || i16 == 268369921 || i16 == 1000000205 || i16 == 39 || i16 == 6238;
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        super.onCreate(context);
        WakerLock.setReentrantGuard(nl.k.j(nl.k.T, null, 1, null));
    }

    public boolean sa(String procName) {
        kotlin.jvm.internal.o.g(procName, "procName");
        ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
        return gl0.p1.f254161d.a().j(procName);
    }

    public boolean ya() {
        ((com.tencent.mm.feature.performance.r4) ((lf3.h) bv4.n0.c(lf3.h.class))).getClass();
        return gl0.a3.f254075d.a().m();
    }
}
