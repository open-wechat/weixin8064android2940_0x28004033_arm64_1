package pf4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class j extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public String f326942d;

    /* renamed from: e, reason: collision with root package name */
    public String f326943e;

    /* renamed from: f, reason: collision with root package name */
    public String f326944f;

    /* renamed from: g, reason: collision with root package name */
    public String f326945g;

    /* renamed from: h, reason: collision with root package name */
    public final String f326946h;

    public j(int i16, String str) {
        HashMap map = new HashMap();
        map.put("channel", i16 + "");
        setRequestData(map);
        this.f326946h = str;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1630;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1630;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/realnameguidequery";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0 || jSONObject == null) {
            return;
        }
        this.f326942d = jSONObject.optString("guide_flag");
        this.f326943e = jSONObject.optString("guide_wording");
        this.f326944f = jSONObject.optString("left_button_wording");
        this.f326945g = jSONObject.optString("right_button_wording");
    }
}
