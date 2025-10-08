package rv2;

import com.tencent.live.TXLivePluginDef;
import java.util.HashSet;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class s0 implements com.tencent.mm.plugin.webview.model.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ v0 f349944a;

    public s0(v0 v0Var) {
        this.f349944a = v0Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.m0
    public void a(boolean z16, int i16, int i17, String str, String str2) throws JSONException {
        v0 v0Var = this.f349944a;
        if (!((HashSet) v0Var.f349985b).contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "onProgress, not in uploadingList, localId: %s", str);
            return;
        }
        int size = v0Var.f349984a.size();
        float f16 = size;
        float f17 = ((size - r0) / f16) + ((1.0f / f16) * (i17 / 100.0f));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameHaowanUploadTask", "onProgress, localId : %s, percent : %d, initSize : %d, uploadingSize : %d, uploadProgress : %f", str, Integer.valueOf(i17), Integer.valueOf(size), Integer.valueOf(((HashSet) v0Var.f349985b).size()), Float.valueOf(f17));
        vt2.o1 o1Var = v0Var.f349988e;
        if (o1Var != null) {
            c03.n nVar = ((c03.m) o1Var).f18966a;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(TXLivePluginDef.ParamKey.CALL_MANAGER_ID_KEY, nVar.f18967g);
                jSONObject.put("percent", f17);
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("LiteAppJsApiUploadGameMediaFile", e16, "", new Object[0]);
            }
            i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
            qc.c cVar = nVar.f134946e;
            ((com.tencent.mm.feature.lite.i) g0Var).xd(cVar.f335423a, cVar.f335425c, "game.mediaFileUploadProgress", jSONObject);
        }
    }
}
