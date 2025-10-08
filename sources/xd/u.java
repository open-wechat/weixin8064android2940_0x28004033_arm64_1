package xd;

import com.tencent.mars.smc.IDKey;
import com.tencent.mm.game.liblockstep.LockStepNative;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.ArrayList;

/* loaded from: classes8.dex */
public class u implements LockStepNative.ILockStepReportListener {
    public u(z zVar) {
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepReportListener
    public int getNetworkType() {
        try {
            x61.y yVarE = x61.z.E(a3.f181960a);
            m2.j("Luggage.LockStepNativeInstallHelper", "networkType = %s", yVarE.f421008d);
            m2.j("Luggage.LockStepNativeInstallHelper", "getStatisticsNetType ret:%d", Integer.valueOf(w4.i(a3.f181960a)));
            if (yVarE == x61.y.None) {
                return -1;
            }
            if (yVarE == x61.y.Mobile_2g) {
                return 2;
            }
            if (yVarE == x61.y.Mobile_3g) {
                return 3;
            }
            if (yVarE == x61.y.Mobile_4g) {
                return 4;
            }
            if (yVarE == x61.y.Mobile_5g) {
                return 5;
            }
            return yVarE == x61.y.Wifi ? 1 : 0;
        } catch (Exception e16) {
            m2.n("Luggage.LockStepNativeInstallHelper", e16, "getStatisticsNetType_", new Object[0]);
            return -1;
        }
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepReportListener
    public void onIdKeyStat(int[] iArr, int[] iArr2, int[] iArr3) {
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < iArr.length; i16++) {
            arrayList.add(new IDKey(iArr[i16], iArr2[i16], iArr3[i16]));
        }
        ((q91.c) ((com.tencent.mm.plugin.appbrand.profile.a) uc.f.d(com.tencent.mm.plugin.appbrand.profile.a.class, true))).getClass();
        com.tencent.mm.plugin.report.service.g0.INSTANCE.j(arrayList, false, false);
    }

    @Override // com.tencent.mm.game.liblockstep.LockStepNative.ILockStepReportListener
    public void onKvStat(int i16, String str) {
        ((q91.d) ((com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true))).b(i16, str);
    }
}
