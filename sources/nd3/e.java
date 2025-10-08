package nd3;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class e extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public String f310280d;

    /* renamed from: e, reason: collision with root package name */
    public int f310281e;

    /* renamed from: f, reason: collision with root package name */
    public String f310282f;

    public e() {
        HashMap map = new HashMap();
        j1.i();
        Object objM = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_ACK_KEY_STRING, null);
        if (objM != null) {
            map.put("ack_key", (String) objM);
        }
        map.put(AppMeasurement.Param.TIMESTAMP, System.currentTimeMillis() + "");
        setRequestData(map);
    }

    @Override // com.tencent.mm.modelbase.n1
    public long getReturnTimeout() {
        return com.tencent.mm.plugin.offline.q.f143678d;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1981;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlinegetmsg";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            g0.INSTANCE.idkeyStat(135L, 57L, 1L, true);
            return;
        }
        g0.INSTANCE.idkeyStat(135L, 56L, 1L, true);
        this.f310280d = jSONObject.optString("appmsg");
        this.f310281e = jSONObject.optInt("poll_time") * 1000;
        this.f310282f = jSONObject.optString("ack_key");
        if (this.f310281e > 0) {
            j1.i();
            j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_INTERVAL_INT, Integer.valueOf(this.f310281e));
        }
        j1.i();
        j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_ACK_KEY_STRING, this.f310282f);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean resend() {
        return false;
    }
}
