package com.tencent.mm.plugin.appbrand.jsapi.miniprogram_navigator;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.launching.a5;
import com.tencent.mm.plugin.appbrand.task.s0;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
final class q implements com.tencent.mm.ipcinvoker.k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        JsApiNavigateToDevMiniProgram$DevPkgInfo jsApiNavigateToDevMiniProgram$DevPkgInfo = (JsApiNavigateToDevMiniProgram$DevPkgInfo) obj;
        ((a5) h9.Ma(a5.class)).G0(jsApiNavigateToDevMiniProgram$DevPkgInfo.f77329d, 1, jsApiNavigateToDevMiniProgram$DevPkgInfo.f77332g);
        if (h9.ga().k(jsApiNavigateToDevMiniProgram$DevPkgInfo.f77329d, 1, jsApiNavigateToDevMiniProgram$DevPkgInfo.f77330e, jsApiNavigateToDevMiniProgram$DevPkgInfo.f77331f, 0L, 7200 + x8.i1())) {
            s0.B().t(jsApiNavigateToDevMiniProgram$DevPkgInfo.f77329d, 1, true);
        }
        return IPCVoid.f64407d;
    }
}
