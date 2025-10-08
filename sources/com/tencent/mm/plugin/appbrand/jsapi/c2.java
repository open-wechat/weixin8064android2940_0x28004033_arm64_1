package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "kotlin.jvm.PlatformType", "it", "Lcom/tencent/mm/plugin/appbrand/jsapi/JsApiAddFileToFavorites$DoFavoriteParams;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class c2<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final c2 f75643a = new c2();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int iA;
        JsApiAddFileToFavorites$DoFavoriteParams jsApiAddFileToFavorites$DoFavoriteParams = (JsApiAddFileToFavorites$DoFavoriteParams) obj;
        try {
            iA = j2.a(jsApiAddFileToFavorites$DoFavoriteParams.f74075d, jsApiAddFileToFavorites$DoFavoriteParams.f74076e, jsApiAddFileToFavorites$DoFavoriteParams.f74077f);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrand.JsApiAddFileToFavorites", "doFavoriteMainProcess, fail since " + e16, null);
            iA = Integer.MIN_VALUE;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddFileToFavorites", "doFavoriteMainProcess, result: " + iA, null);
        return new IPCInteger(iA);
    }
}
