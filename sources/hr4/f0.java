package hr4;

import java.util.concurrent.Executors;

/* loaded from: classes11.dex */
public abstract class f0 extends g0 {
    @Override // hr4.g0
    public void j() {
        this.f264575m = System.currentTimeMillis();
        int i16 = this.f264578p.f264596d.f264602a;
        if (i16 > 0) {
            super.j();
            return;
        }
        o0.a(4, "MicroMsg.recovery.safePointLazy", "no need check, crash count = " + i16);
        this.f264588r.set(true);
        l();
        Executors.newCachedThreadPool().submit(new e0(this));
    }
}
