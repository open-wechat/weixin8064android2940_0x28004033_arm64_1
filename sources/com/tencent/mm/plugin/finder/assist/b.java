package com.tencent.mm.plugin.finder.assist;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b implements j11.p0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f96524d;

    public b() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("isSheetLaunchMode", 1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f96524d = string;
    }

    @Override // j11.p0
    public String a() {
        return this.f96524d;
    }
}
