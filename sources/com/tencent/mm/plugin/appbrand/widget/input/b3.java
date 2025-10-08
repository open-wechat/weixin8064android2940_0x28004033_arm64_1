package com.tencent.mm.plugin.appbrand.widget.input;

import com.tenpay.miniapp.MiniAppSecureEditText;
import java.util.List;

/* loaded from: classes10.dex */
public abstract class b3 {
    public static final String a(a3 a3Var, com.tencent.mm.plugin.appbrand.page.p5 p5Var, ge1.i iVar) {
        String strA;
        String strB;
        if (a3Var == null || p5Var == null || iVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.AppBrandSecureInputWidget", "getEncryptedData, this: " + a3Var + ", env: " + p5Var + ", inputParams: " + iVar, null);
            throw new IllegalStateException("env error");
        }
        String str = iVar.H;
        if (str == null) {
            throw new IllegalStateException("need certPath");
        }
        Long l16 = iVar.K;
        if (l16 == null) {
            throw new IllegalStateException("need timeStamp");
        }
        long jLongValue = l16.longValue();
        Long l17 = iVar.L;
        if (l17 == null) {
            throw new IllegalStateException("need nonce");
        }
        long jLongValue2 = l17.longValue();
        String str2 = iVar.f237728J;
        List safePasswordCompatList = iVar.M;
        kotlin.jvm.internal.o.f(safePasswordCompatList, "safePasswordCompatList");
        if (str2 == null && safePasswordCompatList.isEmpty()) {
            throw new IllegalStateException("need salt or customHash");
        }
        String strA2 = z5.a();
        if (strA2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(a3Var.getMyTag$luggage_wxa_app_input_ext_release(), "getEncryptedData, rootPath is null", null);
            throw new IllegalStateException("env error");
        }
        if (kotlin.jvm.internal.o.b(str, a3Var.f86021x)) {
            strA = a3Var.f86022y;
            if (strA == null) {
                com.tencent.mm.sdk.platformtools.m2.e(a3Var.getMyTag$luggage_wxa_app_input_ext_release(), "readCertPem, cachedCertPem is null", null);
                throw new IllegalStateException("certPath is illegal");
            }
        } else {
            try {
                strA = m4.f86284a.a(p5Var, str);
                a3Var.f86022y = strA;
                a3Var.f86021x = str;
            } catch (n4 e16) {
                throw new IllegalStateException(e16.getMessage());
            }
        }
        vn.w0.g(true);
        if (!a3Var.getSecureInputWidgetLogic$luggage_wxa_app_input_ext_release().setCertContext(strA, strA2, vn.w0.g(true))) {
            com.tencent.mm.sdk.platformtools.m2.e(a3Var.getMyTag$luggage_wxa_app_input_ext_release(), "getEncryptedData, setCertContext fail", null);
            throw new IllegalStateException("sdk error:" + a3Var.getSecureInputWidgetLogic$luggage_wxa_app_input_ext_release().getLastError());
        }
        if (safePasswordCompatList.isEmpty()) {
            MiniAppSecureEditText secureInputWidgetLogic$luggage_wxa_app_input_ext_release = a3Var.getSecureInputWidgetLogic$luggage_wxa_app_input_ext_release();
            secureInputWidgetLogic$luggage_wxa_app_input_ext_release.setSalt(str2);
            secureInputWidgetLogic$luggage_wxa_app_input_ext_release.setTimeStamp(jLongValue);
            secureInputWidgetLogic$luggage_wxa_app_input_ext_release.setNonce(jLongValue2);
            strB = secureInputWidgetLogic$luggage_wxa_app_input_ext_release.getEncryptedData();
        } else {
            strB = g6.f86211a.b(a3Var.getSecureInputWidgetLogic$luggage_wxa_app_input_ext_release(), safePasswordCompatList, jLongValue, jLongValue2);
        }
        a3Var.getMyTag$luggage_wxa_app_input_ext_release();
        if (strB != null) {
            return strB;
        }
        throw new IllegalStateException("sdk error:" + a3Var.getSecureInputWidgetLogic$luggage_wxa_app_input_ext_release().getLastError());
    }
}
