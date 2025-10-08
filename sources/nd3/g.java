package nd3;

import com.eclipsesource.mmv8.Platform;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class g extends h {
    public g(String str, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("buss_type", str);
        map.put(oa.b.METHOD, str2);
        map.put("network", w4.y(a3.f181960a) ? "wifi" : w4.p(a3.f181960a) ? "3g" : w4.o(a3.f181960a) ? "2g" : w4.x(w4.i(a3.f181960a)) ? "wap" : w4.q(a3.f181960a) ? "4g" : Platform.UNKNOWN);
        map.put("transactionid", str3);
        setRequestData(map);
    }

    @Override // nd3.h
    public int getFuncId() {
        return 1602;
    }

    @Override // nd3.h
    public int getTenpayCgicmd() {
        return 122;
    }

    @Override // nd3.h
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/datareport";
    }

    @Override // nd3.h
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
    }
}
