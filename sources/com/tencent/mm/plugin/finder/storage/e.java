package com.tencent.mm.plugin.finder.storage;

import com.tencent.youtu.sdkkitframework.common.StateEvent;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f119559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f119560e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Throwable f119561f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(JSONObject jSONObject, String str, Throwable th6) {
        super(0);
        this.f119559d = jSONObject;
        this.f119560e = str;
        this.f119561f = th6;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = this.f119559d;
        jSONObject.put("result", -2);
        jSONObject.put("cacheDbPath", this.f119560e);
        jSONObject.put(StateEvent.Name.MESSAGE, this.f119561f.getMessage());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return wk5.i0.r(string, ",", ";", false);
    }
}
