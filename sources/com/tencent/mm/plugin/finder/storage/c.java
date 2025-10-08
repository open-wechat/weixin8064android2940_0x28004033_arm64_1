package com.tencent.mm.plugin.finder.storage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f119424d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f119425e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(JSONObject jSONObject, String str) {
        super(0);
        this.f119424d = jSONObject;
        this.f119425e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = this.f119424d;
        jSONObject.put("result", 3);
        jSONObject.put("cacheDbPath", this.f119425e);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }
}
