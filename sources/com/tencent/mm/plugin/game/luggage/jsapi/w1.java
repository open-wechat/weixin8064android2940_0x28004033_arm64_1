package com.tencent.mm.plugin.game.luggage.jsapi;

import android.content.Context;
import android.os.Bundle;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.autogen.events.NavigateBackH5Event;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import dl.lk;

/* loaded from: classes.dex */
public class w1 implements com.tencent.mm.ipcinvoker.j {

    /* renamed from: d */
    public IListener f131351d;

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        JsApiOpenBusinessView$OpenWxAppData jsApiOpenBusinessView$OpenWxAppData = (JsApiOpenBusinessView$OpenWxAppData) obj;
        com.tencent.mm.plugin.appbrand.service.b5 b5Var = (com.tencent.mm.plugin.appbrand.service.b5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.b5.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        String string = jsApiOpenBusinessView$OpenWxAppData.f131165d.getString("referrerUrl");
        Bundle bundle = jsApiOpenBusinessView$OpenWxAppData.f131165d;
        ((oc) b5Var).Ma(context, string, bundle.getString("referrerAppId"), bundle.getString("businessType"), bundle.getString("queryString"), bundle.getInt("versionType"), 32);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        IListener<NavigateBackH5Event> iListener = new IListener<NavigateBackH5Event>(b0Var) { // from class: com.tencent.mm.plugin.game.luggage.jsapi.JsApiOpenBusinessView$OpenWxAppTask$1
            {
                this.__eventId = 123962501;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                NavigateBackH5Event navigateBackH5Event = (NavigateBackH5Event) iEvent;
                this.f131166d.f131351d.dead();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiOpenBusinessView", "doOpenBusinessView errCode %d", Integer.valueOf(navigateBackH5Event.f51860g.f213521a));
                Bundle bundle2 = new Bundle();
                lk lkVar = navigateBackH5Event.f51860g;
                bundle2.putInt("err_code", lkVar.f213521a);
                if (lkVar.f213521a != 0) {
                    return false;
                }
                bundle2.putString(WxaLiteAppInfo.KEY_EXTRA_DATA, lkVar.f213522b);
                return false;
            }
        };
        this.f131351d = iListener;
        iListener.alive();
    }
}
