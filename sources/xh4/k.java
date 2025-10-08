package xh4;

import bv4.n0;
import com.tencent.mm.plugin.multitask.l0;
import com.tencent.mm.plugin.multitask.p1;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import org.json.JSONException;
import org.json.JSONObject;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lxh4/k;", "Lcom/tencent/mm/plugin/lite/api/p;", "<init>", "()V", "plugin-websearch_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class k extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        m2.j("LiteAppIsMinimizeTaskEnabledJSAPI", "isMinimizeTaskEnabled: liteapp: handleMsg: %s", String.valueOf(jSONObject));
        com.tencent.mm.plugin.lite.api.o oVar = this.f134947f;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("data", ((p1) ((l0) n0.c(l0.class))).da() ? 1 : 0);
        oVar.d(jSONObject2, false);
    }
}
