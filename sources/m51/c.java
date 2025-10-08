package m51;

import android.os.Looper;
import com.tencent.mm.plugin.appbrand.jsapi.z0;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.sdk.platformtools.q3;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public class c extends z0 {
    private static final int CTRL_INDEX = 583;
    private static final String NAME = "getSelectedTextRange";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.z0
    public String z(com.tencent.mm.plugin.appbrand.jsapi.l lVar, JSONObject jSONObject) {
        int[] iArr = (int[]) new b(this, (p5) lVar).a(new q3(Looper.getMainLooper()));
        if (iArr == null) {
            return o("fail:no focused input");
        }
        HashMap map = new HashMap(2);
        map.put("start", Integer.valueOf(iArr[0]));
        map.put("end", Integer.valueOf(iArr[1]));
        return r("ok", map);
    }
}
