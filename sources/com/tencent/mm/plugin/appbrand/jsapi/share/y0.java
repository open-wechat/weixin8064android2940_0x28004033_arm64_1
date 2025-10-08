package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class y0 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ Activity f78433a;

    /* renamed from: b */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.service.c0 f78434b;

    /* renamed from: c */
    public final /* synthetic */ int f78435c;

    /* renamed from: d */
    public final /* synthetic */ z0 f78436d;

    public y0(z0 z0Var, Activity activity, com.tencent.mm.plugin.appbrand.service.c0 c0Var, int i16) {
        this.f78436d = z0Var;
        this.f78433a = activity;
        this.f78434b = c0Var;
        this.f78435c = i16;
    }

    @Override // ue.l
    public boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        z0 z0Var = this.f78436d;
        if (i16 != z0Var.f78438g) {
            return false;
        }
        int i18 = this.f78435c;
        com.tencent.mm.plugin.appbrand.service.c0 c0Var = this.f78434b;
        if (i17 == -1) {
            Activity activity = this.f78433a;
            tw4.e1.S(activity, activity.getResources().getString(R.string.yi));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareImageTimeline", "result is success", null);
            z0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            c0Var.a(i18, z0Var.u(str2, jSONObject));
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShareImageTimeline", "result is cancel", null);
            z0Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            c0Var.a(i18, z0Var.u(str2, jSONObject2));
        }
        return true;
    }
}
