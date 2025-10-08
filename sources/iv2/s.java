package iv2;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class s extends com.tencent.mm.plugin.lite.api.p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) {
        String strOptString = jSONObject != null ? jSONObject.optString("appId") : "";
        Intent intent = new Intent();
        intent.putExtra("appId", strOptString);
        intent.putExtra("view_task", true);
        intent.putExtra("from_scene", 4);
        intent.addFlags(268435456);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(a3.f181960a, intent, new r(this));
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
