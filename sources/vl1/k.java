package vl1;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes10.dex */
public final class k implements de5.j {
    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "CalcWxNewService.EventRunnable";
    }

    @Override // java.lang.Runnable
    public void run() {
        ArrayList arrayList;
        long jC2 = x.f384279a.l().c2();
        HashSet hashSet = x.f384284f;
        synchronized (hashSet) {
            arrayList = new ArrayList();
            Iterator it = hashSet.iterator();
            while (true) {
                boolean z16 = true;
                if (it.hasNext()) {
                    Object next = it.next();
                    if (((Number) next).longValue() > jC2) {
                        z16 = false;
                    }
                    if (z16) {
                        arrayList.add(next);
                    }
                } else {
                    x.f384284f.clear();
                    x.f384285g = false;
                }
            }
        }
        try {
            x.f384279a.l().G0(arrayList, true, null);
        } catch (Exception e16) {
            m2.n("MicroMsg.CalcWxNewService", e16, "Mark dirty failed: " + arrayList, new Object[0]);
        }
    }
}
