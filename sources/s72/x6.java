package s72;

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
public final class x6 implements rb2.b2 {

    /* renamed from: g, reason: collision with root package name */
    public boolean f353486g;

    /* renamed from: h, reason: collision with root package name */
    public h6 f353487h;

    /* renamed from: a, reason: collision with root package name */
    public final PriorityQueue f353480a = new PriorityQueue();

    /* renamed from: b, reason: collision with root package name */
    public Map f353481b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public final Map f353482c = new ConcurrentHashMap();

    /* renamed from: d, reason: collision with root package name */
    public final SparseArray f353483d = new SparseArray();

    /* renamed from: e, reason: collision with root package name */
    public final List f353484e = new LinkedList();

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f353485f = oh5.h.a(l6.f353110d);

    /* renamed from: i, reason: collision with root package name */
    public final Runnable f353488i = new j6(this);

    public static final void b(x6 x6Var) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.q3 q3VarD = x6Var.d();
        Runnable runnable = x6Var.f353488i;
        q3VarD.removeCallbacks(runnable);
        if (x6Var.f353486g) {
            return;
        }
        HashSet hashSet = new HashSet();
        PriorityQueue priorityQueue = x6Var.f353480a;
        Iterator it = priorityQueue.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            f6 f6Var = (f6) it.next();
            if (hashSet.contains(Integer.valueOf(f6Var.f352954d))) {
                com.tencent.mm.sdk.platformtools.m2.s("Finder.LivePollingService", "duplicate pending command found, remove it ".concat(x6Var.c()), null);
                it.remove();
            } else {
                hashSet.add(Integer.valueOf(f6Var.f352954d));
            }
        }
        f6 f6Var2 = (f6) priorityQueue.peek();
        if (f6Var2 != null) {
            if (f6Var2.f352956f) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "checkNextPollingRequestTime first command is disabled ".concat(x6Var.c()), null);
            } else {
                long j16 = f6Var2.f352958h;
                if (j16 == 0 || j16 <= SystemClock.uptimeMillis()) {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "checkNextPollingRequestTime doRequestNow:" + f6Var2 + ' ' + x6Var.c(), null);
                    x6Var.d().post(runnable);
                } else {
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "checkNextPollingRequestTime pendingRequest:" + f6Var2 + ' ' + x6Var.c(), null);
                    x6Var.d().postAtTime(runnable, j16);
                }
            }
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "checkNextPollingRequestTime pendingList is empty ".concat(x6Var.c()), null);
        }
    }

    @Override // rb2.b2
    public void a(rb2.c2 cgi, int i16, int i17, String str, g42 resp) {
        kotlin.jvm.internal.o.g(cgi, "cgi");
        kotlin.jvm.internal.o.g(resp, "resp");
        d().post(new p6(this, i16, i17, resp, str, cgi));
    }

    public final String c() {
        StringBuilder sb6 = new StringBuilder(" || pendingCommandList: [");
        Iterator it = this.f353480a.iterator();
        while (it.hasNext()) {
            sb6.append(((f6) it.next()).toString());
            sb6.append(",");
        }
        sb6.append("] requestingCommandList: [");
        Iterator it5 = this.f353481b.values().iterator();
        while (it5.hasNext()) {
            sb6.append(((f6) it5.next()).toString());
            sb6.append(",");
        }
        sb6.append("] enabledCmdIds:[" + e(this.f353484e) + ']');
        sb6.append(" now:[" + SystemClock.uptimeMillis() + ']');
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final com.tencent.mm.sdk.platformtools.q3 d() {
        return (com.tencent.mm.sdk.platformtools.q3) ((oh5.n) this.f353485f).getValue();
    }

    public final String e(List list) {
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

    public final void f(int i16, boolean z16, boolean z17) {
        Object next;
        f6 f6Var = (f6) this.f353481b.get(Integer.valueOf(i16));
        if (f6Var != null) {
            f6Var.f352956f = z16;
            if (z16) {
                f6Var.f352958h = Database.DictDefaultMatchValue;
            }
        }
        PriorityQueue priorityQueue = this.f353480a;
        Iterator it = priorityQueue.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((f6) next).f352954d == i16) {
                    break;
                }
            }
        }
        f6 f6Var2 = (f6) next;
        if (f6Var2 != null) {
            priorityQueue.remove(f6Var2);
            f6Var2.f352956f = z16;
            if (z16) {
                f6Var2.f352958h = Database.DictDefaultMatchValue;
            }
            if (!z16) {
                f6Var2.f352958h = z17 ? 0L : SystemClock.uptimeMillis() + (f6Var2.f352957g * 1000);
            }
            priorityQueue.add(f6Var2);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePollingService", "updateCmdIdDisabledState " + i16 + ' ' + z16 + ' ' + z17 + ' ' + c(), null);
        }
    }
}
