package com.tencent.mm.booter;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.IBinder;
import android.os.Looper;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import com.tencent.mars.Mars;
import com.tencent.mars.comm.Alarm;
import com.tencent.mars.comm.PlatformComm;
import com.tencent.mars.comm.WakerLock;
import com.tencent.mars.magicbox.IPxxLogic;
import com.tencent.mars.smc.IDKey;
import com.tencent.matrix.lifecycle.supervisor.AppExplicitBackgroundOwner;
import com.tencent.mm.autogen.events.ReportWakeLockStatsEvent;
import com.tencent.mm.booter.NotifyReceiver;
import com.tencent.mm.platformtools.BroadcastHelper;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.service.ProcessService$MMProcessService;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import nt0.kc;

/* loaded from: classes11.dex */
public class CoreService extends Service implements com.tencent.mm.network.p0, com.tencent.mm.network.t2, PlatformComm.IResetProcess, PlatformComm.IReportCrash {

    /* renamed from: v */
    public static l f60326v;

    /* renamed from: w */
    public static final WakerLock[] f60327w = {null};

    /* renamed from: d */
    public com.tencent.mm.network.g1 f60328d;

    /* renamed from: e */
    public final p0 f60329e = new p0();

    /* renamed from: f */
    public boolean f60330f = true;

    /* renamed from: g */
    public boolean f60331g = false;

    /* renamed from: h */
    public boolean f60332h = false;

    /* renamed from: i */
    public k f60333i = null;

    /* renamed from: m */
    public final com.tencent.mm.sdk.platformtools.w2 f60334m = new c(this);

    /* renamed from: n */
    public int f60335n = -1;

    /* renamed from: o */
    public int f60336o = -1;

    /* renamed from: p */
    public long f60337p = 0;

    /* renamed from: q */
    public long f60338q = 0;

    /* renamed from: r */
    public long f60339r = 0;

    /* renamed from: s */
    public WakerLock f60340s = null;

    /* renamed from: t */
    public final yy0.j0 f60341t = new yy0.j0(180000, 3);

    /* renamed from: u */
    public final e4 f60342u = new e4(new i(this), false);

    /* renamed from: com.tencent.mm.booter.CoreService$3 */
    /* loaded from: classes10.dex */
    class AnonymousClass3 extends IListener<ReportWakeLockStatsEvent> {
        public AnonymousClass3(CoreService coreService, androidx.lifecycle.y yVar) {
            super(yVar);
            this.__eventId = 828172814;
        }

        @Override // com.tencent.mm.sdk.event.IListener
        public boolean callback(IEvent iEvent) {
            String str = ((ReportWakeLockStatsEvent) iEvent).f52039g.f213187a;
            if (x8.K0(str)) {
                return false;
            }
            ql3.f.INSTANCE.e(12900, str, true, false);
            return true;
        }
    }

    /* loaded from: classes8.dex */
    public static class InnerService extends Service {
        @Override // android.app.Service
        public IBinder onBind(Intent intent) {
            return null;
        }

        @Override // android.app.Service
        public void onCreate() {
            super.onCreate();
            try {
                startForeground(-1213, new Notification());
            } catch (NullPointerException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "set service for push exception:%s.", e16);
            }
            stopSelf();
        }

        @Override // android.app.Service
        public void onDestroy() {
            stopForeground(true);
            super.onDestroy();
        }
    }

    public static long c() {
        r4 r4VarH = r4.H("msg_receive_number");
        long j16 = r4VarH.getLong("send_num", 0L) + 1;
        r4VarH.putLong("send_num", j16);
        return j16;
    }

    public static IDKey d(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "idkeyPushSetupTimeReport %s %s", Integer.valueOf(i16), Integer.valueOf(i17));
        IDKey iDKey = new IDKey();
        iDKey.SetID(1391);
        iDKey.SetKey(i16);
        iDKey.SetValue(i17);
        return iDKey;
    }

    public static void f(int i16, String str) {
        if (t2.a()) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.g(context, "context");
            Intent intent = new Intent(com.tencent.mm.network.u2.d(), (Class<?>) NotifyReceiver.class);
            intent.putExtra("notify_option_type", i16);
            intent.putExtra("notify_uin", com.tencent.mm.network.u2.c().f67861n.f67779n);
            if (!TextUtils.isEmpty(str)) {
                intent.putExtra("notify_action", str);
            }
            t2.f60664a.b(context, intent, "act");
            return;
        }
        Intent intent2 = new Intent(com.tencent.mm.network.u2.d(), (Class<?>) NotifyReceiver.class);
        intent2.putExtra("notify_option_type", i16);
        intent2.putExtra("notify_uin", com.tencent.mm.network.u2.c().f67861n.f67779n);
        boolean z16 = x8.f182599a;
        intent2.putExtra("notfiy_recv_time", System.currentTimeMillis());
        if (!TextUtils.isEmpty(str)) {
            intent2.putExtra("notify_action", str);
        }
        try {
            long jC = c();
            intent2.putExtra("notfiy_sync_num", jC);
            intent2.putExtra("notify_from", "broadcast");
            com.tencent.mm.sdk.platformtools.a3.f181967h = false;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "sendToNotifyReceiverWithAction: syncNum=" + jC + ", action=" + str, null);
            com.tencent.mm.network.u2.d().sendBroadcast(intent2);
            intent2.setClass(com.tencent.mm.network.u2.d(), NotifyReceiver.NotifyReceiverService.class);
            intent2.putExtra("notify_from", "service");
            Intent intent3 = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) ProcessService$MMProcessService.class);
            gu4.h0.b("MicroMsg.CoreService", intent3);
            gu4.f0.e(intent2, "mm", true, intent3);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.f("MicroMsg.CoreService", "checker frequency limited hasDestroyed %s", e16.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:139:0x0107 A[Catch: Exception -> 0x010c, TryCatch #0 {Exception -> 0x010c, blocks: (B:93:0x003d, B:95:0x004b, B:101:0x0061, B:102:0x006a, B:107:0x0075, B:109:0x008b, B:111:0x0091, B:112:0x0098, B:139:0x0107, B:140:0x0109, B:113:0x009b, B:116:0x00a1, B:118:0x00a7, B:120:0x00ad, B:122:0x00bd, B:124:0x00c9, B:126:0x00d5, B:127:0x00d9, B:129:0x00dd, B:131:0x00e3, B:133:0x00e9, B:135:0x00f5, B:137:0x0101, B:99:0x0059, B:97:0x0054), top: B:163:0x003d, inners: #1 }] */
    @Override // com.tencent.mm.network.t2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.content.Context r9, boolean r10, java.lang.String r11, java.lang.String r12) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.booter.CoreService.a(android.content.Context, boolean, java.lang.String, java.lang.String):void");
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", "[COMPLETE EXIT]", null);
        com.tencent.mm.network.u2.h().b(3, 10000, "");
        Mars.onDestroy();
        try {
            MMReceivers$AlarmReceiver.c(getApplicationContext());
            MMReceivers$AlarmReceiver.d(getApplicationContext());
            Alarm.resetAlarm(getApplicationContext());
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CoreService", e16, "", new Object[0]);
        }
        com.tencent.mm.sdk.platformtools.m2.a();
        int iMyPid = Process.myPid();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iMyPid));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/booter/CoreService", "doExit", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        Process.killProcess(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(obj, "com/tencent/mm/booter/CoreService", "doExit", "()V", "android/os/Process_EXEC_", "killProcess", "(I)V");
    }

    public boolean e(int i16, int i17, String str, int i18, byte[] bArr) {
        if (rg0.k2.c(this)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "fully exited, no need to notify worker", null);
            return false;
        }
        if (i18 == -255) {
            i18 = 138;
        }
        boolean z16 = nl.w.f312609a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NotifyPowerInspector", "pushNotify: func=" + i18, null);
        if (AppExplicitBackgroundOwner.INSTANCE.isBackground()) {
            nl.w.f312626r.accept(Integer.valueOf(i18));
        }
        if (new m(this, 2, i18, bArr, null).b()) {
            return true;
        }
        g(i18, bArr);
        return true;
    }

    public final void g(int i16, byte[] bArr) {
        byte[] bArr2 = bArr;
        if (t2.a()) {
            Intent intent = new Intent(this, (Class<?>) NotifyReceiver.class);
            intent.putExtra("notify_option_type", 2);
            intent.putExtra("notify_uin", com.tencent.mm.network.u2.c().f67861n.f67779n);
            intent.putExtra("notify_respType", i16);
            intent.putExtra("notify_respBuf", bArr2);
            intent.putExtra("notify_skey", com.tencent.mm.network.u2.c().f67861n.p(1));
            t2.f60664a.b(this, intent, "msg");
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) NotifyReceiver.class);
        intent2.putExtra("notify_option_type", 2);
        intent2.putExtra("notify_uin", this.f60328d.f67861n.f67779n);
        intent2.putExtra("notify_respType", i16);
        intent2.putExtra("notify_respBuf", bArr2);
        intent2.putExtra("notify_skey", this.f60328d.f67861n.p(1));
        boolean z16 = x8.f182599a;
        intent2.putExtra("notfiy_recv_time", System.currentTimeMillis());
        try {
            long jC = c();
            intent2.putExtra("notfiy_sync_num", jC);
            intent2.putExtra("notify_from", "broadcast");
            com.tencent.mm.sdk.platformtools.a3.f181967h = false;
            StringBuilder sb6 = new StringBuilder("sendToNotifyReceiverWithBuffer: syncNum=");
            sb6.append(jC);
            sb6.append(", action=");
            sb6.append(intent2.getAction());
            sb6.append(", type=");
            sb6.append(i16);
            sb6.append(", bufLen=");
            byte[] bArr3 = new byte[0];
            if (bArr2 == null) {
                bArr2 = bArr3;
            }
            sb6.append(bArr2.length);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", sb6.toString(), null);
            sendBroadcast(intent2);
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(1042L, 60L, 1L, false);
            nu0.b.b(i16, jC);
            intent2.setClass(this, NotifyReceiver.NotifyReceiverService.class);
            intent2.putExtra("notify_from", "service");
            Intent intent3 = new Intent(com.tencent.mm.sdk.platformtools.a3.f181960a, (Class<?>) ProcessService$MMProcessService.class);
            gu4.h0.b("MicroMsg.CoreService", intent3);
            gu4.f0.e(intent2, "mm", true, intent3);
            fVar.idkeyStat(1042L, 62L, 1L, false);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "dknot sendBroadcast  failed:%s", c4.c(th6));
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        int iMyPid = Process.myPid();
        Objects.toString(Thread.currentThread());
        if (iMyPid != this.f60336o) {
            this.f60336o = iMyPid;
            ql3.f fVar = ql3.f.INSTANCE;
            fVar.idkeyStat(99L, 147L, 1L, false);
            if (intent != null && "auto".equals(intent.getStringExtra("START_TYPE"))) {
                fVar.idkeyStat(99L, 146L, 1L, false);
            }
            int iElapsedRealtime = (int) (SystemClock.elapsedRealtime() - rg0.c2.f345476a);
            ArrayList arrayList = new ArrayList();
            arrayList.add(d(5, iElapsedRealtime));
            long j16 = iElapsedRealtime;
            arrayList.add(d(j16 <= 1000 ? 10 : j16 <= 2000 ? 11 : j16 <= 3000 ? 12 : j16 <= 4000 ? 13 : j16 <= 5000 ? 14 : j16 <= 7000 ? 15 : j16 <= 10000 ? 16 : j16 <= 15000 ? 17 : j16 <= 20000 ? 18 : j16 <= 30000 ? 19 : j16 <= 40000 ? 20 : j16 <= 50000 ? 21 : j16 <= 60000 ? 22 : j16 <= 120000 ? 23 : j16 <= 180000 ? 24 : j16 <= 300000 ? 25 : j16 <= 420000 ? 26 : j16 <= 600000 ? 27 : 28, 1));
            arrayList.add(d(0, 1));
            fVar.b(arrayList, false);
            ((rd5.t0) rd5.t0.f344539d).j(new g(this), 3000L);
        }
        return this.f60328d;
    }

    @Override // android.app.Service
    public void onCreate() {
        WakerLock[] wakerLockArr;
        NetworkInfo activeNetworkInfo;
        try {
            Objects.toString(Thread.currentThread());
            super.onCreate();
            try {
                int i16 = BroadcastHelper.f68220a;
                k kVar = (k) BroadcastHelper.class.newInstance();
                this.f60333i = kVar;
                kVar.registerBroadcasts();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "onCreate Class.forName(com.tencent.mm.platformtools.BroadcastHelper) Exception = %s ", e16.getMessage());
            }
            q3 q3Var = new q3(Looper.getMainLooper());
            Mars.init(com.tencent.mm.sdk.platformtools.a3.f181960a, q3Var);
            IPxxLogic.setCallBack(new com.tencent.mm.network.u0());
            IPxxLogic.checkAndReportUploadTask();
            nl.k kVar2 = nl.k.W;
            kVar2.getClass();
            if (nl.k.l(kVar2, null, 1, null) > 0) {
                AppExplicitBackgroundOwner.INSTANCE.addLifecycleCallback(new d(this, q3Var));
            }
            this.f60332h = nl.k.Y.h();
            jf0.h.a();
            new IListener<ReportWakeLockStatsEvent>(this, com.tencent.mm.app.b0.f50648d) { // from class: com.tencent.mm.booter.CoreService.3
                public AnonymousClass3(CoreService this, androidx.lifecycle.y yVar) {
                    super(yVar);
                    this.__eventId = 828172814;
                }

                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    String str = ((ReportWakeLockStatsEvent) iEvent).f52039g.f213187a;
                    if (x8.K0(str)) {
                        return false;
                    }
                    ql3.f.INSTANCE.e(12900, str, true, false);
                    return true;
                }
            }.alive();
            com.tencent.mm.network.u2.a();
            com.tencent.mm.sdk.platformtools.w2 w2Var = this.f60334m;
            com.tencent.mm.sdk.platformtools.x2.f182580i = true;
            com.tencent.mm.sdk.platformtools.x2.f182579h = w2Var;
            if (PlatformComm.resetprocessimp == null) {
                PlatformComm.resetprocessimp = this;
            }
            if (PlatformComm.reportCrashImp == null) {
                PlatformComm.reportCrashImp = this;
            }
            com.tencent.mm.network.u2.k().f68019d = q3Var;
            com.tencent.mm.network.u2.k().f68018c = getApplicationContext();
            com.tencent.mm.network.u2.k().f68016a = new com.tencent.mm.network.v2();
            com.tencent.mm.network.u2.k().f68017b = new com.tencent.mm.network.x2();
            if (!((ArrayList) com.tencent.mm.network.u2.k().f68020e).contains(this)) {
                ((ArrayList) com.tencent.mm.network.u2.k().f68020e).add(this);
            }
            com.tencent.mm.network.u2.k().f68024i = new com.tencent.mm.network.j2();
            com.tencent.mm.network.g1 g1VarC = com.tencent.mm.network.u2.c();
            this.f60328d = g1VarC;
            if (g1VarC == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "autoAuth is null and new one", null);
                com.tencent.mm.network.g1 g1Var = new com.tencent.mm.network.g1(com.tencent.mm.network.u2.e());
                this.f60328d = g1Var;
                com.tencent.mm.network.u2.m(g1Var);
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", "autoAuth is not null and reset", null);
                this.f60328d.reset();
            }
            Mars.onCreate(true);
            if (com.tencent.mm.network.u2.h() == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "NetTaskAdapter is null and new one", null);
                com.tencent.mm.network.u2.k().f68022g = new com.tencent.mm.network.n2();
            } else {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", "NetTaskAdapter is not null and reset", null);
                com.tencent.mm.network.u2.h().i();
            }
            if (com.tencent.mm.network.u2.f() == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "NetNotifyAdapter is null and new one", null);
                com.tencent.mm.network.u2.k().f68023h = new com.tencent.mm.network.k2();
                com.tencent.mm.network.u2.f().f67925a = this;
            }
            s sVar = ((vg0.c) rg0.j1.p().a()).f381494g;
            if (sVar == null) {
                ((vg0.c) rg0.j1.p().a()).f381494g = s.b(getApplicationContext());
                sVar = ((vg0.c) rg0.j1.p().a()).f381494g;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "summerauths init debug here[%s]", sVar);
            }
            sVar.f(sVar.f60657f);
            MMReceivers$AlarmReceiver.c(getApplicationContext());
            MMReceivers$AlarmReceiver.a(getApplicationContext());
            try {
                activeNetworkInfo = ((ConnectivityManager) getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CoreService", e17, "", new Object[0]);
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "getActiveNetworkInfo failed. %s", e17.getMessage());
                activeNetworkInfo = null;
            }
            if (activeNetworkInfo == null || activeNetworkInfo.getState() != NetworkInfo.State.CONNECTED) {
                Object[] objArr = new Object[1];
                objArr[0] = activeNetworkInfo == null ? "null" : activeNetworkInfo.getState();
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "networkInfo.state: %s", objArr);
                com.tencent.mm.network.u2.g().f68029b = false;
                com.tencent.mm.network.u2.i().c(0);
            } else {
                com.tencent.mm.network.u2.g().f68029b = true;
                com.tencent.mm.network.u2.i().c(6);
            }
            ((com.tencent.mm.plugin.zero.n1) ((co4.v) bv4.n0.c(co4.v.class))).f178451f.h(this);
            x3.i(new f(this), 1000L);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "CoreService OnCreate ", null);
            ((rd5.t0) rd5.t0.f344539d).g(new CoreService$$a());
            try {
                WakerLock[] wakerLockArr2 = f60327w;
                synchronized (wakerLockArr2) {
                    WakerLock wakerLock = wakerLockArr2[0];
                    if (wakerLock != null) {
                        wakerLock.unLock();
                    }
                }
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CoreService", th6, "[-] Fail to call stopAvoidingHibernating().", new Object[0]);
            }
        } catch (Throwable th7) {
            try {
                wakerLockArr = f60327w;
            } catch (Throwable th8) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.CoreService", th8, "[-] Fail to call stopAvoidingHibernating().", new Object[0]);
            }
            synchronized (wakerLockArr) {
                WakerLock wakerLock2 = wakerLockArr[0];
                if (wakerLock2 != null) {
                    wakerLock2.unLock();
                }
                throw th7;
            }
        }
    }

    @Override // android.app.Service
    public void onDestroy() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "onDestroy~~~ threadID:" + Thread.currentThread(), null);
        try {
            ((com.tencent.mm.plugin.zero.n1) ((co4.v) bv4.n0.c(co4.v.class))).f178451f.c(this);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "onDestroy onDestroy() mCoreServiceLifecycleCallbacks Exception: %s", e16.getMessage());
        }
        SparseArray sparseArray = jf0.h.f279609a;
        if (jf0.g.f279603a > 0) {
            com.tencent.mm.sdk.platformtools.a3.f181960a.unregisterReceiver(jf0.g.f279608f);
            jf0.g.d();
            jf0.g.f279603a = 0;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WakeLockStatsManager", "WakeLockStatsManager is detached from process [%s]", com.tencent.mm.app.z.f51272c);
        }
        super.onDestroy();
        b();
        k kVar = this.f60333i;
        if (kVar != null) {
            try {
                kVar.unRegisterBroadcasts();
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreService", "onDestroy unRegisterBroadcasts() Exception = %s ", e17.getMessage());
            }
        }
    }

    @Override // android.app.Service
    public void onRebind(Intent intent) {
        Objects.toString(Thread.currentThread());
        super.onRebind(intent);
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i16, int i17) {
        int iMyPid = Process.myPid();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "onStartCommand lastpid:%d  pid:%d flags:%d startId:%d", Integer.valueOf(this.f60335n), Integer.valueOf(iMyPid), Integer.valueOf(i16), Integer.valueOf(i17));
        if (iMyPid == this.f60335n) {
            return 1;
        }
        this.f60335n = iMyPid;
        ql3.f fVar = ql3.f.INSTANCE;
        fVar.idkeyStat(99L, 141L, 1L, false);
        if (intent == null || !"auto".equals(intent.getStringExtra("START_TYPE"))) {
            return 1;
        }
        fVar.idkeyStat(99L, 140L, 1L, false);
        return 1;
    }

    @Override // android.app.Service
    public boolean onUnbind(Intent intent) {
        Objects.toString(Thread.currentThread());
        com.tencent.mm.network.u2.g().f68028a = null;
        com.tencent.mm.network.u2.k().f68024i.getClass();
        return super.onUnbind(intent);
    }

    @Override // com.tencent.mars.comm.PlatformComm.IReportCrash
    public void reportIdkey() {
        r4 r4VarH = r4.H("alarm_crash");
        if (kc.a() - r4VarH.getLong("report_time", 0L) > 86400000) {
            r4VarH.putLong("report_time", kc.a());
            ql3.f.INSTANCE.idkeyStat(1204L, 0L, 1L, false);
        }
    }

    @Override // com.tencent.mars.comm.PlatformComm.IResetProcess
    public void restartProcess() {
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreService", "restartProcess", null);
        b();
    }
}
