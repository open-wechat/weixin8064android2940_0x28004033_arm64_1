package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n\u00a2\u0006\u0002\b\u0004"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "args", "Lcom/tencent/mm/plugin/appbrand/launching/AppBrandAppConfigParserHelper$AheadRequestArgs;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
final class i<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final i f79791a = new i();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        AppBrandAppConfigParserHelper$AheadRequestArgs appBrandAppConfigParserHelper$AheadRequestArgs = (AppBrandAppConfigParserHelper$AheadRequestArgs) obj;
        IPCVoid iPCVoid = IPCVoid.f64407d;
        if (appBrandAppConfigParserHelper$AheadRequestArgs != null) {
            ((rd5.t0) rd5.t0.f344539d).a(new h(appBrandAppConfigParserHelper$AheadRequestArgs));
        }
        return iPCVoid;
    }
}
