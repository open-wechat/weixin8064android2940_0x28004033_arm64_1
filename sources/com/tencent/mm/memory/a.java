package com.tencent.mm.memory;

import java.util.Iterator;
import java.util.NavigableMap;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ConcurrentSkipListMap;

/* loaded from: classes11.dex */
public abstract class a extends g {
    public synchronized Object l(Integer num) {
        Object objPoll;
        NavigableMap navigableMapSubMap = ((ConcurrentSkipListMap) this.f64952a).subMap((Object) num, true, (Object) Integer.MAX_VALUE, true);
        if (navigableMapSubMap != null && !navigableMapSubMap.isEmpty()) {
            Iterator it = navigableMapSubMap.keySet().iterator();
            while (true) {
                if (!it.hasNext()) {
                    objPoll = null;
                    break;
                }
                d dVar = (d) navigableMapSubMap.get(Integer.valueOf(((Integer) it.next()).intValue()));
                if (((ConcurrentLinkedQueue) dVar.f64949a).size() > 0) {
                    objPoll = ((ConcurrentLinkedQueue) dVar.f64949a).poll();
                    ((ConcurrentSkipListMap) this.f64952a).put((Integer) dVar.f64950b, dVar);
                    break;
                }
            }
            if (objPoll != null) {
                long jE = e(objPoll);
                synchronized (this) {
                    this.f64954c -= jE;
                }
                return objPoll;
            }
        }
        return null;
    }

    public synchronized Object m(Integer num) {
        Queue queue;
        d dVar = (d) ((ConcurrentSkipListMap) this.f64952a).get(num);
        if (dVar == null || ((ConcurrentLinkedQueue) dVar.f64949a).size() <= 0) {
            if (dVar != null && (queue = dVar.f64949a) != null) {
                ((ConcurrentLinkedQueue) queue).size();
            }
            return null;
        }
        Object objPoll = ((ConcurrentLinkedQueue) dVar.f64949a).poll();
        ((ConcurrentSkipListMap) this.f64952a).put((Integer) dVar.f64950b, dVar);
        long jE = e(objPoll);
        synchronized (this) {
            this.f64954c -= jE;
        }
        return objPoll;
    }
}
