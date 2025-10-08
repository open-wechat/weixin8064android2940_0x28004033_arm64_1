package h21;

import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public abstract class n4 {
    public static boolean a(b5 b5Var) {
        if (x8.K0(b5Var.field_appId)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrSyncUtils", "invalid appID in contact(%s)", b5Var.field_username);
            return true;
        }
        if (b5Var.F0() == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrSyncUtils", "NULL versionInfo(%s) in contact(%s)", b5Var.field_versionInfo, b5Var.field_username);
            return true;
        }
        if (b5Var.D0() == null || TextUtils.isEmpty(b5Var.D0().f258290c)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrSyncUtils", "invalid appInfo(%s) in contact(%s)", b5Var.field_appInfo, b5Var.field_username);
            return true;
        }
        if (b5Var.F0().f73025f != 0 || b5Var.F0().f73023d > 0) {
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WxaAttrSyncUtils", "invalid versionInfo(%s) in contact(%s)", b5Var.field_versionInfo, b5Var.field_username);
        return true;
    }

    public static boolean b(b5 b5Var) {
        try {
            long jA = q11.l.f332191a.a(b5Var.field_username);
            if (jA <= 0 || jA < b5Var.field_syncTimeSecond) {
                return false;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WxaAttrSyncUtils", "isContactMarkedAsInvalid (%s) returns true, treated as invalid until %d, attrs lastSyncTimestamp %d", b5Var.field_username, Long.valueOf(jA), Long.valueOf(b5Var.field_syncTimeSecond));
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WxaAttrSyncUtils", e16, "caught crash", new Object[0]);
            return false;
        }
    }
}
