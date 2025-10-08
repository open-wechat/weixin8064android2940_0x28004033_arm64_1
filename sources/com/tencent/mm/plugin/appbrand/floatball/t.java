package com.tencent.mm.plugin.appbrand.floatball;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.ipc.AppBrandProcessProxyUI;
import java.util.Map;

/* loaded from: classes8.dex */
public abstract class t {
    public static void a(Context context, int i16, ji1.k0 k0Var) {
        AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest appBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest = new AppBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest();
        appBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest.f73633d = i16;
        o oVar = new o(k0Var);
        Map map = com.tencent.mm.plugin.appbrand.ipc.d.f73986a;
        AppBrandProcessProxyUI.N6(context, AppBrandProcessProxyUI.class, appBrandFloatBallPermissionHelper$CheckFloatBallPermissionRequest, oVar, null);
    }
}
