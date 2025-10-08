package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.feature.emoji.api.o6;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.zv4;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/c0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class c0 extends com.tencent.mm.plugin.lite.api.p {

    /* renamed from: g, reason: collision with root package name */
    public String f135009g = "";

    /* renamed from: h, reason: collision with root package name */
    public final zv4 f135010h = new zv4();

    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        oh5.f0 f0Var;
        if (jSONObject != null) {
            String strOptString = jSONObject.optString("oldRedirectUrl");
            kotlin.jvm.internal.o.f(strOptString, "optString(...)");
            this.f135009g = strOptString;
            byte[] bArrDecode = Base64.decode(jSONObject.optString("personalDesigner"), 2);
            if (bArrDecode != null) {
                try {
                    this.f135010h.parseFrom(bArrDecode);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                }
            }
            o6 o6Var = (o6) bv4.n0.c(o6.class);
            if (o6Var != null) {
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                zv4 personalDesigner = this.f135010h;
                String str2 = personalDesigner.f416413h;
                kotlin.jvm.internal.o.f(str2, "getDesignerDescription(...)");
                String oldRedirectUrl = this.f135009g;
                kotlin.jvm.internal.o.g(personalDesigner, "personalDesigner");
                kotlin.jvm.internal.o.g(oldRedirectUrl, "oldRedirectUrl");
                com.tencent.mm.sdk.platformtools.m2.j(((com.tencent.mm.feature.emoji.r3) o6Var).f62610d, "showEmojiDesignerProfilePageShareBottomSheet", null);
                ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.feature.emoji.g3(contextC, 1001, 1000, personalDesigner, str2, oldRedirectUrl));
            }
            this.f134947f.b();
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
