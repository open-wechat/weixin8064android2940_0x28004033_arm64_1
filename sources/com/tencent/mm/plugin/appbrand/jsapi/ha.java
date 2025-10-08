package com.tencent.mm.plugin.appbrand.jsapi;

import android.content.Context;
import wq4.li3;
import wq4.mi3;

/* loaded from: classes14.dex */
public class ha implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ JsApiOpenWeRunSetting$OpenWeRunSetting f76504d;

    public ha(JsApiOpenWeRunSetting$OpenWeRunSetting jsApiOpenWeRunSetting$OpenWeRunSetting) {
        this.f76504d = jsApiOpenWeRunSetting$OpenWeRunSetting;
    }

    @Override // java.lang.Runnable
    public void run() {
        m14.e eVar = (m14.e) bv4.n0.c(m14.e.class);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        ((l14.w) eVar).getClass();
        boolean zA = com.tencent.mm.plugin.sport.model.c0.a(context);
        JsApiOpenWeRunSetting$OpenWeRunSetting jsApiOpenWeRunSetting$OpenWeRunSetting = this.f76504d;
        jsApiOpenWeRunSetting$OpenWeRunSetting.f74166i = zA;
        if (!jsApiOpenWeRunSetting$OpenWeRunSetting.f74168n || jsApiOpenWeRunSetting$OpenWeRunSetting.f74166i) {
            JsApiOpenWeRunSetting$OpenWeRunSetting.x(jsApiOpenWeRunSetting$OpenWeRunSetting);
            return;
        }
        kv1.d0 d0Var = (kv1.d0) bv4.n0.c(kv1.d0.class);
        ga gaVar = new ga(this);
        kv1.h hVar = (kv1.h) d0Var;
        hVar.getClass();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new li3();
        lVar.f66575b = new mi3();
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/getwerunuserstate";
        lVar.f66577d = 1926;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.c3.d(lVar.a(), new kv1.g(hVar, gaVar), true);
    }
}
