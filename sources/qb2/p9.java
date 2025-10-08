package qb2;

import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.wcdb.core.Database;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.concurrent.ConcurrentHashMap;
import wq4.g42;

/* loaded from: classes13.dex */
public final class p9 implements rb2.b2 {

    /* renamed from: g */
    public tb2.e f334792g;

    /* renamed from: a */
    public final PriorityQueue f334786a = new PriorityQueue();

    /* renamed from: b */
    public Map f334787b = new HashMap();

    /* renamed from: c */
    public final Map f334788c = new ConcurrentHashMap();

    /* renamed from: d */
    public final SparseArray f334789d = new SparseArray();

    /* renamed from: e */
    public final List f334790e = new LinkedList();

    /* renamed from: f */
    public final List f334791f = new LinkedList();

    /* renamed from: h */
    public final com.tencent.mm.sdk.platformtools.q3 f334793h = new com.tencent.mm.sdk.platformtools.q3("FinderLivePollingService");

    /* renamed from: i */
    public final Runnable f334794i = new a9(this);

    public static final void b(p9 p9Var) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.q3 q3Var = p9Var.f334793h;
        Runnable runnable = p9Var.f334794i;
        q3Var.removeCallbacks(runnable);
        HashSet hashSet = new HashSet();
        PriorityQueue priorityQueue = p9Var.f334786a;
        Iterator it = priorityQueue.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            x8 x8Var = (x8) it.next();
            if (hashSet.contains(Integer.valueOf(x8Var.f335114d))) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.FinderLivePollingService", "duplicate pending command found, remove it ".concat(p9Var.c()), null);
                it.remove();
            } else {
                hashSet.add(Integer.valueOf(x8Var.f335114d));
            }
        }
        x8 x8Var2 = (x8) priorityQueue.peek();
        if (x8Var2 != null) {
            if (x8Var2.f335116f) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "checkNextPollingRequestTime first command is disabled ".concat(p9Var.c()), null);
            } else {
                long j16 = x8Var2.f335118h;
                if (j16 == 0 || j16 <= SystemClock.uptimeMillis()) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "checkNextPollingRequestTime doRequestNow:" + x8Var2 + ' ' + p9Var.c(), null);
                    q3Var.post(runnable);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "checkNextPollingRequestTime pendingRequest:" + x8Var2 + ' ' + p9Var.c(), null);
                    q3Var.postAtTime(runnable, j16);
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "checkNextPollingRequestTime pendingList is empty ".concat(p9Var.c()), null);
        }
    }

    @Override // rb2.b2
    public void a(rb2.c2 cgi, int i16, int i17, String str, g42 resp) {
        kotlin.jvm.internal.o.g(cgi, "cgi");
        kotlin.jvm.internal.o.g(resp, "resp");
        this.f334793h.post(new f9(this, cgi, i16, i17, resp, str));
    }

    public final String c() {
        StringBuilder sb6 = new StringBuilder(" || pendingCommandList: [");
        Iterator it = this.f334786a.iterator();
        while (it.hasNext()) {
            sb6.append(((x8) it.next()).toString());
            sb6.append(",");
        }
        sb6.append("] requestingCommandList: [");
        Iterator it5 = this.f334787b.values().iterator();
        while (it5.hasNext()) {
            sb6.append(((x8) it5.next()).toString());
            sb6.append(",");
        }
        sb6.append("] enabledCmdIds:[" + d(this.f334790e) + ']');
        sb6.append("] enabledCmdIdsInMiniMode:[" + d(this.f334791f) + ']');
        sb6.append(" now:[" + SystemClock.uptimeMillis() + ']');
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final String d(List list) {
        StringBuilder sb6 = new StringBuilder();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb6.append(((Number) it.next()).intValue());
            sb6.append(",");
        }
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final void e(int i16, com.tencent.mm.protobuf.f req, y8 callback, boolean z16) {
        kotlin.jvm.internal.o.g(req, "req");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f334793h.post(new k9(this, i16, req, callback, z16));
    }

    public final void f(int i16) {
        this.f334793h.post(new m9(i16, this));
    }

    public final void g(int i16, boolean z16, boolean z17) {
        Object next;
        x8 x8Var = (x8) this.f334787b.get(Integer.valueOf(i16));
        if (x8Var != null) {
            x8Var.f335116f = z16;
            if (z16) {
                x8Var.f335118h = Database.DictDefaultMatchValue;
            }
        }
        PriorityQueue priorityQueue = this.f334786a;
        Iterator it = priorityQueue.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((x8) next).f335114d == i16) {
                    break;
                }
            }
        }
        x8 x8Var2 = (x8) next;
        if (x8Var2 != null) {
            priorityQueue.remove(x8Var2);
            x8Var2.f335116f = z16;
            if (z16) {
                x8Var2.f335118h = Database.DictDefaultMatchValue;
            }
            if (!z16) {
                x8Var2.f335118h = z17 ? 0L : SystemClock.uptimeMillis() + (x8Var2.f335117g * 1000);
            }
            priorityQueue.add(x8Var2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FinderLivePollingService", "updateCmdIdDisabledState " + i16 + ' ' + z16 + ' ' + z17 + ' ' + c(), null);
        }
    }

    public final void h(int i16, com.tencent.mm.protobuf.f req) {
        kotlin.jvm.internal.o.g(req, "req");
        this.f334793h.post(new n9(i16, req, this));
    }
}
