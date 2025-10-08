package t5;

import java.util.concurrent.TimeUnit;

/* loaded from: classes11.dex */
public final class l0 extends s0 {
    public l0(Class cls, long j16, TimeUnit timeUnit) {
        super(cls);
        c6.w wVar = this.f361519b;
        long millis = timeUnit.toMillis(j16);
        wVar.getClass();
        long j17 = 900000;
        String str = c6.w.f19741s;
        if (millis < 900000) {
            a0.c().f(str, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
            millis = 900000;
        }
        if (millis < 900000) {
            a0.c().f(str, String.format("Interval duration lesser than minimum allowed value; Changed to %s", 900000L), new Throwable[0]);
        } else {
            j17 = millis;
        }
        if (millis < 300000) {
            a0.c().f(str, String.format("Flex duration lesser than minimum allowed value; Changed to %s", 300000L), new Throwable[0]);
            millis = 300000;
        }
        if (millis > j17) {
            a0.c().f(str, String.format("Flex duration greater than interval duration; Changed to %s", Long.valueOf(j17)), new Throwable[0]);
            millis = j17;
        }
        wVar.f19749h = j17;
        wVar.f19750i = millis;
    }

    @Override // t5.s0
    public t0 b() {
        if (this.f361519b.f19758q) {
            throw new IllegalArgumentException("PeriodicWorkRequests cannot be expedited");
        }
        return new m0(this);
    }

    @Override // t5.s0
    public s0 c() {
        return this;
    }
}
