package nd3;

import com.tencent.thumbplayer.core.downloadproxy.api.TPDownloadProxyEnum;
import java.util.HashMap;
import org.json.JSONObject;
import vn.w0;

/* loaded from: classes10.dex */
public class o extends com.tencent.mm.wallet_core.tenpay.model.o {
    public o(String str) {
        HashMap map = new HashMap();
        map.put(TPDownloadProxyEnum.USER_DEVICE_ID, w0.k());
        map.put("passwd", str);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 51;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
