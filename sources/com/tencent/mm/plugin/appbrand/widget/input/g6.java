package com.tencent.mm.plugin.appbrand.widget.input;

import android.text.TextUtils;
import com.google.android.gms.measurement.AppMeasurement;
import com.tenpay.miniapp.MiniAppSecureEditText;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public final class g6 {

    /* renamed from: a */
    public static final g6 f86211a = new g6();

    static {
        m4 m4Var = m4.f86284a;
    }

    public static final void c(JSONObject data, ge1.i params) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(params, "params");
        if (params instanceof ge1.f) {
            if (data.has("viewId")) {
                ((ge1.f) params).X = Integer.valueOf(data.optInt("viewId"));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.SecureInputLogic", "prepareInvokeParams, viewId is null", null);
            }
        }
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("safePassword");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SecureInputLogic", "prepareInvokeParams, safePasswordJsonObj is null", null);
            return;
        }
        if (jSONObjectOptJSONObject.has("certPath") && !jSONObjectOptJSONObject.isNull("certPath")) {
            params.H = jSONObjectOptJSONObject.optString("certPath");
        }
        if (jSONObjectOptJSONObject.has("passwordLength") && !jSONObjectOptJSONObject.isNull("passwordLength")) {
            params.I = Integer.valueOf(jSONObjectOptJSONObject.optInt("passwordLength"));
        }
        if (jSONObjectOptJSONObject.has("salt") && !jSONObjectOptJSONObject.isNull("salt")) {
            params.f237728J = jSONObjectOptJSONObject.optString("salt");
        }
        if (jSONObjectOptJSONObject.has(AppMeasurement.Param.TIMESTAMP) && !jSONObjectOptJSONObject.isNull(AppMeasurement.Param.TIMESTAMP)) {
            params.K = Long.valueOf(jSONObjectOptJSONObject.optLong(AppMeasurement.Param.TIMESTAMP));
        }
        if (jSONObjectOptJSONObject.has("nonce") && !jSONObjectOptJSONObject.isNull("nonce")) {
            params.L = Long.valueOf(jSONObjectOptJSONObject.optLong("nonce"));
        }
        if (!jSONObjectOptJSONObject.has("customHash") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("customHash")) == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i16 = 0; i16 < length; i16++) {
            String strOptString = jSONArrayOptJSONArray.optString(i16);
            if (!TextUtils.isEmpty(strOptString)) {
                kotlin.jvm.internal.o.d(strOptString);
                arrayList.add(strOptString);
            }
        }
        params.M = arrayList;
    }

    public static final void d(JSONObject data, ge1.i params) {
        JSONArray jSONArrayOptJSONArray;
        int length;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(params, "params");
        if (params instanceof ge1.f) {
            if (data.has("view-id")) {
                ((ge1.f) params).X = Integer.valueOf(data.optInt("view-id"));
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.SecureInputLogic", "prepareInvokeSameLayerParams, viewId is null", null);
            }
        }
        JSONObject jSONObjectOptJSONObject = data.optJSONObject("safe-password");
        if (jSONObjectOptJSONObject == null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.SecureInputLogic", "prepareInvokeSameLayerParams, safePasswordJsonObj is null", null);
            return;
        }
        if (jSONObjectOptJSONObject.has("cert-path") && !jSONObjectOptJSONObject.isNull("cert-path")) {
            params.H = jSONObjectOptJSONObject.optString("cert-path");
        }
        if (jSONObjectOptJSONObject.has("password-length") && !jSONObjectOptJSONObject.isNull("password-length")) {
            params.I = Integer.valueOf(jSONObjectOptJSONObject.optInt("password-length"));
        }
        if (jSONObjectOptJSONObject.has("salt") && !jSONObjectOptJSONObject.isNull("salt")) {
            params.f237728J = jSONObjectOptJSONObject.optString("salt");
        }
        if (jSONObjectOptJSONObject.has(AppMeasurement.Param.TIMESTAMP) && !jSONObjectOptJSONObject.isNull(AppMeasurement.Param.TIMESTAMP)) {
            params.K = Long.valueOf(jSONObjectOptJSONObject.optLong(AppMeasurement.Param.TIMESTAMP));
        }
        if (jSONObjectOptJSONObject.has("nonce") && !jSONObjectOptJSONObject.isNull("nonce")) {
            params.L = Long.valueOf(jSONObjectOptJSONObject.optLong("nonce"));
        }
        if (!jSONObjectOptJSONObject.has("custom-hash") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("custom-hash")) == null || (length = jSONArrayOptJSONArray.length()) <= 0) {
            return;
        }
        ArrayList arrayList = new ArrayList(length);
        for (int i16 = 0; i16 < length; i16++) {
            String strOptString = jSONArrayOptJSONArray.optString(i16);
            if (!TextUtils.isEmpty(strOptString)) {
                kotlin.jvm.internal.o.d(strOptString);
                arrayList.add(strOptString);
            }
        }
        params.M = arrayList;
    }

    public final void a(ge1.i iVar, ge1.i newParams) {
        kotlin.jvm.internal.o.g(iVar, "<this>");
        kotlin.jvm.internal.o.g(newParams, "newParams");
        Integer num = newParams.I;
        if (num != null) {
            iVar.I = num;
        }
        String str = newParams.f237728J;
        if (str != null) {
            iVar.f237728J = str;
        }
        Long l16 = newParams.K;
        if (l16 != null) {
            iVar.K = l16;
        }
        Long l17 = newParams.L;
        if (l17 != null) {
            iVar.L = l17;
        }
        List safePasswordCompatList = newParams.M;
        kotlin.jvm.internal.o.f(safePasswordCompatList, "safePasswordCompatList");
        if (!safePasswordCompatList.isEmpty()) {
            iVar.M = newParams.M;
        }
    }

    public final String b(MiniAppSecureEditText secureInput, List rawSafePasswordCompatList, long j16, long j17) {
        Iterable iterable;
        kotlin.jvm.internal.o.g(secureInput, "secureInput");
        kotlin.jvm.internal.o.g(rawSafePasswordCompatList, "rawSafePasswordCompatList");
        secureInput.beginCustomHash();
        if (rawSafePasswordCompatList.isEmpty()) {
            iterable = ph5.p0.f327427d;
        } else {
            int size = rawSafePasswordCompatList.size();
            ArrayList arrayList = new ArrayList(size);
            int i16 = 0;
            while (i16 < size) {
                String str = (String) rawSafePasswordCompatList.get(i16);
                if (kotlin.jvm.internal.o.b("sm3", str)) {
                    arrayList.add(a6.f86024d);
                } else if (kotlin.jvm.internal.o.b("sha256", str)) {
                    arrayList.add(b6.f86111d);
                } else if (kotlin.jvm.internal.o.b("sha1", str)) {
                    arrayList.add(c6.f86131d);
                } else if (kotlin.jvm.internal.o.b("md5", str)) {
                    arrayList.add(d6.f86158d);
                } else if (kotlin.jvm.internal.o.b("addSaltBefore", str)) {
                    i16++;
                    arrayList.add(new e6((String) rawSafePasswordCompatList.get(i16)));
                } else if (kotlin.jvm.internal.o.b("addSaltAfter", str)) {
                    i16++;
                    arrayList.add(new f6((String) rawSafePasswordCompatList.get(i16)));
                }
                i16++;
            }
            iterable = arrayList;
        }
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            ((di5.l) it.next()).invoke(secureInput);
        }
        return secureInput.endCustomHashAndEncrypt(j16, j17);
    }
}
