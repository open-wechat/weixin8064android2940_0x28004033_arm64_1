package l;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CountDownLatch;

/* loaded from: classes11.dex */
public class d {

    /* renamed from: a, reason: collision with root package name */
    public List f294778a = Collections.emptyList();

    /* renamed from: b, reason: collision with root package name */
    public CountDownLatch f294779b = null;

    public CountDownLatch a() {
        CountDownLatch countDownLatch = this.f294779b;
        if (countDownLatch == null) {
            Iterator it = this.f294778a.iterator();
            int i16 = 0;
            while (it.hasNext()) {
                if (!((c) it.next()).f294777e) {
                    i16++;
                }
            }
            countDownLatch = new CountDownLatch(i16);
        }
        for (c cVar : this.f294778a) {
            ((ib5.c) ib5.d.f269223c).execute(new b(cVar, countDownLatch));
        }
        this.f294778a.clear();
        this.f294779b = countDownLatch;
        return countDownLatch;
    }

    public synchronized d b(Runnable runnable, boolean z16) {
        if (runnable == null) {
            throw new IllegalArgumentException("task".concat(" can not be null"));
        }
        if (Collections.emptyList() == this.f294778a) {
            this.f294778a = new ArrayList();
        }
        this.f294778a.add(new c(runnable, z16));
        return this;
    }
}
