package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/w0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class w0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        oh5.f0 f0Var;
        if (jSONObject != null) {
            ((com.tencent.mm.plugin.websearch.r1) ((mh4.b1) bv4.n0.c(mh4.b1.class))).fa(com.tencent.mm.sdk.platformtools.a3.f181960a, new v0(this, jSONObject.optInt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE)));
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("emoticonDesignerProfileShare", "missing arguments. no json object provided", null);
            this.f134947f.a("missing arguments.");
        }
    }
}
