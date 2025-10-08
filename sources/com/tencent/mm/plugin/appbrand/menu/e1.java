package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class e1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final e1 f80987d = new e1();

    public e1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        JSONObject jSONObjectOptJSONObject = g1.a(g1.f80999a).optJSONObject("FeedbackWording");
        m2.j("MicroMsg.AppBrand.TradeGuaranteeMenuSetting", "feedbackWordingPack#get, " + jSONObjectOptJSONObject, null);
        return jSONObjectOptJSONObject;
    }
}
