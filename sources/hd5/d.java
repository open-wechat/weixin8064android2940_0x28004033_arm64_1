package hd5;

import android.os.IBinder;
import com.tencent.mm.plugin.report.service.g0;

/* loaded from: classes10.dex */
public class d implements IBinder.DeathRecipient {

    /* renamed from: d */
    public final /* synthetic */ j f260710d;

    public d(j jVar) {
        this.f260710d = jVar;
    }

    @Override // android.os.IBinder.DeathRecipient
    public void binderDied() {
        gd5.h.c("Soter.SoterCoreTreble", "soter: binder died", new Object[0]);
        id5.c cVar = j.f260715l;
        if (cVar == null || cVar.asBinder() == null) {
            return;
        }
        j.f260715l.asBinder().unlinkToDeath(this.f260710d.f260729i, 0);
        j.f260715l = null;
        k kVar = this.f260710d.f260728h;
        if (kVar != null) {
            ((j14.e) kVar).getClass();
            g0.INSTANCE.idkeyStat(1104L, 8L, 1L, false);
        }
        synchronized (j.f260719p) {
            j.f260716m = 0;
            this.f260710d.A();
            j.u(this.f260710d);
        }
    }
}
