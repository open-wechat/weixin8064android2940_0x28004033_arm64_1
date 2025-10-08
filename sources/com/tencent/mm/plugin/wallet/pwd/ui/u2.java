package com.tencent.mm.plugin.wallet.pwd.ui;

import org.json.JSONObject;

/* loaded from: classes10.dex */
public class u2 {

    /* renamed from: a, reason: collision with root package name */
    public String f169070a;

    /* renamed from: b, reason: collision with root package name */
    public int f169071b;

    /* renamed from: c, reason: collision with root package name */
    public String f169072c;

    /* renamed from: d, reason: collision with root package name */
    public String f169073d;

    /* renamed from: e, reason: collision with root package name */
    public String f169074e;

    public static u2 a(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        u2 u2Var = new u2();
        u2Var.f169070a = jSONObject.optString("button_wording");
        u2Var.f169071b = jSONObject.optInt("jump_type");
        u2Var.f169072c = jSONObject.optString("jump_h5_url");
        u2Var.f169073d = jSONObject.optString("tinyapp_name");
        u2Var.f169074e = jSONObject.optString("tinyapp_path");
        return u2Var;
    }
}
