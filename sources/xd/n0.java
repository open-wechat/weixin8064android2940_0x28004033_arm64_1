package xd;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.websocket.libwcwss.WcwssNative;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class n0 implements WcwssNative.IWcWssReportListener {
    public n0(x0 x0Var) {
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssReportListener
    public int getNetworkType() {
        try {
            int i16 = w4.i(a3.f181960a);
            m2.j("Luggage.WcWssNativeInstallHelper", "getStatisticsNetType ret:%d", Integer.valueOf(i16));
            if (i16 == -1) {
                return -1;
            }
            if (w4.o(a3.f181960a)) {
                return 3;
            }
            if (w4.p(a3.f181960a)) {
                return 4;
            }
            if (w4.q(a3.f181960a)) {
                return 5;
            }
            if (i16 == 0) {
                return 1;
            }
            return w4.x(i16) ? 2 : 6;
        } catch (Exception e16) {
            m2.n("Luggage.WcWssNativeInstallHelper", e16, "getStatisticsNetType_", new Object[0]);
            return -1;
        }
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssReportListener
    public void onIdKeyStat(int[] iArr, int[] iArr2, int[] iArr3) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < iArr.length; i16++) {
            arrayList.add(new IDKey(iArr[i16], iArr2[i16], iArr3[i16]));
        }
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
    }

    @Override // com.tencent.mm.websocket.libwcwss.WcwssNative.IWcWssReportListener
    public void onKvStat(int i16, String str) {
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).b(i16, str);
    }
}
