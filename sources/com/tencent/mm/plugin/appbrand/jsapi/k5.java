package com.tencent.mm.plugin.appbrand.jsapi;

import android.app.Activity;
import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class k5 extends f {
    public static final int CTRL_INDEX = 906;
    public static final String NAME = "editTextWithPopForm";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(l lVar, JSONObject jSONObject, int i16) {
        c0 c0Var = (c0) lVar;
        if (c0Var == null) {
            return;
        }
        if (jSONObject == null) {
            c0Var.a(i16, "fail:invalid data");
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("JsApiEditTextWithPopForm", "invoke data:" + jSONObject, null);
        String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT, "");
        kotlin.jvm.internal.o.d(strOptString);
        Activity activityU = c0Var.getRuntime().U();
        if (activityU != null) {
            ((rd5.t0) rd5.t0.f344539d).B(new j5(this, activityU, strOptString, c0Var, i16));
        }
    }
}
