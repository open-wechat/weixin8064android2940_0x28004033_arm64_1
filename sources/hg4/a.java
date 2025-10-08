package hg4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends x95.a {

    /* renamed from: d, reason: collision with root package name */
    public String f261516d;

    public a(double d16, String str) {
        HashMap map = new HashMap();
        map.put("total_fee", "" + Math.round(d16 * 100.0d));
        map.put("fee_type", str);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 20;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f261516d = jSONObject.optString("prepayid");
    }
}
