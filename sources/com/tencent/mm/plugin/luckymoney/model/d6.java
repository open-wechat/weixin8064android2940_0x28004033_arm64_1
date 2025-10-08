package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.em3;

/* loaded from: classes10.dex */
public class d6 {

    /* renamed from: a, reason: collision with root package name */
    public b6 f136572a;

    /* renamed from: b, reason: collision with root package name */
    public em3 f136573b;

    /* renamed from: c, reason: collision with root package name */
    public ArrayList f136574c;

    public static d6 a(String str) {
        if (x8.K0(str)) {
            return null;
        }
        try {
            d6 d6Var = new d6();
            JSONObject jSONObject = new JSONObject(str);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("operation");
            if (jSONObjectOptJSONObject != null) {
                d6Var.f136572a = t4.h(jSONObjectOptJSONObject);
            }
            d6Var.f136573b = t4.b(jSONObject.optJSONObject(oa.b.SOURCE));
            d6Var.f136574c = t4.i(jSONObject.optJSONArray("upright_corner_list"));
            return d6Var;
        } catch (JSONException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ShowSourceOpen", e16, "", new Object[0]);
            return null;
        }
    }
}
