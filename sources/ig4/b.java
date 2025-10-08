package ig4;

import com.tencent.mm.plugin.wallet_payu.bind.model.NetScenePayUElementQuery$PayUBankcardElement;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class b extends x95.a {

    /* renamed from: d, reason: collision with root package name */
    public final String f270004d;

    /* renamed from: e, reason: collision with root package name */
    public NetScenePayUElementQuery$PayUBankcardElement f270005e;

    public b(String str) {
        this.f270004d = str;
        HashMap map = new HashMap();
        map.put("card_number", str);
        setRequestData(map);
    }

    @Override // x95.a
    public int K() {
        return 22;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        NetScenePayUElementQuery$PayUBankcardElement netScenePayUElementQuery$PayUBankcardElement = new NetScenePayUElementQuery$PayUBankcardElement();
        this.f270005e = netScenePayUElementQuery$PayUBankcardElement;
        netScenePayUElementQuery$PayUBankcardElement.f171195d = jSONObject.optString("bin");
        this.f270005e.f171196e = jSONObject.optString("bank_name");
        this.f270005e.f171197f = jSONObject.optString("issuer_type");
        this.f270005e.f171198g = jSONObject.optString("card_type");
        this.f270005e.f171199h = jSONObject.optString("payu_reference");
    }
}
