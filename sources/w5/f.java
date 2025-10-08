package w5;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import c6.g0;
import d6.o;
import d6.w;
import java.util.Collections;
import java.util.List;
import t5.a0;

/* loaded from: classes11.dex */
public class f implements y5.c, u5.b, w {

    /* renamed from: p, reason: collision with root package name */
    public static final String f388978p = a0.e("DelayMetCommandHandler");

    /* renamed from: d, reason: collision with root package name */
    public final Context f388979d;

    /* renamed from: e, reason: collision with root package name */
    public final int f388980e;

    /* renamed from: f, reason: collision with root package name */
    public final String f388981f;

    /* renamed from: g, reason: collision with root package name */
    public final k f388982g;

    /* renamed from: h, reason: collision with root package name */
    public final y5.d f388983h;

    /* renamed from: n, reason: collision with root package name */
    public PowerManager.WakeLock f388986n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f388987o = false;

    /* renamed from: m, reason: collision with root package name */
    public int f388985m = 0;

    /* renamed from: i, reason: collision with root package name */
    public final Object f388984i = new Object();

    public f(Context context, int i16, String str, k kVar) {
        this.f388979d = context;
        this.f388980e = i16;
        this.f388982g = kVar;
        this.f388981f = str;
        this.f388983h = new y5.d(context, kVar.f388995e, this);
    }

    @Override // y5.c
    public void a(List list) {
        e();
    }

    public final void b() {
        synchronized (this.f388984i) {
            this.f388983h.c();
            this.f388982g.f388996f.b(this.f388981f);
            PowerManager.WakeLock wakeLock = this.f388986n;
            if (wakeLock != null && wakeLock.isHeld()) {
                a0.c().a(f388978p, String.format("Releasing wakelock %s for WorkSpec %s", this.f388986n, this.f388981f), new Throwable[0]);
                PowerManager.WakeLock wakeLock2 = this.f388986n;
                ie0.a.c(wakeLock2, "androidx/work/impl/background/systemalarm/DelayMetCommandHandler", "cleanUp", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                wakeLock2.release();
                ie0.a.f(wakeLock2, "androidx/work/impl/background/systemalarm/DelayMetCommandHandler", "cleanUp", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
            }
        }
    }

    public void c() {
        Integer numValueOf = Integer.valueOf(this.f388980e);
        String str = this.f388981f;
        this.f388986n = o.a(this.f388979d, String.format("%s (%s)", str, numValueOf));
        String str2 = f388978p;
        a0.c().a(str2, String.format("Acquiring wakelock %s for WorkSpec %s", this.f388986n, str), new Throwable[0]);
        PowerManager.WakeLock wakeLock = this.f388986n;
        ie0.a.c(wakeLock, "androidx/work/impl/background/systemalarm/DelayMetCommandHandler", "handleProcessWork", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        wakeLock.acquire();
        ie0.a.f(wakeLock, "androidx/work/impl/background/systemalarm/DelayMetCommandHandler", "handleProcessWork", "()V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
        c6.w wVarI = ((g0) this.f388982g.f388998h.f369966c.n()).i(str);
        if (wVarI == null) {
            e();
            return;
        }
        boolean zB = wVarI.b();
        this.f388987o = zB;
        if (zB) {
            this.f388983h.b(Collections.singletonList(wVarI));
        } else {
            a0.c().a(str2, String.format("No constraints for %s", str), new Throwable[0]);
            f(Collections.singletonList(str));
        }
    }

    @Override // u5.b
    public void d(String str, boolean z16) {
        a0.c().a(f388978p, String.format("onExecuted %s, %s", str, Boolean.valueOf(z16)), new Throwable[0]);
        b();
        int i16 = this.f388980e;
        k kVar = this.f388982g;
        Context context = this.f388979d;
        if (z16) {
            kVar.e(new h(kVar, b.b(context, this.f388981f), i16));
        }
        if (this.f388987o) {
            Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
            intent.setAction("ACTION_CONSTRAINTS_CHANGED");
            kVar.e(new h(kVar, intent, i16));
        }
    }

    public final void e() {
        synchronized (this.f388984i) {
            if (this.f388985m < 2) {
                this.f388985m = 2;
                a0 a0VarC = a0.c();
                String str = f388978p;
                a0VarC.a(str, String.format("Stopping work for WorkSpec %s", this.f388981f), new Throwable[0]);
                Context context = this.f388979d;
                String str2 = this.f388981f;
                Intent intent = new Intent(context, (Class<?>) SystemAlarmService.class);
                intent.setAction("ACTION_STOP_WORK");
                intent.putExtra("KEY_WORKSPEC_ID", str2);
                k kVar = this.f388982g;
                kVar.e(new h(kVar, intent, this.f388980e));
                if (this.f388982g.f388997g.c(this.f388981f)) {
                    a0.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.f388981f), new Throwable[0]);
                    Intent intentB = b.b(this.f388979d, this.f388981f);
                    k kVar2 = this.f388982g;
                    kVar2.e(new h(kVar2, intentB, this.f388980e));
                } else {
                    a0.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f388981f), new Throwable[0]);
                }
            } else {
                a0.c().a(f388978p, String.format("Already stopped work for %s", this.f388981f), new Throwable[0]);
            }
        }
    }

    @Override // y5.c
    public void f(List list) {
        if (list.contains(this.f388981f)) {
            synchronized (this.f388984i) {
                if (this.f388985m == 0) {
                    this.f388985m = 1;
                    a0.c().a(f388978p, String.format("onAllConstraintsMet for %s", this.f388981f), new Throwable[0]);
                    if (this.f388982g.f388997g.f(this.f388981f, null)) {
                        this.f388982g.f388996f.a(this.f388981f, 600000L, this);
                    } else {
                        b();
                    }
                } else {
                    a0.c().a(f388978p, String.format("Already started work for %s", this.f388981f), new Throwable[0]);
                }
            }
        }
    }
}
