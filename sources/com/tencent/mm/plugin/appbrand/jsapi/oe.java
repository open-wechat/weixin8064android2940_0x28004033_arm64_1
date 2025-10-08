package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class oe {

    /* renamed from: a */
    public final com.tencent.mm.plugin.appbrand.jsruntime.c0 f77594a;

    /* renamed from: b */
    public final l f77595b;

    /* renamed from: c */
    public final JSONObject f77596c;

    /* renamed from: d */
    public final JSONObject f77597d;

    /* renamed from: e */
    public final int f77598e;

    public oe(com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var, l invokeEnv, JSONObject data, JSONObject jSONObject, int i16) {
        kotlin.jvm.internal.o.g(invokeEnv, "invokeEnv");
        kotlin.jvm.internal.o.g(data, "data");
        this.f77594a = c0Var;
        this.f77595b = invokeEnv;
        this.f77596c = data;
        this.f77597d = jSONObject;
        this.f77598e = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oe)) {
            return false;
        }
        oe oeVar = (oe) obj;
        return kotlin.jvm.internal.o.b(this.f77594a, oeVar.f77594a) && kotlin.jvm.internal.o.b(this.f77595b, oeVar.f77595b) && kotlin.jvm.internal.o.b(this.f77596c, oeVar.f77596c) && kotlin.jvm.internal.o.b(this.f77597d, oeVar.f77597d) && this.f77598e == oeVar.f77598e;
    }

    public int hashCode() {
        com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var = this.f77594a;
        int iHashCode = (((((c0Var == null ? 0 : c0Var.hashCode()) * 31) + this.f77595b.hashCode()) * 31) + this.f77596c.hashCode()) * 31;
        JSONObject jSONObject = this.f77597d;
        return ((iHashCode + (jSONObject != null ? jSONObject.hashCode() : 0)) * 31) + Integer.hashCode(this.f77598e);
    }

    public String toString() {
        return "JsInvokeContext(jsRuntime=" + this.f77594a + ", invokeEnv=" + this.f77595b + ", data=" + this.f77596c + ", privateData=" + this.f77597d + ", callbackId=" + this.f77598e + ')';
    }
}
