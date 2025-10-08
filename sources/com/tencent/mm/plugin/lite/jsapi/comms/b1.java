package com.tencent.mm.plugin.lite.jsapi.comms;

import android.content.Context;
import com.tencent.mm.feature.emoji.api.o6;
import com.tencent.mm.feature.emoji.api.p6;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/lite/jsapi/comms/b1;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "luggage-lite-app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class b1 extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        String pid = jSONObject != null ? jSONObject.optString("pid") : null;
        String detailBufStr = jSONObject != null ? jSONObject.optString("detailBufStr") : null;
        Integer numValueOf = jSONObject != null ? Integer.valueOf(jSONObject.optInt("rewardScene")) : null;
        Integer numValueOf2 = jSONObject != null ? Integer.valueOf(jSONObject.optInt("extranceScene")) : null;
        if (!(pid == null || pid.length() == 0)) {
            if (!(detailBufStr == null || detailBufStr.length() == 0) && numValueOf2 != null) {
                o6 o6Var = (o6) bv4.n0.c(o6.class);
                Context contextC = c();
                kotlin.jvm.internal.o.f(contextC, "getContext(...)");
                int iIntValue = numValueOf2.intValue();
                com.tencent.mm.feature.emoji.r3 r3Var = (com.tencent.mm.feature.emoji.r3) o6Var;
                r3Var.getClass();
                kotlin.jvm.internal.o.g(pid, "pid");
                kotlin.jvm.internal.o.g(detailBufStr, "detailBufStr");
                vj.b0 b0Var = new vj.b0(pid);
                b0Var.f383170a = iIntValue;
                b0Var.f383183f = numValueOf != null ? numValueOf.intValue() : 1;
                p6 p6Var = (p6) bv4.n0.c(p6.class);
                if (p6Var == null) {
                    com.tencent.mm.sdk.platformtools.m2.e(r3Var.f62610d, "unable to get emoticon liteapp feature service", null);
                } else {
                    ((com.tencent.mm.feature.emoji.t3) p6Var).aa(contextC, b0Var);
                }
                this.f134947f.b();
                return;
            }
        }
        this.f134947f.a("emoticonOpenStoreBegReward:fail_missing arguments");
    }
}
