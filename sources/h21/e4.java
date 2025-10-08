package h21;

import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes8.dex */
public class e4 implements e65.c {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ List f258163a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f258164b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ w0 f258165c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k4 f258166d;

    public e4(List list, List list2, w0 w0Var, k4 k4Var) {
        this.f258163a = list;
        this.f258164b = list2;
        this.f258165c = w0Var;
        this.f258166d = k4Var;
    }

    @Override // e65.c
    public Object call() {
        e65.b bVarC = e65.u.c();
        ConcurrentLinkedQueue concurrentLinkedQueue = new ConcurrentLinkedQueue();
        List list = this.f258163a;
        b4 b4Var = new b4(this, new AtomicInteger(list.size()), concurrentLinkedQueue, bVarC);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((e65.q) ((e65.q) it.next()).b(new d4(this, concurrentLinkedQueue, b4Var))).p(new c4(this, b4Var));
        }
        return null;
    }
}
