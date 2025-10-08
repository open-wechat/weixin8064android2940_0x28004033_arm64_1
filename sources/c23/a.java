package c23;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a extends o {

    /* renamed from: d, reason: collision with root package name */
    public final int f19100d;

    public a(int i16, String str, String str2) {
        this.f19100d = 0;
        HashMap map = new HashMap();
        map.put("flag", "" + i16);
        map.put("passwd", str);
        map.put("req_key", "" + str2);
        this.f19100d = i16;
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1697;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1697;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/snspaymanage";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneSnsPayManage", " errCode: " + i16 + " errMsg :" + str, null);
        if (i16 != 0) {
            m2.e("MicroMsg.NetSceneSnsPayManage", "onGYNetEnd() NetSceneSnsPayManage is false!", null);
        } else if (this.f19100d == 1) {
            d23.a.d(1);
            m2.j("MicroMsg.NetSceneSnsPayManage", "onGYNetEnd() setIsOpenSnsPay with 1", null);
        } else {
            d23.a.d(0);
            m2.j("MicroMsg.NetSceneSnsPayManage", "onGYNetEnd() setIsOpenSnsPay with 0", null);
        }
    }
}
