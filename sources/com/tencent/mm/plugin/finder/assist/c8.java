package com.tencent.mm.plugin.finder.assist;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c8 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ JSONObject f96595d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c8(JSONObject jSONObject) {
        super(0);
        this.f96595d = jSONObject;
    }

    @Override // di5.a
    public Object invoke() {
        String string = this.f96595d.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
