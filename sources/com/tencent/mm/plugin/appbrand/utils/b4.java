package com.tencent.mm.plugin.appbrand.utils;

import android.net.Uri;
import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.BufferedInputStream;
import java.io.FileNotFoundException;
import java.io.OutputStream;

/* loaded from: classes6.dex */
public abstract class b4 {
    public static String a(k6 k6Var, String str, String str2) {
        Uri uri = Uri.parse(str2);
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(com.tencent.mm.sdk.platformtools.a3.f181960a.getContentResolver().openInputStream(uri));
            try {
                try {
                    String strC = wm5.c.c(uri.getPath());
                    if (TextUtils.isEmpty(strC)) {
                        strC = "";
                    }
                    if (!TextUtils.isEmpty(strC) && !strC.startsWith(".")) {
                        strC = ".".concat(strC);
                    }
                    String strO = new r6(str, "opensdkfile_" + System.currentTimeMillis() + strC).o();
                    r6 r6Var = new r6(strO);
                    w6.v(r6Var.q());
                    try {
                        OutputStream outputStreamI = w6.I(r6Var);
                        rj.f.a(bufferedInputStream, outputStreamI);
                        zc1.e0 e0Var = new zc1.e0();
                        k6Var.Z().createTempFileFrom(new r6(z7.a(strO)), strC, true, e0Var);
                        String str3 = (String) e0Var.f443487a;
                        x8.v1(bufferedInputStream);
                        x8.v1(outputStreamI);
                        return str3;
                    } catch (FileNotFoundException e16) {
                        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenSdkJsApiProcessor", e16, "", new Object[0]);
                        x8.v1(bufferedInputStream);
                        boolean z16 = x8.f182599a;
                        return "";
                    }
                } catch (Exception e17) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenSdkJsApiProcessor", e17, "", new Object[0]);
                    x8.v1(bufferedInputStream);
                    x8.v1(null);
                    return "";
                }
            } catch (Throwable th6) {
                x8.v1(bufferedInputStream);
                x8.v1(null);
                throw th6;
            }
        } catch (Exception e18) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenSdkJsApiProcessor", e18, "", new Object[0]);
            return "";
        }
    }
}
