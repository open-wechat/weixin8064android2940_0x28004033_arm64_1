package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import android.util.Base64;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.xf0;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/d0;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class d0 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String pid = jSONObject != null ? jSONObject.optString("pid") : null;
        String detailBufStr = jSONObject != null ? jSONObject.optString("detailBufStr") : null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.LiteAppJsApiEmoticonDetailPageShare", "pid: " + pid, null);
        if (!(pid == null || pid.length() == 0)) {
            if (!(detailBufStr == null || detailBufStr.length() == 0)) {
                o6 o6Var = (o6) bv4.n0.c(o6.class);
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
                r3Var.getClass();
                kotlin.jvm.internal.o.g(pid, "pid");
                kotlin.jvm.internal.o.g(detailBufStr, "detailBufStr");
                byte[] bArrDecode = Base64.decode(detailBufStr, 2);
                com.tencent.mm.sdk.platformtools.m2.j(r3Var.f62610d, "showEmojiPackShareBottomSheet, pid: ".concat(pid), null);
                xf0 xf0Var = new xf0();
                if (bArrDecode != null) {
                    try {
                        xf0Var.parseFrom(bArrDecode);
                    } catch (Exception e16) {
                        com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
                    }
                }
                if (x8.K0(xf0Var.C) || x8.K0(xf0Var.f414253e) || x8.K0(xf0Var.f414254f)) {
                    com.tencent.mm.sdk.platformtools.m2.e(r3Var.f62610d, "missing necessary share info for share. pid:".concat(pid), null);
                } else {
                    ((rd5.t0) rd5.t0.f344539d).B(new com.tencent.mm.feature.emoji.n3(contextC, r3Var, xf0Var, pid));
                }
                this.f134947f.b();
                return;
            }
        }
        this.f134947f.a("emoticonDetailPageShare:fail_missing arguments");
    }
}
