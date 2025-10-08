package jp3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import r53.b4;

/* loaded from: classes.dex */
public class t0 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        if (map != null) {
            String str2 = (String) map.get(".sysmsg.UseSm4GcmConfig.switch");
            m2.j("UseSm4GcmConfig", "sm4gcm values:%s", str2);
            int iO = x8.O(str2, 0);
            r4.G().putBoolean("SM4GCM_SWITCH", iO == 1);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(1934L, iO == 1 ? 6L : 7L, 1L, false);
        }
    }
}
