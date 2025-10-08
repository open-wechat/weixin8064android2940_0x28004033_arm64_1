package com.tencent.mm.plugin.backup.roambackup;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class c1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o1 f87155d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f87156e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(o1 o1Var, String str) {
        super(0);
        this.f87155d = o1Var;
        this.f87156e = str;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("result", 2);
        jSONObject.put("sessionId", this.f87156e);
        jSONObject.put("packageId", -1);
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f87155d.ga("roamLiteNewBackupResult", string);
        return oh5.f0.f319900a;
    }
}
