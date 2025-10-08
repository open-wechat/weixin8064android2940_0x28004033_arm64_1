package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCString;

@ve0.a
/* loaded from: classes4.dex */
final class md implements com.tencent.mm.ipcinvoker.i<IPCString, IPCInteger> {
    private md() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        if (iPCString == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiShowImageOperateSheet", "IPCFav data null", null);
            return;
        }
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        vz1.d4 d4Var = (vz1.d4) bv4.n0.c(vz1.d4.class);
        String str = iPCString.f64406d;
        ((com.tencent.mm.pluginsdk.model.y1) d4Var).getClass();
        com.tencent.mm.pluginsdk.model.x1.g(doFavoriteEvent, 1, str);
        doFavoriteEvent.f51437g.f212569m = 32;
        doFavoriteEvent.e();
        if (rVar != null) {
            rVar.a(new IPCInteger(doFavoriteEvent.f51438h.f212683a));
        }
    }
}
