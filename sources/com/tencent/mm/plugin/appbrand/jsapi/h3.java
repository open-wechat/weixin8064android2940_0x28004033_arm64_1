package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "kotlin.jvm.PlatformType", "it", "Lcom/tencent/mm/plugin/appbrand/jsapi/JsApiAddVideoToFavorites$DoFavoriteParams;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class h3<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final h3 f76489a = new h3();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int iA;
        JsApiAddVideoToFavorites$DoFavoriteParams jsApiAddVideoToFavorites$DoFavoriteParams = (JsApiAddVideoToFavorites$DoFavoriteParams) obj;
        try {
            iA = o3.a(jsApiAddVideoToFavorites$DoFavoriteParams.f74099d, jsApiAddVideoToFavorites$DoFavoriteParams.f74100e);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "doFavoriteMainProcess, fail since " + e16, null);
            iA = Integer.MIN_VALUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddVideoToFavorites", "doFavoriteMainProcess, result: " + iA, null);
        return new IPCInteger(iA);
    }
}
