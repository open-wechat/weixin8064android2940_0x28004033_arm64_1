package nv2;

import android.os.SystemClock;
import com.tencent.mm.app.k2;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import wk5.i0;

/* loaded from: classes6.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public static final b f314801a = new b();

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f314802b = new ConcurrentHashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final k2 f314803c = new a();

    public static final void a(int i16) {
        String strT;
        long jElapsedRealtime;
        ConcurrentHashMap concurrentHashMap = f314802b;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.remove(Integer.valueOf(i16));
        if (concurrentHashMap2 != null) {
            Iterator it = concurrentHashMap2.entrySet().iterator();
            while (it.hasNext()) {
                c cVar = (c) ((Map.Entry) it.next()).getValue();
                String str = cVar.f314808e;
                if (str == null || str.length() == 0) {
                    strT = cVar.f314807d;
                } else if (cVar.f314813j != 0) {
                    if (cVar.f314812i) {
                        boolean z16 = x8.f182599a;
                        jElapsedRealtime = SystemClock.elapsedRealtime() - cVar.f314813j;
                    } else {
                        boolean z17 = x8.f182599a;
                        jElapsedRealtime = (SystemClock.elapsedRealtime() - cVar.f314813j) / 1000;
                    }
                    strT = i0.t(cVar.f314807d, cVar.f314808e, String.valueOf(cVar.f314811h + jElapsedRealtime), false, 4, null);
                } else {
                    strT = i0.t(cVar.f314807d, cVar.f314808e, String.valueOf(cVar.f314811h), false, 4, null);
                }
                StringBuilder sb6 = new StringBuilder("gamelog.report, logId = ");
                int i17 = cVar.f314805b;
                sb6.append(i17);
                sb6.append(", reportOnDestroy, reportDuration:");
                sb6.append(cVar.f314811h);
                sb6.append(", reportContent = ");
                sb6.append(strT);
                m2.j("MicroMsg.GamePageTimeReport", sb6.toString(), null);
                ql3.f.INSTANCE.e(i17, strT, cVar.f314810g, false);
            }
        }
        f314803c.dead();
    }

    public static final void b(int i16) {
        long jElapsedRealtime;
        String strT;
        ConcurrentHashMap concurrentHashMap = f314802b;
        if (concurrentHashMap == null || concurrentHashMap.isEmpty()) {
            return;
        }
        ConcurrentHashMap concurrentHashMap2 = (ConcurrentHashMap) concurrentHashMap.get(Integer.valueOf(i16));
        Iterator it = concurrentHashMap2 != null ? concurrentHashMap2.entrySet().iterator() : null;
        if (it != null) {
            while (it.hasNext()) {
                c cVar = (c) ((Map.Entry) it.next()).getValue();
                if (cVar.f314814k) {
                    String str = cVar.f314808e;
                    if (str == null || str.length() == 0) {
                        strT = cVar.f314807d;
                    } else {
                        if (cVar.f314812i) {
                            boolean z16 = x8.f182599a;
                            jElapsedRealtime = SystemClock.elapsedRealtime() - cVar.f314813j;
                        } else {
                            boolean z17 = x8.f182599a;
                            jElapsedRealtime = (SystemClock.elapsedRealtime() - cVar.f314813j) / 1000;
                        }
                        strT = i0.t(cVar.f314807d, cVar.f314808e, String.valueOf(cVar.f314811h + jElapsedRealtime), false, 4, null);
                    }
                    m2.j("MicroMsg.GamePageTimeReport", "gamelog.report, logId = " + cVar.f314805b + ", reportContent = " + strT, null);
                    ql3.f.INSTANCE.e(cVar.f314805b, strT, cVar.f314810g, false);
                    synchronized (f314801a) {
                        it.remove();
                    }
                }
            }
        }
    }

    public static final void c(int i16) {
        ConcurrentHashMap concurrentHashMap;
        ConcurrentHashMap concurrentHashMap2 = f314802b;
        if ((concurrentHashMap2 == null || concurrentHashMap2.isEmpty()) || (concurrentHashMap = (ConcurrentHashMap) concurrentHashMap2.get(Integer.valueOf(i16))) == null) {
            return;
        }
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (it.hasNext()) {
            c cVar = (c) ((Map.Entry) it.next()).getValue();
            if (cVar.f314814k) {
                boolean z16 = x8.f182599a;
                cVar.f314813j = SystemClock.elapsedRealtime();
            }
        }
    }
}
