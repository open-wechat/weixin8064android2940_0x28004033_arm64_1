package hd5;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.RemoteException;
import android.os.SystemClock;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x3;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes10.dex */
public class e implements ServiceConnection {

    /* renamed from: d */
    public final /* synthetic */ j f260711d;

    public e(j jVar) {
        this.f260711d = jVar;
    }

    @Override // android.content.ServiceConnection
    public void onBindingDied(ComponentName componentName) {
        gd5.h.c("Soter.SoterCoreTreble", "soter: binding died", new Object[0]);
        j.f260716m = 0;
        j.f260715l = null;
        j jVar = this.f260711d;
        if (j.y(jVar.f260724d) > 30) {
            gd5.h.c("Soter.SoterCoreTreble", "soter: rest fib, now is delay %dS", Long.valueOf(j.y(jVar.f260724d)));
            jVar.f260724d = 3;
            jVar.f260727g.removeCallbacks(jVar.f260731k);
        }
        jVar.A();
        j.u(jVar);
    }

    @Override // android.content.ServiceConnection
    public void onServiceConnected(ComponentName componentName, IBinder iBinder) throws RemoteException {
        gd5.h.c("Soter.SoterCoreTreble", "soter: onServiceConnected", new Object[0]);
        synchronized (j.f260719p) {
            j.f260716m = 2;
        }
        j jVar = this.f260711d;
        jVar.f260724d = 3;
        jVar.f260727g.removeCallbacks(jVar.f260731k);
        try {
            iBinder.linkToDeath(this.f260711d.f260729i, 0);
            int i16 = id5.b.f269449d;
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.tencent.soter.soterserver.ISoterService");
            j.f260715l = (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof id5.c)) ? new id5.a(iBinder) : (id5.c) iInterfaceQueryLocalInterface;
        } catch (RemoteException e16) {
            gd5.h.b("Soter.SoterCoreTreble", "soter: Binding deathRecipient is error - RemoteException" + e16.toString(), new Object[0]);
            gd5.i.b(101, "SoterService interface: ISoterService.Stub.asInterface.", e16);
        }
        k kVar = this.f260711d.f260728h;
        if (kVar != null) {
            j14.e eVar = (j14.e) kVar;
            g0.INSTANCE.idkeyStat(1104L, 6L, 1L, false);
            if (!jd5.b.c()) {
                x3.i(new j14.d(eVar), 5000L);
            }
        }
        gd5.h.c("Soter.SoterCoreTreble", "soter: Binding is done - Service connected", new Object[0]);
        long jElapsedRealtime = SystemClock.elapsedRealtime() - this.f260711d.f260725e;
        if (jElapsedRealtime > 3000) {
            gd5.i.a(105, "bind SoterService out time: " + jElapsedRealtime);
        }
        CountDownLatch countDownLatch = j.f260720q.f260732a;
        if (countDownLatch != null) {
            countDownLatch.countDown();
        }
    }

    @Override // android.content.ServiceConnection
    public void onServiceDisconnected(ComponentName componentName) {
        synchronized (j.f260719p) {
            gd5.h.c("Soter.SoterCoreTreble", "soter: unBinding is done - Service disconnected", new Object[0]);
            j.f260716m = 0;
            j.f260715l = null;
            if (j.y(this.f260711d.f260724d) > 30) {
                gd5.h.c("Soter.SoterCoreTreble", "soter: rest fib, now is delay %dS", Long.valueOf(j.y(this.f260711d.f260724d)));
                j jVar = this.f260711d;
                jVar.f260724d = 3;
                jVar.f260727g.removeCallbacks(jVar.f260731k);
            }
            if (this.f260711d.f260728h != null) {
                g0.INSTANCE.idkeyStat(1104L, 7L, 1L, false);
            }
            j.u(this.f260711d);
            CountDownLatch countDownLatch = j.f260720q.f260732a;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }
}
