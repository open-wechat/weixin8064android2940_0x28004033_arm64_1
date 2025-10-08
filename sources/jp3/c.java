package jp3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.Map;
import r53.b4;
import rg0.j1;

/* loaded from: classes9.dex */
public class c implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        if (map != null) {
            String str2 = (String) map.get(".sysmsg.security");
            if (x8.K0(str2)) {
                return;
            }
            try {
                int iO = x8.O(str2, 0);
                j1.u().d().x(y2.USERINFO_DEVICE_PROTECT_SECURITY_STATUS_INT_SYNC, Integer.valueOf(iO));
                if (iO != 0) {
                    ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, true);
                } else {
                    ((w20.e) ((x20.i) bv4.n0.c(x20.i.class))).getClass();
                    ke0.a.g().q(y2.NEW_BANDAGE_DATASOURCE_DEVICE_PROTECT_STRING_SYNC, false);
                }
            } catch (Exception e16) {
                m2.n("DeviceProtectRedSpotListener", e16, "device protect security value is not number!", new Object[0]);
            }
        }
    }
}
