package hr4;

import android.os.Handler;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes11.dex */
public abstract class g0 extends b0 implements Runnable {

    /* renamed from: r */
    public final AtomicBoolean f264588r;

    /* renamed from: s */
    public final AtomicBoolean f264589s;

    /* renamed from: t */
    public final AtomicBoolean f264590t;

    public g0(b0 b0Var) {
        super(b0Var);
        this.f264588r = new AtomicBoolean();
        this.f264589s = new AtomicBoolean();
        this.f264590t = new AtomicBoolean();
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0103  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void j() {
        /*
            Method dump skipped, instructions count: 578
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: hr4.g0.j():void");
    }

    public abstract void k();

    public void l() {
        o0.a(4, "MicroMsg.recovery.safePoint", "onLaunchNormal");
        j jVar = this.f264577o;
        if (jVar == null || jVar.f264596d.f264602a < 1) {
            return;
        }
        w wVar = new w(this.f264569d, "recovery_statistic");
        wVar.e();
        wVar.getInt("crash_count", 0);
        wVar.getBoolean("launch_recovery", false);
        boolean z16 = wVar.getBoolean("launch_recovery_real", false);
        boolean z17 = wVar.getBoolean("recover_from_crash", false);
        int i16 = wVar.getInt("recovery_status", -1);
        wVar.getInt("recovery_from", 0);
        int i17 = wVar.getInt("recover_internal_status", 0);
        int i18 = wVar.getInt("recover_launch_mode", 0);
        long j16 = wVar.getLong("recover_running_time", 0L);
        wVar.getBoolean("recover_is_discard", false);
        String string = wVar.getString("recover_app_ver", "");
        wVar.g("crash_count", this.f264577o.f264596d.f264602a);
        wVar.putBoolean("launch_recovery", false);
        wVar.putBoolean("launch_recovery_real", z16);
        wVar.putBoolean("recover_from_crash", z17);
        wVar.putInt("recovery_status", i16);
        wVar.putInt("recovery_from", 1);
        wVar.putInt("recover_internal_status", i17);
        wVar.putInt("recover_launch_mode", i18);
        wVar.putLong("recover_running_time", j16);
        wVar.putBoolean("recover_is_discard", false);
        wVar.putString("recover_app_ver", string);
        wVar.b();
    }

    public void m() {
        if (this.f264590t.get()) {
            return;
        }
        Handler handler = this.f264570e;
        handler.removeCallbacks(this);
        Handler handler2 = this.f264574i;
        if (handler2 != null) {
            handler2.removeCallbacks(this);
        }
        Handler handler3 = this.f264574i;
        if (handler3 != null) {
            handler = handler3;
        }
        handler.postDelayed(this, this.f264579q.f264565f);
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f264589s.get()) {
            o0.a(4, "MicroMsg.recovery.safePoint", "auto clear task has been canceled, skip");
            return;
        }
        o0.a(4, "MicroMsg.recovery.safePoint", "auto clear point");
        k();
        this.f264590t.set(true);
    }
}
