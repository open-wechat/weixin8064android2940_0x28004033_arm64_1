package com.tencent.mm.plugin.lite.jsapi.comms;

import com.tencent.thumbplayer.tmediacodec.util.MimeTypes;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/b0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class b0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        Object objHb = ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).Hb(this.f134946e.f335423a, "__LiteAppEmoticonContextTag");
        i iVar = objHb instanceof i ? (i) objHb : null;
        if (iVar == null) {
            this.f134947f.a("there is no emoticon panel");
            return;
        }
        if (jSONObject == null || !jSONObject.has(MimeTypes.BASE_TYPE_TEXT)) {
            this.f134947f.a("params parse error");
            return;
        }
        String strOptString = jSONObject.optString(MimeTypes.BASE_TYPE_TEXT);
        kotlin.jvm.internal.o.f(strOptString, "optString(...)");
        iVar.f135070a.setToSendText(strOptString);
        this.f134947f.b();
    }
}
