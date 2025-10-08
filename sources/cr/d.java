package cr;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes9.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ i f205416d;

    public d(i iVar) {
        this.f205416d = iVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f205416d.getClass();
        u55.c cVar = u55.c.f370179b;
        cVar.getClass();
        ArrayList arrayList = new ArrayList();
        HashMap map = (HashMap) cVar.f370180a;
        Iterator it = map.keySet().iterator();
        while (it.hasNext()) {
            u55.a aVar = (u55.a) map.get((u55.b) it.next());
            if (aVar != null) {
                arrayList.add(aVar);
            }
        }
        Iterator it5 = arrayList.iterator();
        boolean z16 = false;
        while (it5.hasNext()) {
            u55.a aVar2 = (u55.a) it5.next();
            if (aVar2.a()) {
                if (aVar2.f370173a.equals("HEAVY_USER_CONTACT")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1987L, 10L, 1L);
                    ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262059n);
                } else if (aVar2.f370173a.equals("HEAVY_USER_SESSION")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1987L, 11L, 1L);
                    ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262058m);
                } else if (aVar2.f370173a.equals("HEAVY_USER_STORAGE")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1987L, 12L, 1L);
                    ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262060o);
                } else if (aVar2.f370173a.equals("HEAVY_USER_GAME")) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1987L, 13L, 1L);
                    ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262061p);
                }
                z16 = true;
            }
        }
        if (!z16) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1987L, 2L, 1L);
            return;
        }
        com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1987L, 1L, 1L);
        ((gj1.d) ((hj1.l) bv4.n0.c(hj1.l.class))).fa(hj1.b.f262057l);
    }
}
