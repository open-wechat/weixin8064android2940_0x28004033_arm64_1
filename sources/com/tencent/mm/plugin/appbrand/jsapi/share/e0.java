package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class e0 implements ue.l {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g0 f78229a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Activity f78230b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ t8 f78231c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f78232d;

    public e0(g0 g0Var, Activity activity, t8 t8Var, int i16) {
        this.f78229a = g0Var;
        this.f78230b = activity;
        this.f78231c = t8Var;
        this.f78232d = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsApiShareEmojiMessage", "requestCode:" + i16 + " resultCode: " + i17, null);
        g0 g0Var = this.f78229a;
        if (i16 != g0Var.f78248g) {
            return false;
        }
        int i18 = this.f78232d;
        t8 t8Var = this.f78231c;
        if (i17 == -1) {
            Activity activity = this.f78230b;
            com.tencent.mm.ui.widget.snackbar.j.b(activity.getString(R.string.fw6), null, activity, null, null);
            g0Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i18, g0Var.u(str2, jSONObject));
        } else if (i17 == 0) {
            g0Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i18, g0Var.u(str2, jSONObject2));
        }
        return true;
    }
}
