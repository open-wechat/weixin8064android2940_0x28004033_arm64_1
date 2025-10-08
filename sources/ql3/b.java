package ql3;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f338025a;

    /* renamed from: c, reason: collision with root package name */
    public long f338027c;

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f338028d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final long f338026b = 300000;

    public b(int i16) {
        this.f338025a = i16;
    }

    public final void a(int i16, long j16) {
        HashMap map = this.f338028d;
        Long l16 = (Long) map.get(Integer.valueOf(i16));
        if (l16 != null) {
            j16 += l16.longValue();
        }
        map.put(Integer.valueOf(i16), Long.valueOf(j16));
    }

    public void b(int i16, int i17, long j16) {
        synchronized (this) {
            a(i16, j16);
            a(i17, 1L);
            c();
        }
    }

    public final void c() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis - this.f338027c > this.f338026b) {
            Iterator it = this.f338028d.entrySet().iterator();
            while (it.hasNext()) {
                f.INSTANCE.idkeyStat(this.f338025a, ((Integer) r3.getKey()).intValue(), ((Long) ((Map.Entry) it.next()).getValue()).longValue(), false);
            }
            this.f338027c = jCurrentTimeMillis;
        }
    }
}
