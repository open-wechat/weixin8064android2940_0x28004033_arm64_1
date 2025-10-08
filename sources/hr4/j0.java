package hr4;

import android.content.Context;
import android.text.TextUtils;

/* loaded from: classes11.dex */
public class j0 extends b0 {

    /* renamed from: r */
    public int f264597r;

    /* renamed from: s */
    public h0 f264598s;

    /* renamed from: t */
    public long f264599t;

    /* renamed from: u */
    public long f264600u;

    /* renamed from: v */
    public final boolean f264601v;

    public j0(Context context) {
        super(context);
        this.f264597r = 2;
        this.f264599t = 0L;
        this.f264600u = 0L;
        this.f264601v = true;
    }

    @Override // hr4.b0
    public boolean f() {
        boolean zF = super.f();
        if (!zF) {
            return zF;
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
        wVar.getLong("recover_running_time", 0L);
        wVar.getBoolean("recover_is_discard", false);
        String string = wVar.getString("recover_app_ver", "");
        int i19 = this.f264577o.f264596d.f264602a;
        int i26 = this.f264597r;
        long jMax = Math.max(this.f264600u, 0L);
        wVar.g("crash_count", i19);
        wVar.putBoolean("launch_recovery", true);
        wVar.putBoolean("launch_recovery_real", z16);
        wVar.putBoolean("recover_from_crash", z17);
        wVar.putInt("recovery_status", i16);
        wVar.putInt("recovery_from", i26);
        wVar.putInt("recover_internal_status", i17);
        wVar.putInt("recover_launch_mode", i18);
        wVar.putLong("recover_running_time", jMax);
        wVar.putBoolean("recover_is_discard", false);
        wVar.putString("recover_app_ver", string);
        wVar.c();
        return zF;
    }

    public void j(int i16) {
        int i17;
        boolean z16;
        this.f264575m = System.currentTimeMillis();
        c();
        o0.a(4, "MicroMsg.recovery.signalHandler", "#begin");
        this.f264597r = i16;
        long j16 = this.f264599t;
        if (j16 > 0) {
            this.f264600u = this.f264575m - j16;
        }
        long j17 = this.f264600u;
        if (j17 <= 0) {
            j17 = this.f264575m - this.f264578p.f264593a;
        }
        o0.a(4, "MicroMsg.recovery.signalHandler", "recovery interval = " + j17);
        long j18 = this.f264579q.f264564e;
        boolean z17 = this.f264601v;
        if (j18 > 0 && j17 < j18) {
            o0.a(4, "MicroMsg.recovery.signalHandler", "too fast, skip and do nothing, min = " + j18);
            if (z17) {
                o0.a(4, "MicroMsg.recovery.signalHandler", "try fallback trigger");
                i0 i0Var = new i0(this);
                i0Var.f264599t = this.f264599t;
                i0Var.j(this.f264597r);
                return;
            }
            return;
        }
        b0 b0Var = this.f264573h;
        if (b0Var instanceof g0) {
            ((g0) b0Var).f264589s.set(true);
        }
        if (!TextUtils.isEmpty(this.f264578p.f264594b) && !this.f264578p.f264594b.equals(this.f264576n)) {
            o0.a(4, "MicroMsg.recovery.signalHandler", "version code mismatch, skip");
            b();
        }
        a0 a0Var = this.f264579q;
        if (j17 < a0Var.f264562c) {
            o0.a(4, "MicroMsg.recovery.signalHandler", "within interval, inc");
            e();
        } else {
            long j19 = a0Var.f264563d;
            if (j17 >= j19 || this.f264598s == null) {
                o0.a(4, "MicroMsg.recovery.signalHandler", "over signal interval, clear point");
                b();
                e();
            } else {
                o0.a(4, "MicroMsg.recovery.signalHandler", "within signal interval");
                if (j17 >= j19) {
                    i17 = 0;
                } else {
                    float f16 = j17;
                    float f17 = j19;
                    i17 = f16 >= 0.75f * f17 ? 25 : f16 >= 0.5f * f17 ? 50 : f16 >= f17 * 0.25f ? 75 : 100;
                }
                h0 h0Var = this.f264598s;
                int i18 = h0Var.f264591a + i17;
                h0Var.f264591a = i18;
                if (i18 >= 100) {
                    h0Var.f264591a = 0;
                    z16 = true;
                } else {
                    z16 = false;
                }
                if (z16) {
                    o0.a(4, "MicroMsg.recovery.signalHandler", "acc meet, inc");
                    e();
                }
                w wVar = (w) this.f264598s.f264592b;
                wVar.g("acc_total", r1.f264591a);
                wVar.h();
            }
        }
        int i19 = this.f264577o.f264596d.f264602a;
        o0.a(4, "MicroMsg.recovery.signalHandler", "recovery crashCount = " + i19);
        if (i19 >= this.f264579q.f264560a) {
            if (!f()) {
                o0.a(5, "MicroMsg.recovery.signalHandler", "launch recovery fail");
                i(true);
                return;
            }
            if (i19 < this.f264579q.f264561b) {
                g(1);
            } else {
                g(2);
                a();
            }
            i(true);
            h();
            return;
        }
        i(true);
        if (z17) {
            o0.a(4, "MicroMsg.recovery.signalHandler", "try fallback trigger");
            i0 i0Var2 = new i0(this);
            i0Var2.f264599t = this.f264599t;
            i0Var2.j(this.f264597r);
        }
        o0.a(4, "MicroMsg.recovery.signalHandler", "onLaunchNormal");
        if (this.f264577o.f264596d.f264602a >= 1) {
            w wVar2 = new w(this.f264569d, "recovery_statistic");
            wVar2.e();
            wVar2.getInt("crash_count", 0);
            wVar2.getBoolean("launch_recovery", false);
            boolean z18 = wVar2.getBoolean("launch_recovery_real", false);
            boolean z19 = wVar2.getBoolean("recover_from_crash", false);
            int i26 = wVar2.getInt("recovery_status", -1);
            wVar2.getInt("recovery_from", 0);
            int i27 = wVar2.getInt("recover_internal_status", 0);
            int i28 = wVar2.getInt("recover_launch_mode", 0);
            wVar2.getLong("recover_running_time", 0L);
            wVar2.getBoolean("recover_is_discard", false);
            String string = wVar2.getString("recover_app_ver", "");
            int i29 = this.f264577o.f264596d.f264602a;
            int i36 = this.f264597r;
            long jMax = Math.max(this.f264600u, 0L);
            wVar2.g("crash_count", i29);
            wVar2.putBoolean("launch_recovery", false);
            wVar2.putBoolean("launch_recovery_real", z18);
            wVar2.putBoolean("recover_from_crash", z19);
            wVar2.g("recovery_status", i26);
            wVar2.g("recovery_from", i36);
            wVar2.g("recover_internal_status", i27);
            wVar2.g("recover_launch_mode", i28);
            wVar2.g("recover_running_time", jMax);
            wVar2.putBoolean("recover_is_discard", false);
            wVar2.putString("recover_app_ver", string);
            wVar2.h();
        }
    }

    public j0(b0 b0Var) {
        super(b0Var);
        this.f264597r = 2;
        this.f264599t = 0L;
        this.f264600u = 0L;
        this.f264601v = true;
    }
}
