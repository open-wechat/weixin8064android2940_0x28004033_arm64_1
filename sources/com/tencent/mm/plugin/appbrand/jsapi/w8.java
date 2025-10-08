package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import android.content.Intent;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public final class w8 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f78787a;

    /* renamed from: b */
    public final /* synthetic */ c0 f78788b;

    /* renamed from: c */
    public final /* synthetic */ int f78789c;

    /* renamed from: d */
    public final /* synthetic */ y8 f78790d;

    public w8(Activity activity, c0 c0Var, int i16, y8 y8Var) {
        this.f78787a = activity;
        this.f78788b = c0Var;
        this.f78789c = i16;
        this.f78790d = y8Var;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) {
        ue.h.a(this.f78787a).f372524c.remove(this);
        StringBuilder sb6 = new StringBuilder("onResult, requestCode: ");
        sb6.append(i16);
        sb6.append(", resultCode: ");
        sb6.append(i17);
        sb6.append(", resultData exists: ");
        sb6.append(intent != null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenCTID", sb6.toString(), null);
        if (y8.f79012g != i16) {
            return false;
        }
        y8 y8Var = this.f78790d;
        int i18 = this.f78789c;
        c0 c0Var = this.f78788b;
        if (-1 != i17) {
            y8Var.getClass();
            Map mapJ = ph5.c1.j(new oh5.l("resultCode", "C0405001"), new oh5.l("resultDesc", "\u6570\u636e\u5904\u7406\u5f02\u5e38"));
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!(mapJ instanceof HashMap)) {
                mapJ = new HashMap(mapJ);
            }
            mapJ.put("errno", 0);
            c0Var.a(i18, y8Var.t("ok", mapJ));
            return true;
        }
        if (intent == null) {
            y8Var.getClass();
            Map mapJ2 = ph5.c1.j(new oh5.l("resultCode", "C0412003"), new oh5.l("resultDesc", "\u7528\u6237\u5df2\u53d6\u6d88"));
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            if (!(mapJ2 instanceof HashMap)) {
                mapJ2 = new HashMap(mapJ2);
            }
            mapJ2.put("errno", 0);
            c0Var.a(i18, y8Var.t("ok", mapJ2));
            return true;
        }
        Map mapJ3 = ph5.c1.j(new oh5.l("resultCode", intent.getStringExtra("resultCode")), new oh5.l("resultDesc", intent.getStringExtra("resultDesc")), new oh5.l("idCardAuthData", intent.getStringExtra("idCardAuthData")), new oh5.l("certPwdData", intent.getStringExtra("certPwdData")));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.JsApiOpenCTID", "onResult, returnData: " + mapJ3, null);
        y8Var.getClass();
        String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
        if (!(mapJ3 instanceof HashMap)) {
            mapJ3 = new HashMap(mapJ3);
        }
        mapJ3.put("errno", 0);
        c0Var.a(i18, y8Var.t("ok", mapJ3));
        return true;
    }
}
