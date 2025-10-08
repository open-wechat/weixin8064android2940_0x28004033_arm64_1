package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u0010\u0000\u001a\n \u0002*\u0004\u0018\u00010\u00010\u00012\u000e\u0010\u0003\u001a\n \u0002*\u0004\u0018\u00010\u00040\u0004H\n\u00a2\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "kotlin.jvm.PlatformType", "it", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "invoke"}, k = 3, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes4.dex */
final class k2<InputType, ResultType> implements com.tencent.mm.ipcinvoker.k0 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2 f76556a = new k2();

    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        int i16;
        IPCString iPCString = (IPCString) obj;
        String str = iPCString != null ? iPCString.f64406d : null;
        if (str == null) {
            i16 = Integer.MIN_VALUE;
        } else {
            DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
            ((com.tencent.mm.pluginsdk.model.y1) ((vz1.d4) bv4.n0.c(vz1.d4.class))).getClass();
            com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 6, str);
            doFavoriteEvent.e();
            i16 = doFavoriteEvent.f51438h.f212683a;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddImageToFavorites", "doFavoriteMainProcess, ret: " + i16, null);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiAddImageToFavorites", "doFavoriteMainProcess, result: " + i16, null);
        return new IPCInteger(i16);
    }
}
