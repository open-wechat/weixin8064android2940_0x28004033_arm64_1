package pw1;

import com.tencent.mm.autogen.events.NewEdgeScriptUpdateEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.bl;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ NewEdgeScriptUpdateEvent f331230d;

    /* renamed from: e */
    public final /* synthetic */ n f331231e;

    public h(n nVar, NewEdgeScriptUpdateEvent newEdgeScriptUpdateEvent) {
        this.f331231e = nVar;
        this.f331230d = newEdgeScriptUpdateEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        bl blVar;
        NewEdgeScriptUpdateEvent newEdgeScriptUpdateEvent = this.f331230d;
        if (newEdgeScriptUpdateEvent == null || (blVar = newEdgeScriptUpdateEvent.f51876g) == null) {
            return;
        }
        long j16 = blVar.f212426a;
        if (j16 <= 0 || blVar.f212427b == null) {
            return;
        }
        String strValueOf = String.valueOf(j16);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mNewEdgeScriptUpdateEvent configID : " + strValueOf, null);
        xw1.a.b(strValueOf, 1, 0L);
        synchronized (this.f331231e.f331242d) {
            ww1.b bVarB = this.f331231e.f331246h.b(strValueOf, this.f331230d.f51876g.f212427b);
            if (bVarB == null) {
                return;
            }
            ((HashMap) this.f331231e.f331242d).put(bVarB.f417760a, bVarB);
            if (this.f331231e.f331247i != null) {
                zq.g.b(z.class, new d$$f(bVarB));
            }
            this.f331231e.ma();
            n.aa(this.f331231e);
            n nVar = this.f331231e;
            nVar.f331245g.post(new e(nVar));
        }
    }
}
