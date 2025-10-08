package wg;

import android.app.Application;
import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import xg.a0;
import xg.c0;
import xg.d0;
import xg.f0;
import yg.e3;

/* loaded from: classes11.dex */
public class u extends xh.b {

    /* renamed from: h */
    public final f0 f391888h;

    public u(a0 a0Var) {
        this.f391888h = new f0(a0Var);
        vi.j.c("Matrix.battery.BatteryMonitorPlugin", "setUp battery monitor plugin with configs: " + a0Var, new Object[0]);
    }

    @Override // xh.b, lh.a
    public void a(boolean z16) {
        d0 d0Var;
        boolean zC = pg.d.c();
        f0 f0Var = this.f391888h;
        if (!zC) {
            f0Var.getClass();
            vi.j.b("Matrix.battery.BatteryMonitorCore", "Matrix was not installed yet, just ignore the event", new Object[0]);
            return;
        }
        f0Var.f423272o = z16;
        if (t.o()) {
            t tVarK = t.k();
            tVarK.f391882e = z16;
            oh5.g gVar = tVarK.f391881d;
            if (z16) {
                t.f391876l = 0L;
                tVarK.m().removeCallbacks((b) ((oh5.n) gVar).getValue());
            } else {
                t.f391876l = SystemClock.uptimeMillis();
                Handler handlerM = tVarK.m();
                b bVar = (b) ((oh5.n) gVar).getValue();
                long j16 = 0 + 300000;
                ((b) ((oh5.n) gVar).getValue()).f391845d = j16;
                handlerM.postDelayed(bVar, j16);
            }
        }
        Handler handler = f0Var.f423265e;
        if (!z16) {
            handler.removeCallbacksAndMessages(null);
            Message messageObtain = Message.obtain(handler);
            messageObtain.what = 1;
            handler.sendMessageDelayed(messageObtain, f0Var.f423275r);
            if (f0Var.f423274q) {
                c0 c0Var = f0Var.f423268h;
                if (c0Var != null) {
                    handler.removeCallbacks(c0Var);
                    f0Var.f423268h = null;
                }
                c0 c0Var2 = new c0(f0Var, null);
                f0Var.f423268h = c0Var2;
                handler.postDelayed(c0Var2, f0Var.f423277t);
            }
        } else if (!handler.hasMessages(1)) {
            c0 c0Var3 = f0Var.f423268h;
            if (c0Var3 != null) {
                handler.removeCallbacks(c0Var3);
                f0Var.f423268h = null;
            }
            Message messageObtain2 = Message.obtain(handler);
            messageObtain2.what = 2;
            handler.sendMessageAtFrontOfQueue(messageObtain2);
            if (f0Var.f423273p && (d0Var = f0Var.f423267g) != null) {
                handler.removeCallbacks(d0Var);
                d0 d0Var2 = f0Var.f423267g;
                d0Var2.f423260d = 1;
                handler.post(d0Var2);
            }
        }
        Iterator it = ((ArrayList) f0Var.f423264d.f423235y).iterator();
        while (it.hasNext()) {
            ((e3) it.next()).a(z16);
        }
    }

    @Override // xh.b
    public String b() {
        return "BatteryMonitorPlugin";
    }

    @Override // xh.b
    public void c(Application application, xh.c cVar) {
        super.c(application, cVar);
        if (this.f391888h.f423264d.f423224n) {
            return;
        }
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        HashSet hashSet = com.tencent.matrix.lifecycle.owners.f0.f34151t;
        synchronized (hashSet) {
            hashSet.remove(this);
        }
    }

    @Override // xh.b
    public void e() {
        super.e();
        f0 f0Var = this.f391888h;
        f0Var.getClass();
        synchronized (f0.class) {
            if (!f0Var.f423270m) {
                Iterator it = ((ArrayList) f0Var.f423264d.f423235y).iterator();
                while (it.hasNext()) {
                    ((e3) it.next()).c();
                }
                f0Var.f423270m = true;
            }
            if (t.o()) {
                t tVarK = t.k();
                tVarK.f391887j = f0Var;
                tVarK.q();
            }
        }
    }

    public f0 f() {
        return this.f391888h;
    }
}
