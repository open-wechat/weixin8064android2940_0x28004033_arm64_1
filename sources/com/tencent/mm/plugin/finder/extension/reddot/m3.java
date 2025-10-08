package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class m3 {
    public m3(kotlin.jvm.internal.i iVar) {
    }

    public static final List a(m3 m3Var, String str, JSONObject jSONObject) {
        LinkedList linkedList;
        m3Var.getClass();
        if (jSONObject == null) {
            return null;
        }
        try {
            try {
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
                if (jSONObjectOptJSONObject != null) {
                    linkedList = new LinkedList();
                    try {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("busi_type");
                        int length = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.length() : 0;
                        for (int i16 = 0; i16 < length; i16++) {
                            Object obj = jSONArrayOptJSONArray != null ? jSONArrayOptJSONArray.get(i16) : null;
                            Integer num = obj instanceof Integer ? (Integer) obj : null;
                            int iIntValue = num != null ? num.intValue() : 0;
                            if (iIntValue > 0) {
                                linkedList.add(Integer.valueOf(iIntValue));
                            }
                        }
                    } catch (Throwable unused) {
                    }
                } else {
                    linkedList = null;
                }
                com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "get " + str + " businessType list=" + linkedList + '!', null);
                return linkedList;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqControlHandler", "getBusinessTypeList " + e16.getMessage(), null);
                return null;
            }
        } catch (Throwable unused2) {
            return null;
        }
    }

    public static JSONObject f(m3 m3Var, iw1.c0 c0Var, String str, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            str = "";
        }
        m3Var.getClass();
        try {
            String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(c0Var, str, true);
            kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
            com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotFreqControlHandler", "getServerConfig " + c0Var + ':' + strFa, null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strFa)) {
                return null;
            }
            return new JSONObject(strFa);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("Finder.RedDotFreqControlHandler", e16.getMessage(), null);
            return null;
        }
    }

    public final String b(String path, int i16) {
        kotlin.jvm.internal.o.g(path, "path");
        return path + '_' + i16;
    }

    public final String c(String path, ra raVar) {
        kotlin.jvm.internal.o.g(path, "path");
        if (!r4.L.contains(path)) {
            return path;
        }
        if (raVar == null) {
            return "";
        }
        int iW0 = raVar.W0(path);
        return iW0 != 0 ? b(path, iW0) : path;
    }

    public final HashMap d() {
        return (HashMap) r4.K.getValue();
    }

    public final List e() {
        return (List) ((oh5.n) r4.I).getValue();
    }
}
