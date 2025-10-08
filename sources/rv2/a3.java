package rv2;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.wx_extension.service.ToolsProcessIPCService;
import com.tencent.mm.plugin.webview.ui.tools.WebViewStubCallbackWrapper;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes9.dex */
public class a3 implements com.tencent.mm.plugin.webview.model.m0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d3 f349757a;

    public a3(d3 d3Var) {
        this.f349757a = d3Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.m0
    public void a(boolean z16, int i16, int i17, String str, String str2) {
        d3 d3Var = this.f349757a;
        if (!((HashSet) d3Var.f349793f).contains(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "onFinish, not in uploadingList, localId: %s", str);
            return;
        }
        int size = d3Var.f349789b.size();
        float f16 = size;
        final float f17 = (((size - r0) / f16) + ((1.0f / f16) * (i17 / 100.0f))) * 0.95f;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Haowan.GameUploadMediaEngine", "onProgress, localId : %s, percent : %d, initSize : %d, uploadingSize : %d, uploadProgress : %f", str, Integer.valueOf(i17), Integer.valueOf(size), Integer.valueOf(((HashSet) d3Var.f349793f).size() + ((HashSet) d3Var.f349794g).size()), Float.valueOf(f17));
        d3Var.getClass();
        Iterator it = vt2.s0.f386111a.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            final String str3 = d3Var.f349788a;
            if (!zHasNext) {
                zq.g.b(vt2.x1.class, new zq.o() { // from class: vt2.s0$$b
                    @Override // zq.o
                    public final boolean a(zq.n nVar) throws JSONException {
                        String str4 = str3;
                        float f18 = f17;
                        ((zb0.w0) ((x1) nVar)).getClass();
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("postId", str4);
                            jSONObject.put("percent", f18);
                            Bundle bundle = new Bundle();
                            bundle.putString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "onPublishHaowanProgress");
                            bundle.putString("data", jSONObject.toString());
                            ((z30.k) ((com.tencent.mm.ipcinvoker.wx_extension.j0) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.j0.class))).getClass();
                            ToolsProcessIPCService.a(bundle, mj4.a.class, null);
                            if (!((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).qc()) {
                                return false;
                            }
                            ((com.tencent.mm.feature.lite.i) ((i40.g0) bv4.n0.c(i40.g0.class))).getClass();
                            com.tencent.mm.plugin.lite.w.l("onPublishHaowanProgress", jSONObject);
                            return false;
                        } catch (Exception e16) {
                            String string = e16.toString();
                            int i18 = uk.b.f373543a;
                            m2.e("MicroMsg.HaowanPublishStateEvent", string, null);
                            return false;
                        }
                    }
                });
                return;
            }
            vt2.w1 w1Var = (vt2.w1) it.next();
            if (w1Var != null) {
                com.tencent.mm.plugin.webview.stub.g0 g0Var = (com.tencent.mm.plugin.webview.stub.g0) w1Var;
                try {
                    Bundle bundle = new Bundle();
                    bundle.putString("game_haowan_publish_post_id", str3);
                    bundle.putFloat("game_haowan_publish_progress", f17);
                    Iterator it5 = ((ArrayList) g0Var.f173478a.f173432i).iterator();
                    while (it5.hasNext()) {
                        ((WebViewStubCallbackWrapper) it5.next()).f173737d.callback(255, bundle);
                    }
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebViewStubService", "notify network change failed :%s", e16.getMessage());
                }
            }
        }
    }
}
