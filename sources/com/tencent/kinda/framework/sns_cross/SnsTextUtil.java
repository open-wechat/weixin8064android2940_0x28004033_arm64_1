package com.tencent.kinda.framework.sns_cross;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.ui.r1;

/* loaded from: classes10.dex */
class SnsTextUtil {
    public static String getReceiverText(Context context, String str, String str2) {
        String strZ = r1.z(str);
        if (strZ != null && strZ.length() > 10) {
            strZ = strZ.substring(0, 10) + context.getString(R.string.kws);
        }
        if (x8.K0(str2)) {
            return strZ;
        }
        if (x8.K0(strZ)) {
            return str2;
        }
        return strZ + "(" + r1.A(str2) + ")";
    }
}
