package com.tencent.mm.feature.performance;

import com.tencent.mm.vfs.r6;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public class i2 implements Runnable {
    public i2(c2 c2Var) {
    }

    @Override // java.lang.Runnable
    public void run() {
        r6 r6Var = pe3.b.f326758b;
        r6 r6Var2 = pe3.b.f326758b;
        if ((r6Var2 == null || r6Var2.i()) ? false : true) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.HprofCleaner", r6Var2.o() + " not writable", null);
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            List listG = ph5.z.G(pe3.b.f326759c);
            ArrayList arrayList = new ArrayList(ph5.d0.q(listG, 10));
            Iterator it = ((ArrayList) listG).iterator();
            while (it.hasNext()) {
                arrayList.add(new r6((String) it.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it5 = arrayList.iterator();
            while (it5.hasNext()) {
                Object next = it5.next();
                r6 r6Var3 = (r6) next;
                if (r6Var3.m() && r6Var3.w()) {
                    arrayList2.add(next);
                }
            }
            Iterator it6 = arrayList2.iterator();
            while (it6.hasNext()) {
                r6[] r6VarArrF = ((r6) it6.next()).F(new pe3.a(jCurrentTimeMillis));
                if (r6VarArrF != null) {
                    for (r6 r6Var4 : r6VarArrF) {
                        if (r6Var4.m() && r6Var4.x()) {
                            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.HprofCleaner", "clean " + r6Var4.o() + ", last modify: " + r6Var4.y(), null);
                            r6Var4.l();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            vi.j.d("MicroMsg.HprofCleaner", th6, "", new Object[0]);
        }
    }
}
