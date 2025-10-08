package pw1;

import com.tencent.mm.autogen.events.NewEdgeScriptDeleteEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.al;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class i implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewEdgeScriptDeleteEvent f331232d;

    /* renamed from: e */
    public final /* synthetic */ n f331233e;

    public i(n nVar, NewEdgeScriptDeleteEvent newEdgeScriptDeleteEvent) {
        this.f331233e = nVar;
        this.f331232d = newEdgeScriptDeleteEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        al alVar;
        NewEdgeScriptDeleteEvent newEdgeScriptDeleteEvent = this.f331232d;
        if (newEdgeScriptDeleteEvent == null || (alVar = newEdgeScriptDeleteEvent.f51875g) == null) {
            return;
        }
        long j16 = alVar.f212325a;
        if (j16 <= 0) {
            return;
        }
        String strValueOf = String.valueOf(j16);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mNewEdgeScriptDeleteEvent configID : " + strValueOf, null);
        xw1.a.b(strValueOf, 2, 0L);
        synchronized (this.f331233e.f331242d) {
            if (((HashMap) this.f331233e.f331242d).containsKey(strValueOf)) {
                ww1.b bVar = (ww1.b) ((HashMap) this.f331233e.f331242d).remove(strValueOf);
                if (bVar != null && this.f331233e.f331247i != null) {
                    zq.g.b(z.class, new d$$e(bVar));
                }
                this.f331233e.ma();
                n.aa(this.f331233e);
            }
        }
    }
}
