package d43;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class i extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public d f208110d;

    public i() {
        setRequestData(new HashMap());
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 2713;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/geteuinfo";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            return;
        }
        try {
            this.f208110d = new d(jSONObject.toString());
            j1.i();
            j1.u().d().x(y2.USERINFO_MALL_INDEX_GDPR_CACHE_STRING_SYNC, jSONObject.toString());
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneGetEUInfo", e16, "", new Object[0]);
        }
    }
}
