package u51;

import com.tencent.mm.plugin.appbrand.jsapi.z0;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class b extends z0 implements c41.m {

    /* renamed from: g */
    public final c41.a f369994g = new c41.a();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String A(final com.tencent.mm.plugin.appbrand.jsapi.l lVar, final JSONObject jSONObject, com.tencent.mm.plugin.appbrand.jsruntime.c0 c0Var) {
        final String taskId = getTaskId();
        HashMap map = new HashMap();
        map.put(a(), taskId);
        this.f369994g.f19486a.put(taskId, c0Var);
        B(lVar, taskId);
        xd5.a asyncHandler = lVar.getAsyncHandler();
        if (asyncHandler != null) {
            asyncHandler.post(new Runnable() { // from class: u51.b$$a
                @Override // java.lang.Runnable
                public final void run() {
                    this.f369995d.d(lVar, jSONObject, taskId);
                }
            });
        } else {
            d(lVar, jSONObject, taskId);
        }
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        map.put("errno", 0);
        return t("ok", map);
    }

    public void B(com.tencent.mm.plugin.appbrand.jsapi.l lVar, String str) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.j0
    public boolean m() {
        return true;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        return A(lVar, jSONObject, lVar.getF139120e());
    }
}
