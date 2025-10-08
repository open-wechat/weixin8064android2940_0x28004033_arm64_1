package ep1;

import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class w1 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public int f222879d;

    /* renamed from: e, reason: collision with root package name */
    public int f222880e;

    /* renamed from: f, reason: collision with root package name */
    public final String f222881f;

    public w1(String str, int i16, long j16) {
        this.f222881f = str;
        HashMap map = new HashMap();
        map.put("bill_id", str);
        map.put("type", String.valueOf(i16));
        map.put("from_timestamp", String.valueOf(j16));
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1964;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/f2frmrcvdrcd";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f222879d = jSONObject.optInt("total_num", 0);
        this.f222880e = jSONObject.optInt("total_amt", 0);
        jSONObject.optInt("type", 0);
        jSONObject.optLong("from_timestamp", 0L);
    }
}
