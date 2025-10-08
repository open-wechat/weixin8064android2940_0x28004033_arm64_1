package com.tencent.mm.plugin.appbrand.jsapi.biz;

import android.content.Context;
import av.a2;
import av.c1;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;
import yt.h3;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/biz/i;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiTaskRequest;", "Lcom/tencent/mm/plugin/appbrand/jsapi/biz/JsApiChooseBizPoi$BizPoiResponse;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
final class i implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiChooseBizPoi$BizPoiTaskRequest data = (JsApiChooseBizPoi$BizPoiTaskRequest) obj;
        kotlin.jvm.internal.o.g(data, "data");
        if5.k kVar = new if5.k();
        kVar.f269855d = data.f75445d;
        if5.d dVar = new if5.d();
        JsApiChooseBizPoi$BizPoiGpsInfo jsApiChooseBizPoi$BizPoiGpsInfo = data.f75446e;
        dVar.f269825e = (float) jsApiChooseBizPoi$BizPoiGpsInfo.f75439d;
        dVar.f269824d = (float) jsApiChooseBizPoi$BizPoiGpsInfo.f75440e;
        kVar.f269856e = dVar;
        for (JsApiChooseBizPoi$BizPoiGpsInfo jsApiChooseBizPoi$BizPoiGpsInfo2 : data.f75447f) {
            if5.d dVar2 = new if5.d();
            dVar2.f269825e = (float) jsApiChooseBizPoi$BizPoiGpsInfo2.f75439d;
            dVar2.f269824d = (float) jsApiChooseBizPoi$BizPoiGpsInfo2.f75440e;
            kVar.f269857f.add(dVar2);
        }
        h3 h3Var = (h3) bv4.n0.c(h3.class);
        Context context = a3.f181960a;
        g gVar = new g(rVar);
        h hVar = new h(rVar);
        a2 a2Var = (a2) h3Var;
        a2Var.getClass();
        kotlin.jvm.internal.o.g(context, "context");
        a2Var.Ba();
        kotlinx.coroutines.l.d(a2Var.f9373e, null, null, new c1(kVar, context, hVar, gVar, null), 3, null);
    }
}
