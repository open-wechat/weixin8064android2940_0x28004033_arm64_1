package fk2;

import android.os.SystemClock;
import com.tencent.mm.autogen.mmdata.rpt.FinderLivePerformanceDataStruct;
import com.tencent.mm.plugin.finder.storage.FeedData;
import org.json.JSONException;
import org.json.JSONObject;
import x52.nl;

/* loaded from: classes3.dex */
public final class k1 {

    /* renamed from: a */
    public static final k1 f230394a = new k1();

    /* renamed from: b */
    public static long f230395b = 0;

    /* renamed from: c */
    public static long f230396c = 0;

    /* renamed from: d */
    public static j1 f230397d = null;

    /* renamed from: e */
    public static boolean f230398e = false;

    /* renamed from: f */
    public static boolean f230399f = false;

    /* renamed from: g */
    public static boolean f230400g = true;

    /* renamed from: h */
    public static boolean f230401h;

    public static void e(k1 k1Var, boolean z16, boolean z17, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = false;
        }
        if ((i16 & 2) != 0) {
            z17 = false;
        }
        k1Var.getClass();
        if (z17) {
            return;
        }
        f230398e = z16;
        j1 j1Var = f230397d;
        if (j1Var != null) {
            j1Var.f230373a = SystemClock.elapsedRealtime();
        }
        if (!k1Var.c()) {
            f230396c = 2L;
        }
        f230401h = true;
    }

    public final JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        j1 j1Var = f230397d;
        if (j1Var != null) {
            k1 k1Var = f230394a;
            if (k1Var.c()) {
                jSONObject.put("realFirstFrameTime", j1Var.f230374b - j1Var.f230379g);
            } else {
                jSONObject.put("realFirstFrameTime", j1Var.f230374b - j1Var.f230373a);
            }
            jSONObject.put("isPrePlay", k1Var.c());
        }
        return jSONObject;
    }

    public final long b(long j16) {
        if (j16 < 0) {
            return 0L;
        }
        return j16;
    }

    public final boolean c() {
        nl nlVar = nl.f420402a;
        return ((Number) ((o32.g) ((oh5.n) nl.J3).getValue()).p()).intValue() == 1;
    }

    public final void d(vh0.g gVar, FeedData feedData) {
        j1 j1Var = f230397d;
        if (j1Var != null) {
            j1Var.f230374b = SystemClock.elapsedRealtime();
        }
        j1 j1Var2 = f230397d;
        if (j1Var2 != null) {
            if (j1Var2.f230373a == 0 || j1Var2.f230374b == 0 || j1Var2.f230375c == 0 || j1Var2.f230377e == 0 || j1Var2.f230376d == 0 || j1Var2.f230378f == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReporter", "report invalid data, startTime=" + j1Var2.f230373a + ", firstFrame=" + j1Var2.f230374b + ", startPlay=" + j1Var2.f230375c + ", decodeStart=" + j1Var2.f230377e + ", connectSuccess=" + j1Var2.f230376d + "playBegin=" + j1Var2.f230378f, null);
                return;
            }
            FinderLivePerformanceDataStruct finderLivePerformanceDataStruct = new FinderLivePerformanceDataStruct();
            finderLivePerformanceDataStruct.f54433d = f230395b;
            finderLivePerformanceDataStruct.f54434e = f230398e ? 3L : f230396c;
            boolean z16 = f230401h;
            k1 k1Var = f230394a;
            if (z16 || f230396c != 2) {
                String string = k1Var.a().toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                finderLivePerformanceDataStruct.f54444o = finderLivePerformanceDataStruct.b("data", wk5.i0.r(string, ",", ";", false), true);
                finderLivePerformanceDataStruct.f54435f = k1Var.b(j1Var2.f230374b - j1Var2.f230373a);
                finderLivePerformanceDataStruct.f54436g = k1Var.b(j1Var2.f230375c - j1Var2.f230373a);
            } else {
                String string2 = k1Var.a().toString();
                kotlin.jvm.internal.o.f(string2, "toString(...)");
                finderLivePerformanceDataStruct.f54444o = finderLivePerformanceDataStruct.b("data", wk5.i0.r(string2, ",", ";", false), true);
                finderLivePerformanceDataStruct.f54435f = 0L;
                finderLivePerformanceDataStruct.f54436g = 0L;
            }
            finderLivePerformanceDataStruct.f54437h = k1Var.b(j1Var2.f230376d - j1Var2.f230375c);
            finderLivePerformanceDataStruct.f54438i = k1Var.b(j1Var2.f230377e - j1Var2.f230376d);
            finderLivePerformanceDataStruct.f54439j = k1Var.b(j1Var2.f230374b - j1Var2.f230378f);
            finderLivePerformanceDataStruct.f54440k = f230399f ? 1 : 0;
            finderLivePerformanceDataStruct.f54441l = k1Var.b(j1Var2.f230374b - j1Var2.f230375c);
            if (gVar != null) {
                finderLivePerformanceDataStruct.f54442m = finderLivePerformanceDataStruct.b("snn", gVar.f381696p, true);
                finderLivePerformanceDataStruct.f54443n = gVar.f381682b;
            } else if (feedData != null) {
                finderLivePerformanceDataStruct.f54442m = finderLivePerformanceDataStruct.b("snn", feedData.getNickName(), true);
                finderLivePerformanceDataStruct.f54443n = feedData.getLiveId();
            }
            finderLivePerformanceDataStruct.k();
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveReporter", "report23799 info:" + finderLivePerformanceDataStruct.n(), null);
        }
    }
}
