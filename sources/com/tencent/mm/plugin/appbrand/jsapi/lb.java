package com.tencent.mm.plugin.appbrand.jsapi;

import org.json.JSONObject;

/* loaded from: classes.dex */
public final class lb extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final lb f76601d = new lb();

    public lb() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        JSONObject it = (JSONObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        com.tencent.mm.plugin.report.service.c1.e(it.getInt("businesstype"), it.getInt("datatype"));
        return oh5.f0.f319900a;
    }
}
