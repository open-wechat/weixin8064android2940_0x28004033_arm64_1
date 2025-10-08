package mf;

import com.tencent.mm.plugin.appbrand.widget.input.g6;
import com.tencent.mm.plugin.appbrand.widget.input.m4;
import com.tencent.mm.plugin.appbrand.widget.input.n4;
import com.tencent.mm.plugin.appbrand.widget.input.z5;
import com.tencent.mm.sdk.platformtools.m2;
import com.tenpay.miniapp.MiniAppSecureEditText;
import java.util.List;
import vn.w0;

/* loaded from: classes10.dex */
public abstract class j0 {
    public static final String a(f fVar, com.tencent.mm.plugin.appbrand.jsapi.t tVar, ge1.i iVar) {
        String strA;
        String strB;
        if (fVar == null || tVar == null || iVar == null) {
            m2.e("MicroMsg.DelegateEditText", "getEncryptedData, this: " + fVar + ", env: " + tVar + ", inputParams: " + iVar, null);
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
            m2.e("MicroMsg.DelegateEditText", "getEncryptedData, rootPath is null", null);
            throw new IllegalStateException("env error");
        }
        if (kotlin.jvm.internal.o.b(str, fVar.f304659y)) {
            strA = fVar.f304660z;
            if (strA == null) {
                m2.e("MicroMsg.DelegateEditText", "readCertPem, cachedCertPem is null", null);
                throw new IllegalStateException("certPath is illegal");
            }
        } else {
            try {
                strA = m4.f86284a.a(tVar, str);
                fVar.f304660z = strA;
                fVar.f304659y = str;
            } catch (n4 e16) {
                throw new IllegalStateException(e16.getMessage());
            }
        }
        w0.g(true);
        if (!fVar.getSecureInputWidgetLogic$luggage_xweb_ext_release().setCertContext(strA, strA2, w0.g(true))) {
            m2.e("MicroMsg.DelegateEditText", "getEncryptedData, setCertContext fail", null);
            throw new IllegalStateException("sdk error:" + fVar.getSecureInputWidgetLogic$luggage_xweb_ext_release().getLastError());
        }
        if (safePasswordCompatList.isEmpty()) {
            MiniAppSecureEditText secureInputWidgetLogic$luggage_xweb_ext_release = fVar.getSecureInputWidgetLogic$luggage_xweb_ext_release();
            secureInputWidgetLogic$luggage_xweb_ext_release.setSalt(str2);
            secureInputWidgetLogic$luggage_xweb_ext_release.setTimeStamp(jLongValue);
            secureInputWidgetLogic$luggage_xweb_ext_release.setNonce(jLongValue2);
            strB = secureInputWidgetLogic$luggage_xweb_ext_release.getEncryptedData();
        } else {
            strB = g6.f86211a.b(fVar.getSecureInputWidgetLogic$luggage_xweb_ext_release(), safePasswordCompatList, jLongValue, jLongValue2);
        }
        if (strB != null) {
            return strB;
        }
        throw new IllegalStateException("sdk error:" + fVar.getSecureInputWidgetLogic$luggage_xweb_ext_release().getLastError());
    }
}
