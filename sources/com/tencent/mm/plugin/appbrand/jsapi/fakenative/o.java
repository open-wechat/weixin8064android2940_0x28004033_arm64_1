package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.plugin.appbrand.app.h9;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001a\u00020\u00052\b\u0010\u0001\u001a\u0004\u0018\u00010\u00002\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002H\n\u00a2\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/fakenative/JsApiRemoveSplashScreenshot$RemoveParams;", "params", "Lcom/tencent/mm/ipcinvoker/r;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "callback", "Loh5/f0;", "invoke", "(Lcom/tencent/mm/plugin/appbrand/jsapi/fakenative/JsApiRemoveSplashScreenshot$RemoveParams;Lcom/tencent/mm/ipcinvoker/r;)V", "<anonymous>"}, k = 3, mv = {1, 9, 0})
/* loaded from: classes8.dex */
final class o<InputType, ResultType> implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d, reason: collision with root package name */
    public static final o f76206d = new o();

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        xc1.g gVar;
        JsApiRemoveSplashScreenshot$RemoveParams jsApiRemoveSplashScreenshot$RemoveParams = (JsApiRemoveSplashScreenshot$RemoveParams) obj;
        if (jsApiRemoveSplashScreenshot$RemoveParams != null && (gVar = (xc1.g) h9.Ma(xc1.g.class)) != null) {
            xc1.c cVar = xc1.g.f422326f;
            gVar.x0(jsApiRemoveSplashScreenshot$RemoveParams.f76113d, jsApiRemoveSplashScreenshot$RemoveParams.f76114e, xc1.d.f422324a);
        }
        if (rVar != null) {
            df0.a.a(rVar);
        }
    }
}
