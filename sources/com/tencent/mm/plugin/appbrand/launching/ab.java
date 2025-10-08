package com.tencent.mm.plugin.appbrand.launching;

import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class ab {
    public ab(kotlin.jvm.internal.i iVar) {
    }

    public final bb a(String jsonString) {
        kotlin.jvm.internal.o.g(jsonString, "jsonString");
        try {
            Object objOpt = new JSONObject(jsonString).opt("auth_item_list");
            if (objOpt != null && !kotlin.jvm.internal.o.b(JSONObject.NULL, objOpt) && (objOpt instanceof JSONArray) && ((JSONArray) objOpt).length() > 0) {
                za zaVar = za.f80581d;
                LinkedList linkedList = new LinkedList();
                je.e.b((JSONArray) objOpt, new je.d(zaVar, linkedList));
                return new bb(linkedList);
            }
            return null;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrand.PrefetchGetUserPrivacyAuthInfoResponse", "parse json get exception:" + e16, null);
        }
        return null;
    }
}
