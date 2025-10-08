package com.tencent.mm.plugin.appbrand.widget.input;

import com.tenpay.ndk.WxSmCryptoUtil;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public abstract class k4 {

    /* renamed from: a */
    public static final /* synthetic */ int f86266a = 0;

    static {
        m4 m4Var = m4.f86284a;
    }

    public static final void a(ge1.i iVar, ge1.i newParams) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(newParams, "newParams");
        String str = newParams.N;
        if (str != null) {
            iVar.N = str;
        }
        String str2 = newParams.O;
        if (str2 != null) {
            iVar.O = str2;
        }
    }

    public static final String b(u4 u4Var, com.tencent.mm.plugin.appbrand.jsapi.l lVar, ge1.i iVar) {
        String strA;
        String strA2;
        if (u4Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.EncryptInputLogic", "encrypt, encryptException is null", null);
            throw new j4("env error");
        }
        if (lVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.EncryptInputLogic", "encrypt, env is null", null);
            throw new j4("env error");
        }
        if (iVar == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.EncryptInputLogic", "encrypt, params is null", null);
            throw new j4("env error");
        }
        String str = iVar.N;
        if (str == null) {
            throw new j4("need certPath");
        }
        e4 e4Var = (e4) u4Var;
        synchronized (e4Var) {
            if (kotlin.jvm.internal.o.b(str, e4Var.f86173b)) {
                strA = e4Var.f86174c;
                if (strA == null) {
                    StringBuilder sb6 = new StringBuilder("MicroMsg.AppBrand.BaseInputEncryptExtension#");
                    Integer num = e4Var.f86172a;
                    sb6.append(num != null ? num.intValue() : e4Var.hashCode());
                    com.tencent.mm.sdk.platformtools.m2.e(sb6.toString(), "readCertPem, cachedCertPem is null", null);
                    throw new j4("certPath is illegal");
                }
            } else {
                try {
                    strA = m4.f86284a.a(lVar, str);
                    e4Var.f86174c = strA;
                    e4Var.f86173b = str;
                } catch (n4 e16) {
                    throw new j4(e16.getMessage());
                }
            }
            String inputType = u4Var.getInputType();
            Map map = q1.f86370d;
            if ("encrypt-bankcard".equalsIgnoreCase(inputType)) {
                String strA3 = u4Var.a();
                strA2 = strA3 != null ? wk5.i0.r(strA3, " ", "", false) : null;
            } else {
                strA2 = u4Var.a();
            }
            String str2 = iVar.O;
            if (str2 == null) {
                str2 = "";
            }
            if (strA2 == null || strA2.length() == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.EncryptInputLogic", "encrypt, inputValue is empty, not need", null);
                return null;
            }
            String strEncryptGenericDataWithCert = WxSmCryptoUtil.getInstance().encryptGenericDataWithCert(strA, strA2, str2);
            if (!(strEncryptGenericDataWithCert == null || strEncryptGenericDataWithCert.length() == 0)) {
                return strEncryptGenericDataWithCert;
            }
            throw new j4("sdk error:" + WxSmCryptoUtil.getInstance().getLastError());
        }
    }

    public static final void c(JSONObject data, ge1.i params) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(params, "params");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("encrypt");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.EncryptInputLogic", "prepareInvokeParams, encryptJsonObj is null", null);
            return;
        }
        if (jSONObjectOptJSONObject.has("certPath") && !jSONObjectOptJSONObject.isNull("certPath")) {
            params.N = jSONObjectOptJSONObject.optString("certPath");
        }
        if (!jSONObjectOptJSONObject.has("extra") || jSONObjectOptJSONObject.isNull("extra")) {
            return;
        }
        params.O = jSONObjectOptJSONObject.optString("extra");
    }

    public static final void d(JSONObject data, ge1.i params) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(params, "params");
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("encrypt");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.EncryptInputLogic", "prepareSameLayerInvokeParams, encryptJsonObj is null", null);
            return;
        }
        if (jSONObjectOptJSONObject.has("cert-path") && !jSONObjectOptJSONObject.isNull("cert-path")) {
            params.N = jSONObjectOptJSONObject.optString("cert-path");
        }
        if (!jSONObjectOptJSONObject.has("extra") || jSONObjectOptJSONObject.isNull("extra")) {
            return;
        }
        params.O = jSONObjectOptJSONObject.optString("extra");
    }
}
