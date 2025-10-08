package pw1;

import com.tencent.mm.autogen.events.SessionEdgeScriptChangeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.tt;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class l implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SessionEdgeScriptChangeEvent f331238d;

    /* renamed from: e */
    public final /* synthetic */ n f331239e;

    public l(n nVar, SessionEdgeScriptChangeEvent sessionEdgeScriptChangeEvent) {
        this.f331239e = nVar;
        this.f331238d = sessionEdgeScriptChangeEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        tt ttVar;
        SessionEdgeScriptChangeEvent sessionEdgeScriptChangeEvent = this.f331238d;
        if (sessionEdgeScriptChangeEvent == null || (ttVar = sessionEdgeScriptChangeEvent.f52101g) == null) {
            return;
        }
        long j16 = ttVar.f214182a;
        if (j16 == 0) {
            return;
        }
        String strValueOf = String.valueOf(j16);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mSessionPageConfigChangeEvent configID : " + strValueOf + ", isDel : " + this.f331238d.f52101g.f214184c, null);
        if (this.f331238d.f52101g.f214184c.booleanValue()) {
            xw1.a.b(strValueOf, 2, 0L);
        } else {
            xw1.a.b(strValueOf, 1, 0L);
        }
        synchronized (this.f331239e.f331242d) {
            if (this.f331238d.f52101g.f214184c.booleanValue()) {
                if (!((HashMap) this.f331239e.f331242d).containsKey(strValueOf)) {
                    return;
                }
                ww1.b bVar = (ww1.b) ((HashMap) this.f331239e.f331242d).remove(strValueOf);
                if (bVar != null && this.f331239e.f331247i != null) {
                    zq.g.b(z.class, new d$$e(bVar));
                }
            } else {
                if (ym5.l.e(this.f331238d.f52101g.f214183b)) {
                    return;
                }
                final ww1.b bVar2 = (ww1.b) ((HashMap) this.f331239e.f331242d).get(strValueOf);
                if (bVar2 != null && ym5.l.c(bVar2.f417772m, this.f331238d.f52101g.f214183b)) {
                    ((d) this.f331239e.f331247i).getClass();
                    zq.g.b(z.class, new zq.o() { // from class: pw1.d$$b
                        @Override // zq.o
                        public final boolean a(zq.n nVar) {
                            ((pz.a) ((z) nVar)).getClass();
                            kw1.f fVarFa = kw1.f.fa();
                            fVarFa.getClass();
                            ww1.b bVar3 = bVar2;
                            if (bVar3 == null) {
                                return false;
                            }
                            if (kw1.i.g()) {
                                fVarFa.f294356o.post(new kw1.e(fVarFa, bVar3));
                            }
                            m2.j("EdgeComputingMgr", "[EdgeComputingMgr] onScriptConfigSame sameConfig : " + bVar3.f417760a, null);
                            return false;
                        }
                    });
                    return;
                }
                ww1.b bVarF = this.f331239e.f331246h.f(strValueOf, this.f331238d.f52101g.f214183b);
                if (bVarF == null) {
                    return;
                }
                ((HashMap) this.f331239e.f331242d).put(bVarF.f417760a, bVarF);
                if (this.f331239e.f331247i != null) {
                    zq.g.b(z.class, new d$$f(bVarF));
                }
            }
            this.f331239e.ma();
            n.aa(this.f331239e);
        }
    }
}
