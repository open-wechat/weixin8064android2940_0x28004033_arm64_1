package c03;

import bv4.n0;
import com.tencent.mm.plugin.game.p0;
import com.tencent.mm.plugin.lite.api.p;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;
import vt2.l1;

/* loaded from: classes.dex */
public class c extends p {
    @Override // qc.b
    public void a(String str, JSONObject jSONObject, boolean z16) throws JSONException {
        boolean zDa = ((p0) ((l1) n0.c(l1.class))).da(c(), w1.k());
        m2.j("LiteAppJsApiGetGameCenterEntranceState", "getGameCenterEntranceState is closed:" + zDa, null);
        HashMap map = new HashMap();
        map.put("open", Boolean.valueOf(zDa ^ true));
        this.f134946e.e(map);
    }

    @Override // com.tencent.mm.plugin.lite.api.p
    public int x() {
        return 1;
    }
}
