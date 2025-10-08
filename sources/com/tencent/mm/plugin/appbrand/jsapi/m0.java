package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes6.dex */
public abstract class m0 {

    /* renamed from: a */
    public final com.tencent.mm.plugin.appbrand.t8 f76760a;

    /* renamed from: b */
    public final JSONObject f76761b;

    /* renamed from: c */
    public final int f76762c;

    /* renamed from: d */
    public final j0 f76763d;

    public m0(j0 j0Var, com.tencent.mm.plugin.appbrand.t8 t8Var, com.tencent.mm.plugin.appbrand.page.p5 p5Var, JSONObject jSONObject, int i16) {
        if (j0Var == null || t8Var == null || jSONObject == null) {
            throw new IllegalArgumentException("JsApiAsyncRequest");
        }
        this.f76763d = j0Var;
        this.f76760a = t8Var;
        this.f76762c = i16;
        this.f76761b = jSONObject;
    }
}
