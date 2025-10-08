package com.tencent.mm.plugin.appbrand.jsapi.share;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.t8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class a1 implements ue.l {

    /* renamed from: a */
    public final /* synthetic */ b1 f78203a;

    /* renamed from: b */
    public final /* synthetic */ Context f78204b;

    /* renamed from: c */
    public final /* synthetic */ t8 f78205c;

    /* renamed from: d */
    public final /* synthetic */ int f78206d;

    public a1(b1 b1Var, Context context, t8 t8Var, int i16) {
        this.f78203a = b1Var;
        this.f78204b = context;
        this.f78205c = t8Var;
        this.f78206d = i16;
    }

    @Override // ue.l
    public final boolean a(int i16, int i17, Intent intent) throws JSONException {
        String str;
        String str2;
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.JsApiShareTextToGroup", "requestCode:" + i16 + " resultCode: " + i17, null);
        b1 b1Var = this.f78203a;
        if (i16 != b1Var.f78208g) {
            return false;
        }
        int i18 = this.f78206d;
        t8 t8Var = this.f78205c;
        if (i17 == -1) {
            Context context = this.f78204b;
            if (context instanceof Activity) {
                com.tencent.mm.ui.widget.snackbar.j.b(context.getString(R.string.fw6), null, (Activity) context, null, null);
            }
            b1Var.getClass();
            str = TextUtils.isEmpty(null) ? "ok" : null;
            str2 = str != null ? str : "";
            String str3 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("errno", 0);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
            }
            t8Var.a(i18, b1Var.u(str2, jSONObject));
        } else if (i17 == 0) {
            b1Var.getClass();
            str = TextUtils.isEmpty(null) ? "cancel" : null;
            str2 = str != null ? str : "";
            String str4 = com.tencent.mm.sdk.platformtools.z.f182616a;
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("errno", 1);
            } catch (Exception e17) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e17);
            }
            t8Var.a(i18, b1Var.u(str2, jSONObject2));
        }
        return true;
    }
}
