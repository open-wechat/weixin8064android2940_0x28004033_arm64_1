package pl5;

import java.lang.ref.Reference;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* loaded from: classes14.dex */
public final class t {

    /* renamed from: g */
    public static final Executor f328613g;

    /* renamed from: a */
    public final int f328614a;

    /* renamed from: b */
    public final long f328615b;

    /* renamed from: c */
    public final Runnable f328616c;

    /* renamed from: d */
    public final Deque f328617d;

    /* renamed from: e */
    public final sl5.e f328618e;

    /* renamed from: f */
    public boolean f328619f;

    static {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        SynchronousQueue synchronousQueue = new SynchronousQueue();
        byte[] bArr = ql5.e.f338036a;
        f328613g = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, timeUnit, synchronousQueue, new ql5.d("OkHttp ConnectionPool", true));
    }

    public t() {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        this.f328616c = new s(this);
        this.f328617d = new ArrayDeque();
        this.f328618e = new sl5.e();
        this.f328614a = 5;
        this.f328615b = timeUnit.toNanos(5L);
    }

    public final int a(sl5.d dVar, long j16) {
        List list = dVar.f357287n;
        int i16 = 0;
        while (true) {
            ArrayList arrayList = (ArrayList) list;
            if (i16 >= arrayList.size()) {
                return arrayList.size();
            }
            Reference reference = (Reference) arrayList.get(i16);
            if (reference.get() != null) {
                i16++;
            } else {
                xl5.k.f424770a.m("A connection to " + dVar.f357276c.f328450a.f328419a + " was leaked. Did you forget to close a response body?", ((sl5.i) reference).f357301a);
                arrayList.remove(i16);
                dVar.f357284k = true;
                if (arrayList.isEmpty()) {
                    dVar.f357288o = j16 - this.f328615b;
                    return 0;
                }
            }
        }
    }
}
