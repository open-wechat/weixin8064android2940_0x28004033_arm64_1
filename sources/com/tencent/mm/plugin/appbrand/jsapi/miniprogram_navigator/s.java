package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class s extends a {
    public static final int CTRL_INDEX = 251;
    public static final String NAME = "navigateToMiniProgram";

    public void D(com.tencent.mm.plugin.appbrand.config.k kVar, JSONObject jSONObject) {
    }

    public g E(com.tencent.mm.plugin.appbrand.y yVar, JSONObject jSONObject, int i16) {
        return new u(this, yVar, i16);
    }

    public void F(final AppBrandRuntime appBrandRuntime, int i16, String str, final v vVar) {
        final AppBrandInitConfig appBrandInitConfigClone = appBrandRuntime.a0().clone();
        appBrandInitConfigClone.f72851g = i16;
        appBrandInitConfigClone.f72853i = str;
        appBrandRuntime.g1(new Runnable() { // from class: com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s$$b
            @Override // java.lang.Runnable
            public final void run() {
                vVar.getClass();
                appBrandRuntime.X0(appBrandInitConfigClone, k91.b.f287807n.h());
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0386  */
    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    /* renamed from: G, reason: merged with bridge method [inline-methods] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void A(final com.tencent.mm.plugin.appbrand.y r42, org.json.JSONObject r43, int r44) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1069
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.s.A(com.tencent.mm.plugin.appbrand.y, org.json.JSONObject, int):void");
    }

    public boolean H(AppBrandRuntime appBrandRuntime, JSONObject jSONObject) {
        return true;
    }

    public final double I(double d16) {
        if (d16 == -2.0d) {
            return d16;
        }
        if (d16 < 0.0d) {
            d16 = 0.0d;
        }
        return zc1.z.f() * d16;
    }
}
