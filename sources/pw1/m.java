package pw1;

import com.tencent.mm.autogen.events.SessionEdgeSqlChangeEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.ut;
import java.util.HashMap;

/* loaded from: classes8.dex */
public class m implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SessionEdgeSqlChangeEvent f331240d;

    /* renamed from: e */
    public final /* synthetic */ n f331241e;

    public m(n nVar, SessionEdgeSqlChangeEvent sessionEdgeSqlChangeEvent) {
        this.f331241e = nVar;
        this.f331240d = sessionEdgeSqlChangeEvent;
    }

    @Override // java.lang.Runnable
    public void run() {
        ut utVar;
        SessionEdgeSqlChangeEvent sessionEdgeSqlChangeEvent = this.f331240d;
        if (sessionEdgeSqlChangeEvent == null || (utVar = sessionEdgeSqlChangeEvent.f52102g) == null) {
            return;
        }
        long j16 = utVar.f214293a;
        if (j16 == 0) {
            return;
        }
        String strValueOf = String.valueOf(j16);
        m2.j("EdgeComputingConfigService", "[EdgeComputingConfigService] mSessionEdgeSqlChangeEvent configID : " + strValueOf + ", isDel : " + this.f331240d.f52102g.f214295c, null);
        if (this.f331240d.f52102g.f214295c.booleanValue()) {
            xw1.a.b(strValueOf, 9, 0L);
        } else {
            xw1.a.b(strValueOf, 8, 0L);
        }
        synchronized (this.f331241e.f331243e) {
            if (this.f331240d.f52102g.f214295c.booleanValue()) {
                if (!((HashMap) this.f331241e.f331243e).containsKey(strValueOf)) {
                    return;
                }
                ww1.c cVar = (ww1.c) ((HashMap) this.f331241e.f331243e).remove(strValueOf);
                if (cVar != null && this.f331241e.f331247i != null) {
                    zq.g.b(z.class, new d$$d(cVar));
                }
            } else {
                if (ym5.l.e(this.f331240d.f52102g.f214294b)) {
                    return;
                }
                final ww1.c cVar2 = (ww1.c) ((HashMap) this.f331241e.f331243e).get(strValueOf);
                if (cVar2 != null && ym5.l.c(cVar2.f417780g, this.f331240d.f52102g.f214294b)) {
                    ((d) this.f331241e.f331247i).getClass();
                    zq.g.b(z.class, new zq.o() { // from class: pw1.d$$c
                        @Override // zq.o
                        public final boolean a(zq.n nVar) {
                            ((pz.a) ((z) nVar)).getClass();
                            kw1.f.fa().getClass();
                            ww1.c cVar3 = cVar2;
                            if (cVar3 == null) {
                                return false;
                            }
                            m2.j("EdgeComputingMgr", "[EdgeComputingMgr] onSqlConfigSame sameConfig : " + cVar3.f417774a, null);
                            return false;
                        }
                    });
                    return;
                }
                ww1.c cVarG = this.f331241e.f331246h.g(strValueOf, this.f331240d.f52102g.f214294b);
                if (cVarG == null) {
                    return;
                }
                ((HashMap) this.f331241e.f331243e).put(cVarG.f417774a, cVarG);
                if (this.f331241e.f331247i != null) {
                    zq.g.b(z.class, new d$$a(cVarG));
                }
            }
            this.f331241e.sa();
        }
    }
}
