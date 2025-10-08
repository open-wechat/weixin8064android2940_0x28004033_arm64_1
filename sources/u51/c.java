package u51;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class c extends com.tencent.mm.plugin.appbrand.jsapi.f implements c41.m {

    /* renamed from: g */
    public final c41.a f370009g = new c41.a();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void A(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        B(lVar, jSONObject, i16, lVar.getF139120e());
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.f
    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject, int i16, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        String taskId = getTaskId();
        HashMap map = new HashMap();
        map.put(a(), taskId);
        this.f370009g.f19486a.put(taskId, c0Var);
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        lVar.a(i16, t("ok", map));
        d(lVar, jSONObject, taskId);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }
}
