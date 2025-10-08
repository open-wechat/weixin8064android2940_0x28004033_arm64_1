package com.tencent.mm.plugin.appbrand.menu;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class z0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public static final z0 f81044d = new z0();

    public z0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        String strOptString = g1.a(g1.f80999a).optString("ComplaintDarkIconUrl");
        if (strOptString.length() == 0) {
            strOptString = null;
        }
        m2.j("MicroMsg.AppBrand.TradeGuaranteeMenuSetting", "complaintDarkIconUrl#get, " + strOptString, null);
        return strOptString;
    }
}
