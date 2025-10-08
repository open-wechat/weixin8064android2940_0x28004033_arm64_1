package tk4;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import org.json.JSONException;
import org.json.JSONObject;
import xb0.d4;
import yb0.k3;

/* loaded from: classes11.dex */
public final class j implements com.tencent.mm.plugin.webview.model.k0 {

    /* renamed from: a */
    public final /* synthetic */ q f365251a;

    public j(q qVar) {
        this.f365251a = qVar;
    }

    @Override // com.tencent.mm.plugin.webview.model.k0
    public void a(Bundle data) throws JSONException {
        kotlin.jvm.internal.o.g(data, "data");
        q qVar = this.f365251a;
        JSONObject jSONObjectC = qVar.c();
        ((d4) ((k3) bv4.n0.c(k3.class))).getClass();
        com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b bVar = com.tencent.mm.plugin.webview.ui.tools.video.samelayer.finder.b.f176795a;
        jSONObjectC.put("localFeedId", data.getString("localFeedId", ""));
        jSONObjectC.put("isFav", data.getBoolean("isFav"));
        jSONObjectC.put("isLike", data.getBoolean("isLike"));
        jSONObjectC.put("favCount", data.getInt("favCount"));
        jSONObjectC.put("likeCount", data.getInt("likeCount"));
        qVar.a("onFinderFeedInfoUpdated", jSONObjectC);
        m2.j(qVar.f365272a, "onFinderFeedInfoUpdated data: " + jSONObjectC, null);
    }
}
