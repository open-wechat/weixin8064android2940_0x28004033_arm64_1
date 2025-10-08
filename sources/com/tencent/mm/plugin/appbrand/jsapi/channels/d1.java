package com.tencent.mm.plugin.appbrand.jsapi.channels;

import org.json.JSONObject;
import pp2.m4;

/* loaded from: classes8.dex */
public final class d1 implements m4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e1 f75704a;

    public d1(e1 e1Var) {
        this.f75704a = e1Var;
    }

    @Override // pp2.m4
    public void a(Object obj) {
        JSONObject jSONObject = (JSONObject) obj;
        a1 a1Var = OpenFinderFeedResult.CREATOR;
        kotlin.jvm.internal.o.d(jSONObject);
        a1Var.getClass();
        this.f75704a.finishProcess(new OpenFinderFeedResult(l1.f75720g, 0, jSONObject));
    }
}
