package eg4;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class l extends com.tencent.mm.wallet_core.tenpay.model.o {
    public l(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        HashMap map = new HashMap();
        map.put("toUser", str);
        map.put("receiverTitle", str2);
        map.put("senderTitle", str3);
        map.put("tempId", str4);
        map.put("receiverdes", str6);
        map.put("senderdes", str5);
        map.put("Url", str7);
        map.put("Scene", str8);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1962;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/h5sendc2cmsg";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
