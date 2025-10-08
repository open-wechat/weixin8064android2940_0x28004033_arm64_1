package xg;

import java.util.ArrayList;
import java.util.Iterator;
import yg.e3;

/* loaded from: classes11.dex */
public class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f423256d = 0;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f423257e;

    public c0(f0 f0Var, b0 b0Var) {
        this.f423257e = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f423256d++;
        vi.j.c("Matrix.battery.BatteryMonitorCore", "#onBackgroundLoopCheck, round = " + this.f423256d, new Object[0]);
        if (!this.f423257e.f423272o) {
            synchronized (f0.class) {
                Iterator it = ((ArrayList) this.f423257e.f423264d.f423235y).iterator();
                while (it.hasNext()) {
                    ((e3) it.next()).g(this.f423257e.f423277t * this.f423256d);
                }
            }
        }
        f0 f0Var = this.f423257e;
        if (f0Var.f423272o) {
            return;
        }
        f0Var.f423265e.postDelayed(this, f0Var.f423277t);
    }
}
