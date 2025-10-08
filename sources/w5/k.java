package w5;

import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.PowerManager;
import android.text.TextUtils;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import d6.o;
import d6.y;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ScheduledExecutorService;
import t5.a0;
import u5.w;

/* loaded from: classes11.dex */
public class k implements u5.b {

    /* renamed from: q, reason: collision with root package name */
    public static final String f388993q = a0.e("SystemAlarmDispatcher");

    /* renamed from: d, reason: collision with root package name */
    public final Context f388994d;

    /* renamed from: e, reason: collision with root package name */
    public final f6.a f388995e;

    /* renamed from: f, reason: collision with root package name */
    public final y f388996f;

    /* renamed from: g, reason: collision with root package name */
    public final u5.e f388997g;

    /* renamed from: h, reason: collision with root package name */
    public final w f388998h;

    /* renamed from: i, reason: collision with root package name */
    public final b f388999i;

    /* renamed from: m, reason: collision with root package name */
    public final Handler f389000m;

    /* renamed from: n, reason: collision with root package name */
    public final List f389001n;

    /* renamed from: o, reason: collision with root package name */
    public Intent f389002o;

    /* renamed from: p, reason: collision with root package name */
    public i f389003p;

    public k(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.f388994d = applicationContext;
        this.f388999i = new b(applicationContext);
        this.f388996f = new y();
        w wVarC = w.c(context);
        this.f388998h = wVarC;
        u5.e eVar = wVarC.f369969f;
        this.f388997g = eVar;
        this.f388995e = wVarC.f369967d;
        eVar.a(this);
        this.f389001n = new ArrayList();
        this.f389002o = null;
        this.f389000m = new Handler(Looper.getMainLooper());
    }

    public boolean a(Intent intent, int i16) {
        boolean z16;
        a0 a0VarC = a0.c();
        String str = f388993q;
        a0VarC.a(str, String.format("Adding command %s (%s)", intent, Integer.valueOf(i16)), new Throwable[0]);
        b();
        String action = intent.getAction();
        if (TextUtils.isEmpty(action)) {
            a0.c().f(str, "Unknown command. Ignoring", new Throwable[0]);
            return false;
        }
        if ("ACTION_CONSTRAINTS_CHANGED".equals(action)) {
            b();
            synchronized (this.f389001n) {
                Iterator it = ((ArrayList) this.f389001n).iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    if ("ACTION_CONSTRAINTS_CHANGED".equals(((Intent) it.next()).getAction())) {
                        z16 = true;
                        break;
                    }
                }
            }
            if (z16) {
                return false;
            }
        }
        intent.putExtra("KEY_START_ID", i16);
        synchronized (this.f389001n) {
            boolean z17 = ((ArrayList) this.f389001n).isEmpty() ? false : true;
            ((ArrayList) this.f389001n).add(intent);
            if (!z17) {
                f();
            }
        }
        return true;
    }

    public final void b() {
        if (this.f389000m.getLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public void c() {
        a0.c().a(f388993q, "Destroying SystemAlarmDispatcher", new Throwable[0]);
        u5.e eVar = this.f388997g;
        synchronized (eVar.f369937q) {
            ((ArrayList) eVar.f369936p).remove(this);
        }
        ScheduledExecutorService scheduledExecutorService = this.f388996f.f208285a;
        if (!scheduledExecutorService.isShutdown()) {
            scheduledExecutorService.shutdownNow();
        }
        this.f389003p = null;
    }

    @Override // u5.b
    public void d(String str, boolean z16) {
        String str2 = b.f388966g;
        Intent intent = new Intent(this.f388994d, (Class<?>) SystemAlarmService.class);
        intent.setAction("ACTION_EXECUTION_COMPLETED");
        intent.putExtra("KEY_WORKSPEC_ID", str);
        intent.putExtra("KEY_NEEDS_RESCHEDULE", z16);
        e(new h(this, intent, 0));
    }

    public void e(Runnable runnable) {
        this.f389000m.post(runnable);
    }

    public final void f() {
        b();
        PowerManager.WakeLock wakeLockA = o.a(this.f388994d, "ProcessCommand");
        try {
            ie0.a.c(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher", "processCommand", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            wakeLockA.acquire();
            ie0.a.f(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher", "processCommand", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
            ((f6.c) this.f388998h.f369967d).a(new g(this));
        } finally {
            ie0.a.c(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher", "processCommand", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            wakeLockA.release();
            ie0.a.f(wakeLockA, "androidx/work/impl/background/systemalarm/SystemAlarmDispatcher", "processCommand", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
        }
    }
}
