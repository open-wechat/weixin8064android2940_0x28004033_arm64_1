package qh2;

import android.os.SystemClock;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import oh5.f0;

/* loaded from: classes9.dex */
public final class d {

    /* renamed from: b */
    public static long f337029b;

    /* renamed from: c */
    public static long f337030c;

    /* renamed from: d */
    public static boolean f337031d;

    /* renamed from: e */
    public static boolean f337032e;

    /* renamed from: i */
    public static long f337036i;

    /* renamed from: j */
    public static boolean f337037j;

    /* renamed from: a */
    public static final d f337028a = new d();

    /* renamed from: f */
    public static final ConcurrentHashMap f337033f = new ConcurrentHashMap();

    /* renamed from: g */
    public static final ConcurrentHashMap f337034g = new ConcurrentHashMap();

    /* renamed from: h */
    public static final HashSet f337035h = new HashSet();

    public final String a(int i16, int i17) {
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16);
        sb6.append('_');
        sb6.append(i17);
        return sb6.toString();
    }

    public final a b(int i16, int i17) {
        if (i16 == 9 || i16 == 10) {
            i16 = 0;
        }
        return (a) f337033f.get(a(i16, i17));
    }

    public final boolean c(int i16, int i17) {
        m2.j("FinderLiveNewSquareReporter", "isValidPullType: pullType=" + i16 + " tabType=" + i17, null);
        return i16 == 1 || i16 == 0 || i16 == 10 || i16 == 9 || i16 == 21 || i16 == 26;
    }

    public final void d(int i16, int i17, boolean z16, int i18) {
        a aVarB = b(i16, i17);
        if (aVarB != null) {
            aVarB.f337006e = i18;
            m2.j("FinderLiveNewSquareReporter", "notifyLiveExitToSquare: isUseCache=" + z16 + ", pullType=" + i16 + ", tabType=" + i17, null);
            d dVar = f337028a;
            if (!z16) {
                dVar.g(i17);
                return;
            }
            aVarB.f337002a = 0L;
            f337036i = 0L;
            aVarB.f337004c = 0L;
            aVarB.f337005d = 0L;
            aVarB.f337008g = 0L;
            aVarB.f337007f = 0L;
            aVarB.f337010i = 0L;
            aVarB.f337009h = 0L;
            dVar.j(i16, i17);
        }
    }

    public final void e(int i16, int i17) {
        a aVarB = b(i16, i17);
        if (aVarB != null) {
            m2.j("FinderLiveNewSquareReporter", "onDbEnd: tabType=" + i17 + ", pullType=" + i16, null);
            aVarB.f337008g = SystemClock.elapsedRealtime();
            a aVarB2 = f337028a.b(i16, i17);
            if (aVarB2 != null) {
                aVarB2.f337009h = SystemClock.elapsedRealtime();
                m2.j("FinderLiveNewSquareReporter", "onUIShowBegin: tabType=" + i17 + ", pullType=" + i16, null);
            }
        }
    }

    public final void f(int i16, int i17) {
        a aVarB = b(i16, i17);
        if (aVarB != null) {
            m2.j("FinderLiveNewSquareReporter", "onDbStart tabType: " + i17, null);
            aVarB.f337007f = SystemClock.elapsedRealtime();
        }
    }

    public final void g(int i16) {
        m2.j("FinderLiveNewSquareReporter", "onLoadingBarShow tabType: " + i16, null);
        f337036i = SystemClock.elapsedRealtime();
    }

    public final void h(int i16, int i17) {
        f0 f0Var;
        a aVarB = b(i16, i17);
        if (aVarB != null) {
            aVarB.f337010i = SystemClock.elapsedRealtime();
            m2.j("FinderLiveNewSquareReporter", "onUIShowEnd: tabType=" + i17 + ", pullType=" + i16, null);
            f337028a.j(i16, i17);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            m2.j("FinderLiveNewSquareReporter", "onUIShowEnd data is null, tabType=" + i17 + ", pullType=" + i16, null);
        }
    }

    public final void i(boolean z16) {
        f337031d = z16;
        f337029b = SystemClock.elapsedRealtime();
        boolean z17 = ((w6) n0.c(w6.class)).ke().I0(g12.g.f235098a.b() ? "FinderLiveEntrance" : "NearbyEntrance") != null;
        f337032e = z16 && z17;
        m2.j("FinderLiveNewSquareReporter", "saveClickEnterTime isFromClick : " + z16 + " isFromRedClick: " + f337032e + " hasRedDot: " + z17, null);
    }

    public final void j(int i16, int i17) {
        a aVarB = b(i16, i17);
        if (aVarB != null) {
            if (i16 == 21 && aVarB.f337006e != 20) {
                m2.j("FinderLiveNewSquareReporter", "tickReportEnd: do not report when enter live room, cgiType=" + aVarB.f337006e, null);
                return;
            }
            if (i16 == 26 && aVarB.f337006e != 23) {
                m2.j("FinderLiveNewSquareReporter", "tickReportEnd: do not report when end page scroll up, cgiType=" + aVarB.f337006e, null);
                return;
            }
            if (f337031d) {
                aVarB.f337021t = f337030c - aVarB.f337002a;
            }
            if (aVarB.f337005d > 0 && aVarB.f337004c == 0) {
                Long l16 = (Long) f337034g.get(f337028a.a(i16, i17));
                aVarB.f337004c = l16 == null ? 0L : l16.longValue();
                m2.j("FinderLiveNewSquareReporter", "tickReportEnd: get outside start cgi, pullType=" + i16 + ", tabType=" + i17, null);
            }
            ConcurrentHashMap concurrentHashMap = f337034g;
            d dVar = f337028a;
            concurrentHashMap.remove(dVar.a(i16, i17));
            long j16 = f337036i;
            if (j16 <= 0 || j16 < aVarB.f337002a) {
                j16 = aVarB.f337004c;
            }
            aVarB.f337017p = j16 - aVarB.f337002a;
            aVarB.f337018q = aVarB.f337005d - aVarB.f337004c;
            aVarB.f337020s = aVarB.f337008g - aVarB.f337007f;
            aVarB.f337019r = aVarB.f337010i - aVarB.f337009h;
            m2.j("FinderLiveNewSquareReporter", "tickReportEnd: add to report list: pullType=" + i16 + ", tabType=" + i17 + ", enterCost=" + aVarB.f337017p + ", cgiCost=" + aVarB.f337018q + ", dbCost=" + aVarB.f337020s + ", uiCost=" + aVarB.f337019r + ", isClickEnter=" + aVarB.f337003b, null);
            HashSet hashSet = f337035h;
            synchronized (hashSet) {
                if (aVarB.a()) {
                    hashSet.add(aVarB);
                }
            }
        }
        if (f337032e) {
            m2.j("FinderLiveNewSquareReporter", "tickReportEnd isFromRedClick clear reportedData", null);
            f337035h.clear();
            return;
        }
        StringBuilder sb6 = new StringBuilder("tickReportEnd: isFromRedClick=");
        sb6.append(f337032e);
        sb6.append(", reportSize=");
        sb6.append(f337035h.size());
        sb6.append(", pullType=");
        sb6.append(i16);
        sb6.append(", tabType=");
        sb6.append(i17);
        m2.j("FinderLiveNewSquareReporter", sb6.toString(), null);
        if ((!r3.isEmpty()) && i17 == 10000) {
            new y().j();
        }
    }

    public final void k(int i16, int i17, String tabName, int i18, int i19) {
        long jElapsedRealtime;
        kotlin.jvm.internal.o.g(tabName, "tabName");
        String strA = a(i16, i17);
        boolean zC = c(i16, i17);
        ConcurrentHashMap concurrentHashMap = f337033f;
        if (!zC) {
            m2.j("FinderLiveNewSquareReporter", "tickReportStart remove data, key: " + strA, null);
            concurrentHashMap.remove(strA);
            return;
        }
        if (!concurrentHashMap.containsKey(strA)) {
            a aVar = new a();
            aVar.f337015n = i17;
            aVar.f337012k = i16;
            aVar.f337013l = i19;
            aVar.f337016o = tabName;
            aVar.f337014m = i18;
            concurrentHashMap.put(strA, aVar);
            m2.j("FinderLiveNewSquareReporter", "tickReportStart add op tabName=".concat(tabName), null);
        }
        m2.j("FinderLiveNewSquareReporter", "tickReportStart pullTypeParams: " + i16 + " tabType: " + i17 + " tabName: " + tabName, null);
        a aVarB = b(i16, i17);
        if (aVarB != null) {
            if (i16 == 0) {
                aVarB.f337003b = true;
                jElapsedRealtime = f337029b;
            } else {
                f337031d = false;
                f337032e = false;
                jElapsedRealtime = SystemClock.elapsedRealtime();
            }
            aVarB.f337002a = jElapsedRealtime;
        }
    }
}
