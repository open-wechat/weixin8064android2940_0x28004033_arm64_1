package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final a1 f80921d = new a1();

    public a1() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strOptString = g1.a(g1.f80999a).optString("ComplaintIconUrl");
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        m2.j("MicroMsg.AppBrand.TradeGuaranteeMenuSetting", "complaintLightIconUrl#get, " + strOptString, null);
        return strOptString;
    }
}
