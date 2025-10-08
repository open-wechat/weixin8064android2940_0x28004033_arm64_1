package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class d1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final d1 f80926d = new d1();

    public d1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strOptString = g1.a(g1.f80999a).optString("FeedbackIconUrl");
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        m2.j("MicroMsg.AppBrand.TradeGuaranteeMenuSetting", "feedbackLightIconUrl#get, " + strOptString, null);
        return strOptString;
    }
}
