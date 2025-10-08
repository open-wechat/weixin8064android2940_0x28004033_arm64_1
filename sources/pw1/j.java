package pw1;

import com.tencent.mm.autogen.events.NewEdgeSqlUpdateEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.dl;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class j implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewEdgeSqlUpdateEvent f331234d;

    /* renamed from: e */
    public final /* synthetic */ n f331235e;

    public j(n nVar, NewEdgeSqlUpdateEvent newEdgeSqlUpdateEvent) {
        this.f331235e = nVar;
        this.f331234d = newEdgeSqlUpdateEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        dl dlVar;
        NewEdgeSqlUpdateEvent newEdgeSqlUpdateEvent = this.f331234d;
        if (newEdgeSqlUpdateEvent == null || (dlVar = newEdgeSqlUpdateEvent.f51878g) == null) {
            return;
        }
        long j16 = dlVar.f212609a;
        if (j16 <= 0 || dlVar.f212610b == null) {
            return;
        }
        String strValueOf = String.valueOf(j16);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mNewEdgeSqlUpdateEvent configID : " + strValueOf, null);
        xw1.a.b(strValueOf, 8, 0L);
        synchronized (this.f331235e.f331243e) {
            ww1.c cVarD = this.f331235e.f331246h.d(strValueOf, this.f331234d.f51878g.f212610b);
            if (cVarD == null) {
                return;
            }
            ((HashMap) this.f331235e.f331243e).put(cVarD.f417774a, cVarD);
            if (this.f331235e.f331247i != null) {
                zq.g.b(z.class, new d$$a(cVarD));
            }
            this.f331235e.sa();
            n nVar = this.f331235e;
            nVar.f331245g.post(new e(nVar));
        }
    }
}
