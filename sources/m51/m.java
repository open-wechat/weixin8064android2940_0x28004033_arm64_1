package m51;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.q3;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class m extends z0 {
    private static final int CTRL_INDEX = -2;
    private static final String NAME = "restoreWebviewFocus";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        new l(this, (p5) lVar, jSONObject.optBoolean("focus", false)).a(new q3(Looper.getMainLooper()));
        return o("ok");
    }
}
