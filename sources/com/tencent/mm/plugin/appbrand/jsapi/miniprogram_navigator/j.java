package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z9;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j extends l {
    public static final int CTRL_INDEX = 967;
    public static final String NAME = "launchDevMiniProgram";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator.l
    public boolean C(com.tencent.luggage.sdk.jsapi.component.service.x service, JSONObject data, int i16) {
        IPCVoid iPCVoid;
        kotlin.jvm.internal.o.g(service, "service");
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("appId");
        b bVarA = b.a(data.optString("envVersion"), b.RELEASE);
        String strOptString2 = data.optString("downloadURL");
        String strOptString3 = data.optString("checkSumMd5");
        String strOptString4 = data.optString("extoptions");
        if (b.DEVELOP == bVarA) {
            if (!(strOptString3 == null || strOptString3.length() == 0)) {
                JsApiNavigateToDevMiniProgram$DevPkgInfo jsApiNavigateToDevMiniProgram$DevPkgInfo = new JsApiNavigateToDevMiniProgram$DevPkgInfo();
                jsApiNavigateToDevMiniProgram$DevPkgInfo.f77329d = strOptString;
                jsApiNavigateToDevMiniProgram$DevPkgInfo.f77330e = strOptString2;
                jsApiNavigateToDevMiniProgram$DevPkgInfo.f77331f = strOptString3;
                jsApiNavigateToDevMiniProgram$DevPkgInfo.f77332g = strOptString4;
                try {
                    iPCVoid = (IPCVoid) com.tencent.mm.ipcinvoker.extension.l.b(z9.f182649a, jsApiNavigateToDevMiniProgram$DevPkgInfo, q.class);
                } catch (Exception e16) {
                    m2.e("MicroMsg.AppBrand.JsApiLaunchDevMiniProgram", "invoke IPCFlushDevPkg, parcel:" + jsApiNavigateToDevMiniProgram$DevPkgInfo + ", exception:" + e16, null);
                    iPCVoid = null;
                }
                if (!(iPCVoid != null)) {
                    service.a(i16, "fail save packageInfo failed");
                    return false;
                }
            }
        }
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public boolean z() {
        return false;
    }
}
