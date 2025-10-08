package tk4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import xb0.d4;
import yb0.k3;

/* loaded from: classes11.dex */
public final class k implements com.tencent.mm.plugin.webview.model.l0 {

    /* renamed from: a */
    public final /* synthetic */ q f365253a;

    public k(q qVar) {
        this.f365253a = qVar;
    }

    @Override // com.tencent.mm.plugin.webview.model.l0
    public void a(int i16, Bundle bundle) throws JSONException {
        q qVar = this.f365253a;
        JSONObject jSONObjectC = qVar.c();
        if (i16 == 1) {
            m2.j(qVar.f365272a, "onEnterFinderFullscreen data: " + jSONObjectC, null);
            qVar.a("onEnterFinderFullscreen", jSONObjectC);
            return;
        }
        if (bundle != null) {
            ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
            com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
            jSONObjectC.put("status", bundle.getString("status", ""));
            jSONObjectC.put("playbackTime", Float.valueOf(bundle.getFloat("playbackTime")));
            jSONObjectC.put("playbackRate", Float.valueOf(bundle.getFloat("playbackRate")));
            jSONObjectC.put("isPause", bundle.getBoolean("isPause"));
            jSONObjectC.put("showBarrage", bundle.getBoolean("showBarrage"));
        }
        m2.j(qVar.f365272a, "onExitFinderFullscreen data: " + jSONObjectC, null);
        qVar.a("onExitFinderFullscreen", jSONObjectC);
    }
}
