package com.tencent.mm.plugin.finder.storage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class b extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f119373d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f119374e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(JSONObject jSONObject, String str) {
        super(0);
        this.f119373d = jSONObject;
        this.f119374e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = this.f119373d;
        jSONObject.put("result", 2);
        jSONObject.put("cacheDbPath", this.f119374e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }
}
