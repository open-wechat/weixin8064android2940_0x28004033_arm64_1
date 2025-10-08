package u5;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.PowerManager;
import androidx.work.ListenableWorker;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.foreground.SystemForegroundService;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import t5.x0;

/* loaded from: classes11.dex */
public class e implements b, b6.a {

    /* renamed from: r */
    public static final String f369926r = t5.a0.e("Processor");

    /* renamed from: e */
    public final Context f369928e;

    /* renamed from: f */
    public final t5.d f369929f;

    /* renamed from: g */
    public final f6.a f369930g;

    /* renamed from: h */
    public final WorkDatabase f369931h;

    /* renamed from: n */
    public final List f369934n;

    /* renamed from: m */
    public final Map f369933m = new HashMap();

    /* renamed from: i */
    public final Map f369932i = new HashMap();

    /* renamed from: o */
    public final Set f369935o = new HashSet();

    /* renamed from: p */
    public final List f369936p = new ArrayList();

    /* renamed from: d */
    public PowerManager.WakeLock f369927d = null;

    /* renamed from: q */
    public final Object f369937q = new Object();

    public e(Context context, t5.d dVar, f6.a aVar, WorkDatabase workDatabase, List list) {
        this.f369928e = context;
        this.f369929f = dVar;
        this.f369930g = aVar;
        this.f369931h = workDatabase;
        this.f369934n = list;
    }

    public static boolean b(String str, a0 a0Var) {
        boolean zIsDone;
        if (a0Var == null) {
            t5.a0.c().a(f369926r, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        a0Var.f369920y = true;
        a0Var.i();
        ma.a aVar = a0Var.f369919x;
        if (aVar != null) {
            zIsDone = aVar.isDone();
            a0Var.f369919x.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = a0Var.f369907i;
        if (listenableWorker == null || zIsDone) {
            t5.a0.c().a(a0.f369901z, String.format("WorkSpec %s is already done. Not interrupting.", a0Var.f369906h), new Throwable[0]);
        } else {
            listenableWorker.g();
        }
        t5.a0.c().a(f369926r, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    public void a(b bVar) {
        synchronized (this.f369937q) {
            ((ArrayList) this.f369936p).add(bVar);
        }
    }

    public boolean c(String str) {
        boolean z16;
        synchronized (this.f369937q) {
            z16 = ((HashMap) this.f369933m).containsKey(str) || ((HashMap) this.f369932i).containsKey(str);
        }
        return z16;
    }

    @Override // u5.b
    public void d(String str, boolean z16) {
        synchronized (this.f369937q) {
            ((HashMap) this.f369933m).remove(str);
            t5.a0.c().a(f369926r, String.format("%s %s executed; reschedule = %s", e.class.getSimpleName(), str, Boolean.valueOf(z16)), new Throwable[0]);
            Iterator it = ((ArrayList) this.f369936p).iterator();
            while (it.hasNext()) {
                ((b) it.next()).d(str, z16);
            }
        }
    }

    public void e(String str, t5.o oVar) {
        synchronized (this.f369937q) {
            t5.a0.c().d(f369926r, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
            a0 a0Var = (a0) ((HashMap) this.f369933m).remove(str);
            if (a0Var != null) {
                if (this.f369927d == null) {
                    PowerManager.WakeLock wakeLockA = d6.o.a(this.f369928e, "ProcessorForegroundLck");
                    this.f369927d = wakeLockA;
                    ie0.a.c(wakeLockA, "androidx/work/impl/Processor", "startForeground", "(Ljava/lang/String;Landroidx/work/ForegroundInfo;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                    wakeLockA.acquire();
                    ie0.a.f(wakeLockA, "androidx/work/impl/Processor", "startForeground", "(Ljava/lang/String;Landroidx/work/ForegroundInfo;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                }
                ((HashMap) this.f369932i).put(str, a0Var);
                Intent intentC = b6.d.c(this.f369928e, str, oVar);
                Context context = this.f369928e;
                Object obj = u3.j.f369215a;
                if (Build.VERSION.SDK_INT >= 26) {
                    u3.h.b(context, intentC);
                } else {
                    context.startService(intentC);
                }
            }
        }
    }

    public boolean f(String str, x0 x0Var) {
        synchronized (this.f369937q) {
            if (c(str)) {
                t5.a0.c().a(f369926r, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                return false;
            }
            z zVar = new z(this.f369928e, this.f369929f, this.f369930g, this, this.f369931h, str);
            zVar.f369985g = this.f369934n;
            if (x0Var != null) {
                zVar.f369986h = x0Var;
            }
            a0 a0Var = new a0(zVar);
            e6.m mVar = a0Var.f369918w;
            mVar.addListener(new d(this, str, mVar), ((f6.c) this.f369930g).f226060c);
            ((HashMap) this.f369933m).put(str, a0Var);
            ((f6.c) this.f369930g).f226058a.execute(a0Var);
            t5.a0.c().a(f369926r, String.format("%s: processing %s", e.class.getSimpleName(), str), new Throwable[0]);
            return true;
        }
    }

    public final void g() {
        synchronized (this.f369937q) {
            if (!(!((HashMap) this.f369932i).isEmpty())) {
                Context context = this.f369928e;
                String str = b6.d.f12733q;
                Intent intent = new Intent(context, (Class<?>) SystemForegroundService.class);
                intent.setAction("ACTION_STOP_FOREGROUND");
                try {
                    this.f369928e.startService(intent);
                } catch (Throwable th6) {
                    t5.a0.c().b(f369926r, "Unable to stop foreground service", th6);
                }
                PowerManager.WakeLock wakeLock = this.f369927d;
                if (wakeLock != null) {
                    ie0.a.c(wakeLock, "androidx/work/impl/Processor", "stopForegroundService", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock.release();
                    ie0.a.f(wakeLock, "androidx/work/impl/Processor", "stopForegroundService", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    this.f369927d = null;
                }
            }
        }
    }

    public boolean h(String str) {
        boolean zB;
        synchronized (this.f369937q) {
            t5.a0.c().a(f369926r, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zB = b(str, (a0) ((HashMap) this.f369932i).remove(str));
        }
        return zB;
    }

    public boolean i(String str) {
        boolean zB;
        synchronized (this.f369937q) {
            t5.a0.c().a(f369926r, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zB = b(str, (a0) ((HashMap) this.f369933m).remove(str));
        }
        return zB;
    }
}
