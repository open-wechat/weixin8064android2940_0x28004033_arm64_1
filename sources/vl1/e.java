package vl1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.PowerManager;
import android.os.Process;
import com.tencent.mm.feature.performance.p4;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.wcdb.database.SQLiteDatabaseCorruptException;
import com.tencent.wcdb.support.CancellationSignal;
import com.tencent.wcdb.support.OperationCanceledException;
import io1.g1;
import io1.p0;
import io1.r0;
import io1.t0;
import io1.v0;
import io1.z0;
import p53.n1;
import p53.o1;

/* loaded from: classes10.dex */
public final class e extends BroadcastReceiver {

    /* renamed from: a, reason: collision with root package name */
    public volatile CancellationSignal f384221a;

    /* renamed from: b, reason: collision with root package name */
    public volatile de5.c f384222b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f384223c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f384224d;

    public e() {
        int intExtra;
        Context context = a3.f181960a;
        Intent intentRegisterReceiver = context.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
        boolean z16 = false;
        if (intentRegisterReceiver != null && ((intExtra = intentRegisterReceiver.getIntExtra("status", -1)) == 2 || intExtra == 5)) {
            z16 = true;
        }
        this.f384223c = z16;
        Object systemService = context.getSystemService("power");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        this.f384224d = ((PowerManager) systemService).isInteractive();
    }

    public final void a() {
        m2.j("MicroMsg.CalcWxNewService", "mCancellationSignal cancel", null);
        de5.c cVar = this.f384222b;
        if (cVar != null) {
            cVar.cancel(false);
        }
        this.f384222b = null;
        CancellationSignal cancellationSignal = this.f384221a;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        this.f384221a = null;
        m2.j("MicroMsg.CalcWxNewService", "mCancellationSignal cancel done", null);
    }

    public final boolean b() {
        x xVar;
        long jCurrentTimeMillis;
        int iMyTid;
        m2.i("MicroMsg.CalcWxNewService", "start to calc");
        this.f384221a = new CancellationSignal();
        try {
            try {
                try {
                    xVar = x.f384279a;
                    xVar.t(true);
                    jCurrentTimeMillis = System.currentTimeMillis();
                    xu4.f.p();
                    ((p4) x.b(xVar)).b(14);
                    iMyTid = Process.myTid();
                    x.a(xVar).add(Integer.valueOf(iMyTid));
                } catch (OperationCanceledException e16) {
                    m2.i("MicroMsg.CalcWxNewService", "Calculation cancelled.");
                    m2.n("MicroMsg.CalcWxNewService", e16, "OperationCanceledException", new Object[0]);
                } catch (Exception e17) {
                    m2.n("MicroMsg.CalcWxNewService", e17, "Calculation failed.", new Object[0]);
                    if (e17.getMessage() != null) {
                        String message = e17.getMessage();
                        kotlin.jvm.internal.o.d(message);
                        if (wk5.n0.A(message, "Linkify Failed", false, 2, null)) {
                            if (a0.g()) {
                                int iMyPid = Process.myPid();
                                je0.a aVar = new je0.a();
                                je0.c.d(iMyPid, aVar);
                                Object obj = new Object();
                                ie0.a.d(obj, aVar.b(), "com/tencent/mm/plugin/calcwx/CalcWxNewService$MyBroadcastReceiver", "doCalc", "()Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                                Process.killProcess(((Integer) aVar.a(0)).intValue());
                                ie0.a.f(obj, "com/tencent/mm/plugin/calcwx/CalcWxNewService$MyBroadcastReceiver", "doCalc", "()Z", "android/os/Process_EXEC_", "killProcess", "(I)V");
                            } else {
                                if (r4.G().getBoolean("LinkifyError", false)) {
                                    m0.f384259a.i();
                                }
                                if (r4.G().getBoolean("DownloadMigrationError", false)) {
                                    m0.f384259a.h();
                                }
                                x.f384279a.l().C3(65536, Long.valueOf(System.currentTimeMillis()));
                            }
                        }
                    }
                }
            } catch (SQLiteDatabaseCorruptException e18) {
                m2.n("MicroMsg.CalcWxNewService", e18, "Database Corrupt", new Object[0]);
            }
            try {
                xVar.w(false, this.f384221a);
                x.a(xVar).remove(Integer.valueOf(iMyTid));
                ((p4) x.b(xVar)).a(14);
                ((p4) x.b(xVar)).b(15);
                int iMyTid2 = Process.myTid();
                x.a(xVar).add(Integer.valueOf(iMyTid2));
                try {
                    x.e(xVar, this.f384221a);
                    x.a(xVar).remove(Integer.valueOf(iMyTid2));
                    ((p4) x.b(xVar)).a(15);
                    ((p4) x.b(xVar)).b(1);
                    int iMyTid3 = Process.myTid();
                    x.a(xVar).add(Integer.valueOf(iMyTid3));
                    try {
                        xVar.r(new c(jCurrentTimeMillis), this.f384221a);
                        x.a(xVar).remove(Integer.valueOf(iMyTid3));
                        ((p4) x.b(xVar)).a(1);
                        ((p4) x.b(xVar)).b(19);
                        int iMyTid4 = Process.myTid();
                        x.a(xVar).add(Integer.valueOf(iMyTid4));
                        try {
                            v0.b(this.f384221a);
                            v0.a();
                            x.a(xVar).remove(Integer.valueOf(iMyTid4));
                            ((p4) x.b(xVar)).a(19);
                            ((p4) x.b(xVar)).b(20);
                            int iMyTid5 = Process.myTid();
                            x.a(xVar).add(Integer.valueOf(iMyTid5));
                            try {
                                n1.a(o1.f324448a, this.f384221a, 0, 2, null);
                                x.a(xVar).remove(Integer.valueOf(iMyTid5));
                                ((p4) x.b(xVar)).a(20);
                                ((p4) x.b(xVar)).b(18);
                                int iMyTid6 = Process.myTid();
                                x.a(xVar).add(Integer.valueOf(iMyTid6));
                                try {
                                    r0.h(r0.f271663a, false, 1, null);
                                    x.a(xVar).remove(Integer.valueOf(iMyTid6));
                                    ((p4) x.b(xVar)).a(18);
                                    ((p4) x.b(xVar)).b(18);
                                    iMyTid6 = Process.myTid();
                                    x.a(xVar).add(Integer.valueOf(iMyTid6));
                                    try {
                                        t0.f271679a.c(this.f384221a);
                                        x.a(xVar).remove(Integer.valueOf(iMyTid6));
                                        ((p4) x.b(xVar)).a(18);
                                        ((p4) x.b(xVar)).b(12);
                                        int iMyTid7 = Process.myTid();
                                        x.a(xVar).add(Integer.valueOf(iMyTid7));
                                        try {
                                            x.f(xVar, this.f384221a);
                                            x.a(xVar).remove(Integer.valueOf(iMyTid7));
                                            ((p4) x.b(xVar)).a(12);
                                            ((p4) x.b(xVar)).b(9);
                                            int iMyTid8 = Process.myTid();
                                            x.a(xVar).add(Integer.valueOf(iMyTid8));
                                            try {
                                                p0.f271627a.b(this.f384221a);
                                                x.a(xVar).remove(Integer.valueOf(iMyTid8));
                                                ((p4) x.b(xVar)).a(9);
                                                ((p4) x.b(xVar)).b(11);
                                                int iMyTid9 = Process.myTid();
                                                x.a(xVar).add(Integer.valueOf(iMyTid9));
                                                try {
                                                    xVar.s(new long[]{0, 16385}, this.f384221a);
                                                    x.a(xVar).remove(Integer.valueOf(iMyTid9));
                                                    ((p4) x.b(xVar)).a(11);
                                                    ((p4) x.b(xVar)).b(16);
                                                    int iMyTid10 = Process.myTid();
                                                    x.a(xVar).add(Integer.valueOf(iMyTid10));
                                                    try {
                                                        io1.m mVar = io1.m.f271586a;
                                                        mVar.b(this.f384221a);
                                                        x.a(xVar).remove(Integer.valueOf(iMyTid10));
                                                        ((p4) x.b(xVar)).a(16);
                                                        ((p4) x.b(xVar)).b(17);
                                                        int iMyTid11 = Process.myTid();
                                                        x.a(xVar).add(Integer.valueOf(iMyTid11));
                                                        try {
                                                            mVar.m(this.f384221a);
                                                            x.a(xVar).remove(Integer.valueOf(iMyTid11));
                                                            ((p4) x.b(xVar)).a(17);
                                                            ((p4) x.b(xVar)).b(2);
                                                            int iMyTid12 = Process.myTid();
                                                            x.a(xVar).add(Integer.valueOf(iMyTid12));
                                                            try {
                                                                xVar.l().d1(this.f384221a);
                                                                x.a(xVar).remove(Integer.valueOf(iMyTid12));
                                                                ((p4) x.b(xVar)).a(2);
                                                                ((p4) x.b(xVar)).b(3);
                                                                int iMyTid13 = Process.myTid();
                                                                x.a(xVar).add(Integer.valueOf(iMyTid13));
                                                                try {
                                                                    xVar.l().g1(this.f384221a);
                                                                    x.a(xVar).remove(Integer.valueOf(iMyTid13));
                                                                    ((p4) x.b(xVar)).a(3);
                                                                    ((p4) x.b(xVar)).b(10);
                                                                    int iMyTid14 = Process.myTid();
                                                                    x.a(xVar).add(Integer.valueOf(iMyTid14));
                                                                    try {
                                                                        xVar.u(this.f384221a);
                                                                        x.a(xVar).remove(Integer.valueOf(iMyTid14));
                                                                        ((p4) x.b(xVar)).a(10);
                                                                        ((p4) x.b(xVar)).b(4);
                                                                        int iMyTid15 = Process.myTid();
                                                                        x.a(xVar).add(Integer.valueOf(iMyTid15));
                                                                        try {
                                                                            x.g(xVar, this.f384221a);
                                                                            x.a(xVar).remove(Integer.valueOf(iMyTid15));
                                                                            ((p4) x.b(xVar)).a(4);
                                                                            if (g1.f271519e.b()) {
                                                                                ((rd5.t0) rd5.t0.f344539d).h(b.f384213d, "ReportStorageDetailedTask");
                                                                            }
                                                                            ((p4) x.b(xVar)).b(6);
                                                                            int iMyTid16 = Process.myTid();
                                                                            x.a(xVar).add(Integer.valueOf(iMyTid16));
                                                                            try {
                                                                                p0.a(this.f384221a);
                                                                                x.a(xVar).remove(Integer.valueOf(iMyTid16));
                                                                                ((p4) x.b(xVar)).a(6);
                                                                                ((p4) x.b(xVar)).b(7);
                                                                                int iMyTid17 = Process.myTid();
                                                                                x.a(xVar).add(Integer.valueOf(iMyTid17));
                                                                                try {
                                                                                    z0.f271709a.a(this.f384221a);
                                                                                    x.a(xVar).remove(Integer.valueOf(iMyTid17));
                                                                                    ((p4) x.b(xVar)).a(7);
                                                                                    ((p4) x.b(xVar)).b(8);
                                                                                    int iMyTid18 = Process.myTid();
                                                                                    x.a(xVar).add(Integer.valueOf(iMyTid18));
                                                                                    try {
                                                                                        xVar.m(this.f384221a);
                                                                                        x.a(xVar).remove(Integer.valueOf(iMyTid18));
                                                                                        ((p4) x.b(xVar)).a(8);
                                                                                        xVar.t(false);
                                                                                        xu4.f.u();
                                                                                        if (this.f384221a != null) {
                                                                                            CancellationSignal cancellationSignal = this.f384221a;
                                                                                            kotlin.jvm.internal.o.d(cancellationSignal);
                                                                                            if (!cancellationSignal.isCanceled()) {
                                                                                                return true;
                                                                                            }
                                                                                        }
                                                                                        return false;
                                                                                    } catch (Throwable th6) {
                                                                                        x.a(xVar).remove(Integer.valueOf(iMyTid18));
                                                                                        ((p4) x.b(xVar)).a(8);
                                                                                        throw th6;
                                                                                    }
                                                                                } catch (Throwable th7) {
                                                                                    x.a(xVar).remove(Integer.valueOf(iMyTid17));
                                                                                    ((p4) x.b(xVar)).a(7);
                                                                                    throw th7;
                                                                                }
                                                                            } catch (Throwable th8) {
                                                                                x.a(xVar).remove(Integer.valueOf(iMyTid16));
                                                                                ((p4) x.b(xVar)).a(6);
                                                                                throw th8;
                                                                            }
                                                                        } catch (Throwable th9) {
                                                                            x.a(xVar).remove(Integer.valueOf(iMyTid15));
                                                                            ((p4) x.b(xVar)).a(4);
                                                                            throw th9;
                                                                        }
                                                                    } catch (Throwable th10) {
                                                                        x.a(xVar).remove(Integer.valueOf(iMyTid14));
                                                                        ((p4) x.b(xVar)).a(10);
                                                                        throw th10;
                                                                    }
                                                                } catch (Throwable th11) {
                                                                    x.a(xVar).remove(Integer.valueOf(iMyTid13));
                                                                    ((p4) x.b(xVar)).a(3);
                                                                    throw th11;
                                                                }
                                                            } catch (Throwable th12) {
                                                                x.a(xVar).remove(Integer.valueOf(iMyTid12));
                                                                ((p4) x.b(xVar)).a(2);
                                                                throw th12;
                                                            }
                                                        } catch (Throwable th13) {
                                                            x.a(xVar).remove(Integer.valueOf(iMyTid11));
                                                            ((p4) x.b(xVar)).a(17);
                                                            throw th13;
                                                        }
                                                    } catch (Throwable th14) {
                                                        x.a(xVar).remove(Integer.valueOf(iMyTid10));
                                                        ((p4) x.b(xVar)).a(16);
                                                        throw th14;
                                                    }
                                                } catch (Throwable th15) {
                                                    x.a(xVar).remove(Integer.valueOf(iMyTid9));
                                                    ((p4) x.b(xVar)).a(11);
                                                    throw th15;
                                                }
                                            } catch (Throwable th16) {
                                                x.a(xVar).remove(Integer.valueOf(iMyTid8));
                                                ((p4) x.b(xVar)).a(9);
                                                throw th16;
                                            }
                                        } catch (Throwable th17) {
                                            x.a(xVar).remove(Integer.valueOf(iMyTid7));
                                            ((p4) x.b(xVar)).a(12);
                                            throw th17;
                                        }
                                    } finally {
                                    }
                                } finally {
                                }
                            } catch (Throwable th18) {
                                x.a(xVar).remove(Integer.valueOf(iMyTid5));
                                ((p4) x.b(xVar)).a(20);
                                throw th18;
                            }
                        } catch (Throwable th19) {
                            x.a(xVar).remove(Integer.valueOf(iMyTid4));
                            ((p4) x.b(xVar)).a(19);
                            throw th19;
                        }
                    } catch (Throwable th20) {
                        x.a(xVar).remove(Integer.valueOf(iMyTid3));
                        ((p4) x.b(xVar)).a(1);
                        throw th20;
                    }
                } catch (Throwable th21) {
                    x.a(xVar).remove(Integer.valueOf(iMyTid2));
                    ((p4) x.b(xVar)).a(15);
                    throw th21;
                }
            } catch (Throwable th22) {
                x.a(xVar).remove(Integer.valueOf(iMyTid));
                ((p4) x.b(xVar)).a(14);
                throw th22;
            }
        } catch (Throwable th23) {
            xu4.f.u();
            throw th23;
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(intent, "intent");
        String action = intent.getAction();
        if (action != null) {
            switch (action.hashCode()) {
                case -2128145023:
                    if (action.equals("android.intent.action.SCREEN_OFF")) {
                        this.f384224d = false;
                        break;
                    }
                    break;
                case -1886648615:
                    if (action.equals("android.intent.action.ACTION_POWER_DISCONNECTED")) {
                        this.f384223c = false;
                        break;
                    }
                    break;
                case -1454123155:
                    if (action.equals("android.intent.action.SCREEN_ON")) {
                        this.f384224d = true;
                        break;
                    }
                    break;
                case 1019184907:
                    if (action.equals("android.intent.action.ACTION_POWER_CONNECTED")) {
                        this.f384223c = true;
                        break;
                    }
                    break;
            }
        }
        x xVar = x.f384279a;
        if (!x.f384288j || !this.f384223c || this.f384224d) {
            a();
            return;
        }
        m2.j("MicroMsg.CalcWxNewService", "it is charging and screen off, 5 min to calc", null);
        if (this.f384222b == null) {
            this.f384222b = ((rd5.t0) rd5.t0.f344539d).j(new d(this), 90000L);
        }
    }
}
