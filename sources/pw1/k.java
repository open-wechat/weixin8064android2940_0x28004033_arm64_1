package pw1;

import com.tencent.mm.autogen.events.NewEdgeSqlDeleteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.cl;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class k implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewEdgeSqlDeleteEvent f331236d;

    /* renamed from: e */
    public final /* synthetic */ n f331237e;

    public k(n nVar, NewEdgeSqlDeleteEvent newEdgeSqlDeleteEvent) {
        this.f331237e = nVar;
        this.f331236d = newEdgeSqlDeleteEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        cl clVar;
        NewEdgeSqlDeleteEvent newEdgeSqlDeleteEvent = this.f331236d;
        if (newEdgeSqlDeleteEvent == null || (clVar = newEdgeSqlDeleteEvent.f51877g) == null) {
            return;
        }
        long j16 = clVar.f212502a;
        if (j16 <= 0) {
            return;
        }
        String strValueOf = String.valueOf(j16);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mNewEdgeSqlDeleteEvent configID : " + strValueOf, null);
        xw1.a.b(strValueOf, 9, 0L);
        synchronized (this.f331237e.f331243e) {
            if (((HashMap) this.f331237e.f331243e).containsKey(strValueOf)) {
                ww1.c cVar = (ww1.c) ((HashMap) this.f331237e.f331243e).remove(strValueOf);
                if (cVar != null && this.f331237e.f331247i != null) {
                    zq.g.b(z.class, new d$$d(cVar));
                }
                this.f331237e.sa();
            }
        }
    }
}
