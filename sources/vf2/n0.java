package vf2;

import android.os.SystemClock;
import android.util.SparseArray;
import com.tencent.mm.plugin.finder.extension.reddot.ra;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import rg0.j1;

/* loaded from: classes9.dex */
public final class n0 {

    /* renamed from: a, reason: collision with root package name */
    public static final n0 f381356a = new n0();

    /* renamed from: b, reason: collision with root package name */
    public static final int f381357b;

    /* renamed from: c, reason: collision with root package name */
    public static long f381358c;

    /* renamed from: d, reason: collision with root package name */
    public static final SparseArray f381359d;

    static {
        int iIntValue = ((Number) a20.f118939a.u0().p()).intValue();
        f381357b = iIntValue;
        f381359d = new SparseArray();
        m2.j("NearbyConfig", "CACHE_DATA_EXPIRED_MS:" + iIntValue, null);
    }

    public final int a() {
        int iB = b();
        if (iB == 1006) {
            return 112;
        }
        switch (iB) {
            case 1001:
            default:
                return 94;
            case 1002:
                return 15;
            case 1003:
                return 77;
        }
    }

    public final int b() {
        int iY0;
        int iR = j1.u().d().r(y2.USERINFO_FINDER_NEARBY_ENTER_DEFAULT_TAB_INT_SYNC, 0);
        if (iR != 0) {
            int i16 = iR == 2 ? 1002 : 1006;
            m2.j("NearbyConfig", "get3TabTargetTabType: use server config, serverLbsDefaultTab=" + iR + ", targetTabType=" + i16, null);
            return i16;
        }
        int iR2 = j1.u().d().r(y2.USERINFO_FINDER_NEARBY_LAST_TAB_TYPE_INT_SYNC, -1);
        if (iR2 == 1001) {
            iR2 = 1006;
        }
        ra raVarI0 = ((w6) bv4.n0.c(w6.class)).ke().I0("NearbyEntrance");
        if (raVarI0 == null) {
            iY0 = -1;
        } else if (raVarI0.field_ctrInfo.f404135e == 1014) {
            m2.j("Finder.NearbyRedDotLogic", "[getNearbyAliveTabType] entrance red dot is foot print, jump to default tab", null);
            iY0 = -1;
        } else {
            iY0 = raVarI0.Y0();
        }
        m2.j("NearbyConfig", "get3TabTargetTabType: defaultLiveType=1006, lastExitType:" + iR2 + " aliveType=" + iY0, null);
        if (iY0 != -1) {
            return iY0;
        }
        if (iR2 == -1 || iR2 == 1003) {
            return 1006;
        }
        return iR2;
    }

    public final int c(int i16) {
        long jElapsedRealtime = SystemClock.elapsedRealtime() - f381358c;
        Integer num = (Integer) f381359d.get(i16);
        int iIntValue = num == null ? 0 : num.intValue();
        m2.j("NearbyConfig", "getExitLiveTabId expiredMs:" + jElapsedRealtime + " tabId:" + iIntValue + " commentScene: " + i16, null);
        if (jElapsedRealtime > f381357b) {
            return 0;
        }
        return iIntValue;
    }

    public final String d() {
        int iB = b();
        if (iB == 1006) {
            return "8003";
        }
        switch (iB) {
            case 1001:
            default:
                return "1001";
            case 1002:
                return "1002";
            case 1003:
                return "1003";
        }
    }
}
