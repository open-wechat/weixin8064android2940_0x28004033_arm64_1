package com.tencent.mm.app;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Process;
import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.booter.CoreService;
import com.tencent.mm.repairer.config.msgsend.RepairerConfigDispatcherResetFix;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tmediacodec.codec.CodecError;
import com.tencent.tinker.loader.hotplug.EnvConsts;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;

/* loaded from: classes9.dex */
public class e0 implements ServiceConnection {

    /* renamed from: m */
    public static boolean f50706m;

    /* renamed from: n */
    public static final Object f50707n = new Object();

    /* renamed from: o */
    public static final String f50708o = com.tencent.mm.sdk.platformtools.a3.f181961b + ":push";

    /* renamed from: p */
    public static int f50709p = 0;

    /* renamed from: q */
    public static int f50710q = CodecError.DEQUEUEINPUTBUFFER_ILLEGAL;

    /* renamed from: d */
    public final ReentrantLock f50711d = new ReentrantLock();

    /* renamed from: e */
    public boolean f50712e = false;

    /* renamed from: f */
    public IBinder f50713f = null;

    /* renamed from: g */
    public final g0 f50714g = new g0(this);

    /* renamed from: h */
    public long f50715h = 0;

    /* renamed from: i */
    public long f50716i = 0;

    public static int b(String str) {
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "getPicByProcessName() processName == null", null);
            return -1;
        }
        try {
            List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService(EnvConsts.ACTIVITY_MANAGER_SRVNAME)).getRunningAppProcesses();
            if (runningAppProcesses == null) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "getPicByProcessName() processes == null", null);
                return -1;
            }
            for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
                if (runningAppProcessInfo.processName.equals(str)) {
                    return runningAppProcessInfo.pid;
                }
            }
            return -1;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "getPidByProcessName() %s %s %s", str, e16.getClass().getSimpleName(), e16.getMessage());
            return -1;
        }
    }

    public static int c(boolean z16) {
        int i16 = f50710q;
        if (z16) {
            int i17 = f50709p + 1;
            f50709p = i17;
            if (i17 == 5 && i16 < 600000) {
                int i18 = i16 + 20000;
                f50710q = i18;
                f50709p = 0;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "ZOMBIE_CHECK_TIME:%s", Integer.valueOf(i18));
            }
        }
        return i16;
    }

    public static void d(int i16) {
        try {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i16));
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/app/CoreServiceConnection", "killProcess", "(I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
            Process.killProcess(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(obj, "com/tencent/mm/app/CoreServiceConnection", "killProcess", "(I)V", "android/os/Process_EXEC_", "killProcess", "(I)V");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "killProcess %s, %s %s", Integer.valueOf(i16), e16.getClass().getSimpleName(), e16.getMessage());
        }
    }

    public static void e() {
        int iB = b(f50708o);
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "killPushProcess() pid = %s, stack[%s]", Integer.valueOf(iB), new com.tencent.mm.sdk.platformtools.c4());
        d(iB);
    }

    public void a(Context context) {
        int[] iArr = ol.a.f320369a;
        rg0.c2.b("bindCore");
        try {
            this.f50711d.lock();
            IBinder iBinder = this.f50713f;
            boolean z16 = iBinder != null && iBinder.isBinderAlive();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "enter bindCore, isBinding: %b, binderAlive: %b", Boolean.valueOf(this.f50712e), Boolean.valueOf(z16));
            boolean z17 = this.f50712e;
            if (z17 || z16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreServiceConnection", "bindCore reenter, isBinding: %b, binderAlive: %b, return directly.", Boolean.valueOf(z17), Boolean.valueOf(z16));
                return;
            }
            this.f50711d.unlock();
            if (com.tencent.mm.booter.o.d()) {
                Intent intent = new Intent(context, (Class<?>) CoreService.class);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "prepare dispatcher / bind core service", null);
                try {
                    if (!context.bindService(intent, this, 1)) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "bindService failed, may be caused by some crashes", null);
                        return;
                    }
                    try {
                        this.f50711d.lock();
                        this.f50712e = true;
                        this.f50711d.unlock();
                        synchronized (f50707n) {
                            if (!f50706m) {
                                f50706m = true;
                                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "ZombieWaker posted.", null);
                                com.tencent.mm.sdk.platformtools.x3.i(this.f50714g, c(false));
                            }
                        }
                        return;
                    } finally {
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "CoreServiceConnection bindService Exception:%s", e16.getMessage());
                    return;
                }
            }
            if (!com.tencent.mm.booter.n.a(context, "noop", false)) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "ensureServiceInstance return false", null);
                return;
            }
            try {
                this.f50711d.lock();
                this.f50712e = true;
                this.f50711d.unlock();
                synchronized (f50707n) {
                    if (!f50706m) {
                        f50706m = true;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "ZombieWaker posted.", null);
                        com.tencent.mm.sdk.platformtools.x3.i(this.f50714g, c(false));
                    }
                }
                Intent intent2 = new Intent(context, (Class<?>) CoreService.class);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "prepare dispatcher / bind core service", null);
                try {
                    if (context.bindService(intent2, this, 1)) {
                        return;
                    }
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "bindService failed, may be caused by some crashes", null);
                    try {
                        this.f50711d.lock();
                        this.f50712e = false;
                        this.f50711d.unlock();
                        com.tencent.mm.booter.o.g();
                    } finally {
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.CoreServiceConnection", "bindCore() bindService Exception:%S", e17.getMessage());
                }
            } finally {
            }
        } finally {
        }
    }

    public final void f(final ComponentName componentName, final IBinder iBinder, final long j16) {
        Runnable runnable = new Runnable(componentName, iBinder, j16) { // from class: com.tencent.mm.app.e0$$a

            /* renamed from: e, reason: collision with root package name */
            public final /* synthetic */ IBinder f50718e;

            /* renamed from: f, reason: collision with root package name */
            public final /* synthetic */ long f50719f;

            {
                this.f50718e = iBinder;
                this.f50719f = j16;
            }

            /* JADX WARN: Removed duplicated region for block: B:106:0x032d A[Catch: all -> 0x034f, TRY_LEAVE, TryCatch #7 {all -> 0x034f, blocks: (B:98:0x0306, B:100:0x0311, B:102:0x031e, B:104:0x0322, B:105:0x0329, B:106:0x032d), top: B:143:0x0306 }] */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 935
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.e0$$a.run():void");
            }
        };
        boolean z16 = qy1.d.g().c(new RepairerConfigDispatcherResetFix()) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "onServiceConnectedInThreadPool() called resetFix:%s", Boolean.valueOf(z16));
        if (z16) {
            ((rd5.t0) rd5.t0.f344539d).h(runnable, "MicroMsg.CoreServiceConnection");
        } else {
            ((rd5.t0) rd5.t0.f344539d).g(runnable);
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        this.f50715h = jElapsedRealtime;
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreServiceConnection", "onServiceConnected:%s", Long.valueOf(jElapsedRealtime));
        b(f50708o);
        if (!com.tencent.mm.booter.o.d()) {
            if (((vg0.c) rg0.j1.p().a()).a()) {
                synchronized (f50707n) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "remove zombie killer.", null);
                    g0 g0Var = this.f50714g;
                    com.tencent.mm.sdk.platformtools.x3.l(g0Var);
                    g0Var.f50780d = 0;
                    f50706m = false;
                }
                try {
                    this.f50711d.lock();
                    this.f50712e = false;
                    this.f50713f = iBinder;
                    this.f50711d.unlock();
                    f(componentName, iBinder, jElapsedRealtime);
                    return;
                } finally {
                }
            }
            return;
        }
        if (iBinder == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreServiceConnection", "onServiceConnected binder == null", null);
            return;
        }
        if (((vg0.c) rg0.j1.p().a()).a()) {
            synchronized (f50707n) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "remove zombie killer.", null);
                g0 g0Var2 = this.f50714g;
                com.tencent.mm.sdk.platformtools.x3.l(g0Var2);
                g0Var2.f50780d = 0;
                f50706m = false;
            }
            try {
                this.f50711d.lock();
                this.f50712e = false;
                IBinder iBinder2 = this.f50713f;
                if (iBinder2 != null) {
                    if (iBinder2.hashCode() == iBinder.hashCode()) {
                        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreServiceConnection", "onServiceConnected binder == serviceBinder", null);
                        return;
                    }
                }
                this.f50713f = iBinder;
                this.f50711d.unlock();
                f(componentName, iBinder, jElapsedRealtime);
            } finally {
            }
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(final ComponentName componentName) {
        final long j16 = this.f50715h;
        if (((vg0.c) rg0.j1.p().a()).a()) {
            boolean z16 = qy1.d.g().c(new RepairerConfigDispatcherResetFix()) == 1;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.CoreServiceConnection", "onServiceDisconnected connectTime:%s resetFix:%s", Long.valueOf(j16), Boolean.valueOf(z16));
            try {
                this.f50711d.lock();
                this.f50712e = false;
                this.f50713f = null;
                this.f50711d.unlock();
                Runnable runnable = new Runnable(componentName, j16) { // from class: com.tencent.mm.app.e0$$b

                    /* renamed from: e, reason: collision with root package name */
                    public final /* synthetic */ long f50721e;

                    {
                        this.f50721e = j16;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        e0 e0Var = this.f50720d;
                        e0Var.getClass();
                        long j17 = this.f50721e;
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "onServiceDisconnectedImpl() called with connectTime=%s", Long.valueOf(j17));
                        long j18 = e0Var.f50716i;
                        boolean z17 = true;
                        boolean z18 = j17 < j18;
                        IBinder iBinder = e0Var.f50713f;
                        boolean z19 = iBinder != null && iBinder.isBinderAlive();
                        if (!z19 && !e0Var.f50712e) {
                            z17 = false;
                        }
                        int iC = qy1.d.g().c(new RepairerConfigDispatcherResetFix());
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreServiceConnection", "tryReportDisconnect() connectTime:%s lastConnectImplTime:%s isDisconnectTimeError:%s isError:%s fixSwitch:%s", Long.valueOf(j17), Long.valueOf(j18), Boolean.valueOf(z18), Boolean.valueOf(z17), Integer.valueOf(iC));
                        ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
                        errorMsgInfoStruct.f53339e = 2878L;
                        errorMsgInfoStruct.f53343i = z17 ? 1L : 0L;
                        errorMsgInfoStruct.f53344j = z19 ? 1L : 0L;
                        errorMsgInfoStruct.f53345k = e0Var.f50712e ? 1L : 0L;
                        errorMsgInfoStruct.r(com.tencent.mm.sdk.platformtools.z.f182620e);
                        errorMsgInfoStruct.s(z18 ? "1" : "0");
                        errorMsgInfoStruct.t(String.valueOf(iC));
                        errorMsgInfoStruct.o();
                        errorMsgInfoStruct.k();
                        if (!rg0.j1.b().n() || rg0.m.s()) {
                            rg0.j1.i();
                            rg0.j1.n().f345592b.u();
                            rg0.j1.i();
                            rg0.j1.n().f345592b.t();
                            return;
                        }
                        rg0.j1.i();
                        rg0.j1.n().f345592b.f();
                        rg0.j1.i();
                        rg0.j1.n().f345592b.u();
                        e0Var.a(com.tencent.mm.sdk.platformtools.a3.f181960a);
                    }
                };
                if (z16) {
                    ((rd5.t0) rd5.t0.f344539d).h(runnable, "MicroMsg.CoreServiceConnection");
                } else {
                    ol.j.f320412g.a(runnable);
                }
            } catch (Throwable th6) {
                this.f50711d.unlock();
                throw th6;
            }
        }
    }
}
