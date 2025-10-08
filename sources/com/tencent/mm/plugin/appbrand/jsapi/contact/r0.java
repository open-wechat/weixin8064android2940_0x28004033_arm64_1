package com.tencent.mm.plugin.appbrand.jsapi.contact;

import com.tencent.mm.plugin.appbrand.config.WxaProfileAttributes;
import h21.q3;
import h21.w3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/contact/r0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/jsapi/contact/JsApiUpdateAppContact$UpdateWxaAttrsTaskParam;", "Lcom/tencent/mm/plugin/appbrand/config/WxaProfileAttributes;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
public final class r0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiUpdateAppContact$UpdateWxaAttrsTaskParam params = (JsApiUpdateAppContact$UpdateWxaAttrsTaskParam) obj;
        kotlin.jvm.internal.o.g(params, "params");
        String str = params.f75774d;
        String str2 = params.f75775e;
        boolean z16 = params.f75776f;
        if (z16) {
            com.tencent.mm.plugin.appbrand.config.p.i(str, true, null, new w3(str, null), null);
        } else {
            com.tencent.mm.plugin.appbrand.config.p.h(str2, true, null, null);
        }
        if (!z16) {
            str = str2;
        }
        WxaProfileAttributes wxaProfileAttributesA = q3.a(str, z16);
        if (rVar != null) {
            rVar.a(wxaProfileAttributesA);
        }
    }
}
