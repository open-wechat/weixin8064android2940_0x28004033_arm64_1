package com.tencent.mm.plugin.finder.storage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f118931d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f118932e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(JSONObject jSONObject, String str) {
        super(0);
        this.f118931d = jSONObject;
        this.f118932e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = this.f118931d;
        jSONObject.put("result", 1);
        jSONObject.put("cacheDbPath", this.f118932e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }
}
