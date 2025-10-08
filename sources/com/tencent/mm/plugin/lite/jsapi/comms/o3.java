package com.tencent.mm.plugin.lite.jsapi.comms;

import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONException;

/* loaded from: classes.dex */
public final class o3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ p3 f135137d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(p3 p3Var) {
        super(1);
        this.f135137d = p3Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException {
        Map map = (Map) obj;
        com.tencent.mm.sdk.platformtools.m2.j("LiteAppJsApiPlatformViewTapEvent", "tapEvent ret: " + map, null);
        qc.c cVar = this.f135137d.f134946e;
        Map mapR = map != null ? ph5.c1.r(map) : null;
        kotlin.jvm.internal.o.e(mapR, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        Map mapC = kotlin.jvm.internal.m0.c(mapR);
        if (mapC == null) {
            mapC = new LinkedHashMap();
        }
        cVar.e(mapC);
        return oh5.f0.f319900a;
    }
}
