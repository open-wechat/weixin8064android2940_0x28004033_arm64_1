package au0;

import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes3.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ q f9231d;

    public p(q qVar) {
        this.f9231d = qVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StringBuilder sb6 = new StringBuilder("NetSceneInspect duplicating callback: ");
        q qVar = this.f9231d;
        sb6.append(qVar.e());
        sb6.append(" - dump: ");
        oh5.g gVar = qVar.f9241n;
        sb6.append(((List) ((oh5.n) gVar).getValue()).size());
        m2.s("MicroMsg.NetSceneQueueTracker", sb6.toString(), null);
        int i16 = 0;
        for (Object obj : (List) ((oh5.n) gVar).getValue()) {
            int i17 = i16 + 1;
            if (i16 < 0) {
                ph5.c0.p();
                throw null;
            }
            m2.s("MicroMsg.NetSceneQueueTracker", "\tcaller " + i16 + ':', null);
            String strC = c4.c((Throwable) obj);
            if (strC != null) {
                Iterator it = wk5.n0.b0(strC, new String[]{"\n"}, false, 0, 6, null).iterator();
                while (it.hasNext()) {
                    m2.s("MicroMsg.NetSceneQueueTracker", "\t\t- " + ((String) it.next()), null);
                }
            }
            i16 = i17;
        }
    }
}
