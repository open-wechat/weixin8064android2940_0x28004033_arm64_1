package vz1;

import com.tencent.mm.autogen.mmdata.rpt.FavAddQualityStruct;
import com.tencent.mm.autogen.mmdata.rpt.FavForwardQualityStruct;
import com.tencent.mm.autogen.mmdata.rpt.FavSyncQualityStruct;
import java.util.HashMap;

/* loaded from: classes13.dex */
public final class g2 {

    /* renamed from: a, reason: collision with root package name */
    public static final g2 f387336a = new g2();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f387337b = new HashMap();

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f387338c = new HashMap();

    /* renamed from: d, reason: collision with root package name */
    public static final HashMap f387339d = new HashMap();

    /* renamed from: e, reason: collision with root package name */
    public static final HashMap f387340e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public static final HashMap f387341f = new HashMap();

    public final FavAddQualityStruct a(long j16) {
        HashMap map = f387337b;
        FavAddQualityStruct favAddQualityStruct = (FavAddQualityStruct) map.get(Long.valueOf(j16));
        if (favAddQualityStruct != null) {
            return favAddQualityStruct;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MircoMsg.FavReport", "[getAddQualityReporter] struct = null, session = " + j16, null);
        FavAddQualityStruct favAddQualityStruct2 = new FavAddQualityStruct();
        map.put(Long.valueOf(j16), favAddQualityStruct2);
        return favAddQualityStruct2;
    }

    public final FavAddQualityStruct b() {
        Long l16 = (Long) f387340e.get(1);
        if (l16 != null) {
            return f387336a.a(l16.longValue());
        }
        return null;
    }

    public final FavForwardQualityStruct c() {
        Long l16 = (Long) f387340e.get(3);
        if (l16 == null) {
            return null;
        }
        long jLongValue = l16.longValue();
        HashMap map = f387339d;
        FavForwardQualityStruct favForwardQualityStruct = (FavForwardQualityStruct) map.get(Long.valueOf(jLongValue));
        if (favForwardQualityStruct != null) {
            return favForwardQualityStruct;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MircoMsg.FavReport", "[getForwardQualityReporter] struct = null, session = " + jLongValue, null);
        FavForwardQualityStruct favForwardQualityStruct2 = new FavForwardQualityStruct();
        map.put(Long.valueOf(jLongValue), favForwardQualityStruct2);
        return favForwardQualityStruct2;
    }

    public final long d(int i16) {
        Long l16 = (Long) f387340e.get(Integer.valueOf(i16));
        if (l16 == null) {
            return -4369L;
        }
        return l16.longValue();
    }

    public final FavSyncQualityStruct e() {
        Long l16 = (Long) f387340e.get(2);
        if (l16 == null) {
            return null;
        }
        long jLongValue = l16.longValue();
        HashMap map = f387338c;
        FavSyncQualityStruct favSyncQualityStruct = (FavSyncQualityStruct) map.get(Long.valueOf(jLongValue));
        if (favSyncQualityStruct != null) {
            return favSyncQualityStruct;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MircoMsg.FavReport", "[getSyncQualityReporter] struct = null, session = " + jLongValue, null);
        FavSyncQualityStruct favSyncQualityStruct2 = new FavSyncQualityStruct();
        map.put(Long.valueOf(jLongValue), favSyncQualityStruct2);
        return favSyncQualityStruct2;
    }

    public final void f(int i16, long j16) {
        f387340e.put(Integer.valueOf(i16), Long.valueOf(j16));
        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[registerCurrentSession] type = " + i16 + ", session = " + j16, null);
        if (i16 == 1) {
            f387337b.put(Long.valueOf(j16), new FavAddQualityStruct());
            com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[registerReporter] register addQuality reporter, session = " + j16, null);
            return;
        }
        if (i16 == 2) {
            f387338c.put(Long.valueOf(j16), new FavSyncQualityStruct());
            com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[registerReporter] register syncQuality reporter, session = " + j16, null);
            return;
        }
        if (i16 != 3) {
            com.tencent.mm.sdk.platformtools.m2.e("MircoMsg.FavReport", "[registerReporter] error report type = " + i16, null);
        } else {
            f387339d.put(Long.valueOf(j16), new FavForwardQualityStruct());
            com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[registerReporter] register forwardQuality reporter, session = " + j16, null);
        }
    }

    public final void g(int i16) {
        HashMap map = f387340e;
        Long l16 = (Long) map.get(Integer.valueOf(i16));
        if (l16 != null) {
            long jLongValue = l16.longValue();
            if (i16 == 1) {
                f387337b.remove(Long.valueOf(jLongValue));
                com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[unRegisterReporter] remove addQuality reporter, session = " + jLongValue, null);
            } else if (i16 == 2) {
                f387338c.remove(Long.valueOf(jLongValue));
                com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[unRegisterReporter] remove syncQuality reporter, session = " + jLongValue, null);
            } else if (i16 != 3) {
                com.tencent.mm.sdk.platformtools.m2.e("MircoMsg.FavReport", "[unRegisterReporter] error report type = " + i16, null);
            } else {
                f387339d.remove(Long.valueOf(jLongValue));
                com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[unRegisterReporter] remove forwardQuality reporter, session = " + jLongValue, null);
            }
        }
        map.put(Integer.valueOf(i16), -11L);
        com.tencent.mm.sdk.platformtools.m2.j("MircoMsg.FavReport", "[unRegisterCurrentSession] type = " + i16 + ", set not register", null);
    }
}
