package com.tencent.mm.plugin.appbrand;

import android.content.Intent;
import android.os.Build;
import android.text.TextUtils;
import java.security.NoSuchAlgorithmException;

@cv4.b
/* loaded from: classes8.dex */
public class g9 extends bv4.w implements xt0.e {
    public Intent aa(String str, int i16, String str2, String str3, String[] strArr, String str4, int i17, int i18) throws NoSuchAlgorithmException {
        boolean z16 = Build.VERSION.SDK_INT >= 26;
        String strGa = ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).ga(str2, z16);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strGa)) {
            return null;
        }
        if (!TextUtils.isEmpty(str3)) {
            str2 = str3;
        }
        StringBuilder sb6 = new StringBuilder();
        for (String str5 : strArr) {
            sb6.append(str5);
        }
        String strG = rj.k.g(("" + str2 + sb6.toString()).getBytes());
        Intent intent = new Intent("com.tencent.mm.action.WX_SHORTCUT");
        intent.putExtra("type", i18);
        intent.putExtra(gl.d4.COL_ID, strGa);
        intent.putExtra("ext_info", ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).ga(str4, z16));
        intent.putExtra("token", ((l90.e) ((m90.h) bv4.n0.c(m90.h.class))).aa(str4, "" + i17));
        intent.putExtra("digest", strG);
        intent.putExtra("ext_info_1", i16);
        intent.setPackage(str);
        intent.addFlags(67108864);
        return intent;
    }
}
