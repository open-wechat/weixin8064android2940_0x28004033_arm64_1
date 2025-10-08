package gr4;

import com.tencent.mm.app.z;
import com.tencent.mm.recovery.ui.RecoveryUI;
import com.tencent.mm.recoveryv2.RecoveryCrash$Record;
import hr4.a0;
import hr4.r0;
import hr4.u;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ CountDownLatch f255529d;

    /* renamed from: e */
    public final /* synthetic */ t f255530e;

    public r(t tVar, CountDownLatch countDownLatch) {
        this.f255530e = tVar;
        this.f255529d = countDownLatch;
    }

    @Override // java.lang.Runnable
    public void run() {
        t tVar = this.f255530e;
        RecoveryUI recoveryUI = tVar.f255536d;
        int i16 = RecoveryUI.f181727o;
        recoveryUI.getClass();
        try {
            a0 a0Var = new a0(recoveryUI);
            StringBuilder sb6 = new StringBuilder("crash count = ");
            RecoveryCrash$Record recoveryCrash$Record = recoveryUI.f181734n;
            sb6.append(recoveryCrash$Record == null ? 0 : recoveryCrash$Record.f181735d);
            sb6.append(", recovery setting = ");
            sb6.append(a0Var.f264561b);
            u.b("MicroMsg.recovery.ui", sb6.toString(), new Object[0]);
            RecoveryCrash$Record recoveryCrash$Record2 = recoveryUI.f181734n;
            if (recoveryCrash$Record2 != null && recoveryCrash$Record2.f181735d >= a0Var.f264561b) {
                u.b("MicroMsg.recovery.ui", "clean tinker path (if exists)", new Object[0]);
                af5.c.a(z.f51270a);
                u.b("MicroMsg.recovery.ui", "clean tinker path done", new Object[0]);
            }
            for (Map.Entry entry : ((HashMap) r0.a().f264621c).entrySet()) {
                try {
                    dr4.e eVar = (dr4.e) ((hr4.s) entry.getValue());
                    eVar.b(recoveryUI.getApplicationContext());
                    u.d("MicroMsg.recovery.ui", "on recovery fallback, operation: \n" + eVar.f264617b.toString(), new Object[0]);
                    if (recoveryUI.f181734n != null) {
                        hr4.t.a(recoveryUI.getApplicationContext(), (String) entry.getKey(), recoveryUI.f181734n, (hr4.s) entry.getValue());
                    }
                } catch (Throwable th6) {
                    u.c("MicroMsg.recovery.ui", "on recovery fallback fail, key = " + ((String) entry.getKey()), th6, new Object[0]);
                }
            }
            dr4.a.b(recoveryUI);
        } catch (Throwable unused) {
        }
        hr4.j jVarB = hr4.j.b(tVar.f255536d.getApplication());
        jVarB.d();
        jVarB.e();
        this.f255529d.countDown();
    }
}
