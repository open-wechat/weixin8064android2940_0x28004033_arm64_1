package com.tencent.mm.plugin.appbrand.ui;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class f7 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f84475d;

    /* renamed from: e */
    public final /* synthetic */ int f84476e;

    /* renamed from: f */
    public final /* synthetic */ int f84477f;

    /* renamed from: g */
    public final /* synthetic */ int f84478g;

    /* renamed from: h */
    public final /* synthetic */ AppBrandSearchUI f84479h;

    public f7(AppBrandSearchUI appBrandSearchUI, String str, int i16, int i17, int i18) {
        this.f84479h = appBrandSearchUI;
        this.f84475d = str;
        this.f84476e = i16;
        this.f84477f = i17;
        this.f84478g = i18;
    }

    @Override // java.lang.Runnable
    public void run() {
        gj4.m mVar = this.f84479h.f173806x0;
        if (mVar != null) {
            if (!mVar.f247431i) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiHandler", "onSearchGuideDataReady fail, not ready", null);
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiHandler", "onSearchGuideDataReady success, ready", null);
            HashMap map = new HashMap();
            map.put("json", this.f84475d);
            map.put("isCacheData", Integer.valueOf(this.f84476e));
            map.put("isExpired", Integer.valueOf(this.f84477f));
            map.put("isPreload", Integer.valueOf(this.f84478g));
            com.tencent.mm.sdk.platformtools.x3.h(new gj4.s1(mVar, gj4.x2.c("onSearchGuideDataReady", map, mVar.f247439q, mVar.f247440r)));
        }
    }
}
