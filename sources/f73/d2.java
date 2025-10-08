package f73;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes11.dex */
public class d2 extends BroadcastReceiver {

    /* renamed from: a */
    public final /* synthetic */ g2 f226384a;

    public d2(g2 g2Var) {
        this.f226384a = g2Var;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action = intent.getAction();
        action.getClass();
        switch (action) {
            case "android.intent.action.SCREEN_OFF":
                this.f226384a.f226416t = false;
                break;
            case "android.intent.action.ACTION_POWER_DISCONNECTED":
                this.f226384a.f226415s = false;
                break;
            case "android.intent.action.SCREEN_ON":
                this.f226384a.f226416t = true;
                break;
            case "android.intent.action.ACTION_POWER_CONNECTED":
                this.f226384a.f226415s = true;
                break;
        }
        boolean z16 = this.f226384a.f226416t;
        boolean z17 = this.f226384a.f226415s;
        long j16 = this.f226384a.f226417u;
        de5.b bVar = this.f226384a.f226418v;
        boolean zA = vs4.c.a() & false;
        g2 g2Var = this.f226384a;
        de5.b bVar2 = g2Var.f226418v;
        if (bVar2 != null || ((!g2Var.f226415s || g2Var.f226416t) && !zA)) {
            if (bVar2 != null) {
                bVar2.b();
                g2 g2Var2 = this.f226384a;
                g2Var2.f226418v = null;
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv auto scan remove[%s]", g2Var2.f226419w);
                return;
            }
            c1 c1Var = g2Var.f226419w;
            if (c1Var != null) {
                c1Var.f226374j = true;
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv auto scan canceled[%s]", c1Var);
                this.f226384a.f226419w = null;
                return;
            }
            return;
        }
        if (vs4.c.a()) {
            this.f226384a.f226412p = 0L;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            g2 g2Var3 = this.f226384a;
            long j17 = jCurrentTimeMillis - g2Var3.f226417u;
            long j18 = g2Var3.f226411o;
            if (j17 < j18 * 60000) {
                m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv last scan time not matched in [%d]min", Long.valueOf(j18));
                return;
            }
        }
        b2 b2Var = new b2(this);
        this.f226384a.f226418v = new c2(this, b2Var);
        rd5.u0 u0Var = rd5.t0.f344539d;
        g2 g2Var4 = this.f226384a;
        ((rd5.t0) u0Var).k(g2Var4.f226418v, g2Var4.f226412p * 60000, "MicroMsg.SubCoreBaseMonitor");
        m2.j("MicroMsg.SubCoreBaseMonitor", "summerhv auto scan post delay[%d]min", Long.valueOf(this.f226384a.f226412p));
    }
}
