package com.tencent.mm.plugin.appbrand.jsapi.game;

import android.content.res.Resources;
import android.text.TextUtils;
import cb1.j0;
import cb1.r1;
import cb1.z0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import kotlin.jvm.internal.o;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class h extends com.tencent.mm.plugin.appbrand.jsapi.f {
    public static final int CTRL_INDEX = 1513;
    public static final String NAME = "showGameRewardsCapsuleBanner";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) throws JSONException, Resources.NotFoundException {
        t8 t8Var = (t8) lVar;
        m2.j("MicroMsg.JsApiShowGameRewardsCapsuleBanner", "invoke", null);
        if (t8Var == null) {
            m2.s("MicroMsg.JsApiShowGameRewardsCapsuleBanner", "invoke env is empty", null);
            return;
        }
        AppBrandRuntime runtime = t8Var.getRuntime();
        String string = a3.f181964e.getString(R.string.meb);
        o.f(string, "getString(...)");
        z0 z0Var = z0.f21722e;
        r1 r1Var = new r1(string, null, null, Integer.valueOf(R.drawable.d1d), 256, true, new g(this, t8Var), 6, null);
        o.d(runtime);
        runtime.f70493y.f21687e.c(new j0(0, 0, -1, 1500L, r1Var.f21659e, 0L, r1Var, 0, 7000L, null, 163, null));
        String str = TextUtils.isEmpty(null) ? "ok" : null;
        if (str == null) {
            str = "";
        }
        String str2 = z.f182616a;
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("errno", 0);
        } catch (Exception e16) {
            m2.e("MicroMsg.AppBrandJsApi", "makeReturnJson with JSONObject, put errno, e=%s", e16);
        }
        t8Var.a(i16, u(str, jSONObject2));
    }
}
