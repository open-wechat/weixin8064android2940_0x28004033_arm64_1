package qo4;

import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes6.dex */
public class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final long f338522a = System.currentTimeMillis();

    /* renamed from: b, reason: collision with root package name */
    public final ConcurrentLinkedDeque f338523b = new ConcurrentLinkedDeque();

    /* renamed from: c, reason: collision with root package name */
    public final HashMap f338524c = new HashMap();

    public void a(String str, long j16) {
        this.f338523b.add(new h2(this, str, j16, ""));
        if (str.equals("onPageStarted") || str.equals("onPageFinished") || str.equals("getA8KeyStart") || str.equals("getA8KeyEnd") || str.equals("firstScreenTimestamp") || str.equals("firstScreenTime")) {
            HashMap map = this.f338524c;
            if (map.get(str) == null) {
                map.put(str, new h2(this, str, j16, ""));
            }
            ((h2) map.get(str)).f338518b = j16;
        }
    }

    public long b(String str, long j16) {
        ConcurrentLinkedDeque concurrentLinkedDeque = this.f338523b;
        if (concurrentLinkedDeque != null && !concurrentLinkedDeque.isEmpty()) {
            Iterator it = concurrentLinkedDeque.iterator();
            while (it.hasNext()) {
                h2 h2Var = (h2) it.next();
                if (h2Var.f338517a.equals(str)) {
                    return h2Var.f338518b;
                }
            }
        }
        return j16;
    }
}
