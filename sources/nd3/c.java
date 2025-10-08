package nd3;

import android.content.Context;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.matrix.battery.accumulate.persist.FlattProperty;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.storage.y2;
import java.util.HashMap;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class c extends com.tencent.mm.wallet_core.tenpay.model.o {
    public c(boolean z16) {
        HashMap map = new HashMap();
        Object objM = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_ACK_KEY_STRING, "");
        map.put("ack_key", objM != null ? (String) objM : null);
        Object objM2 = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_REQ_KEY_STRING, "");
        map.put("req_key", objM2 != null ? (String) objM2 : null);
        StringBuilder sb6 = new StringBuilder("");
        Object objM3 = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_PAYMSG_TYPE_INT, null);
        int i16 = 0;
        int iIntValue = objM3 != null ? ((Integer) objM3).intValue() : 0;
        sb6.append(iIntValue < 0 ? 0 : iIntValue);
        map.put("paymsg_type", sb6.toString());
        Object objM4 = j1.u().d().m(y2.BUSINESS_OFFLINE_GETMSG_TRANS_ID_STRING, "");
        map.put("transactionid", objM4 != null ? (String) objM4 : null);
        StringBuilder sb7 = new StringBuilder("");
        Context context = a3.f181960a;
        if (w4.s(context)) {
            if (w4.i(context) == 0) {
                i16 = 1;
            } else if (w4.o(context)) {
                i16 = 2;
            } else if (w4.p(context)) {
                i16 = 3;
            } else if (w4.q(context)) {
                i16 = 4;
            }
        } else {
            i16 = -1;
        }
        sb7.append(i16);
        map.put("network", sb7.toString());
        map.put("processed", com.tencent.mm.plugin.offline.c0.f143653m ? "1" : "0");
        map.put("is_pos_enabled", "1");
        map.put("channel", z16 ? "pull" : FlattProperty.PROC_PUSH);
        map.put(AppMeasurement.Param.TIMESTAMP, "" + (System.currentTimeMillis() / 1000));
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 1230;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/offlineackmsg";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (i16 != 0) {
            g0.INSTANCE.idkeyStat(135L, 69L, 1L, true);
            return;
        }
        g0.INSTANCE.idkeyStat(135L, 68L, 1L, true);
        int iOptInt = jSONObject.optInt("poll_time") * 1000;
        if (iOptInt > 0) {
            j1.i();
            j1.u().d().x(y2.BUSINESS_OFFLINE_GETMSG_INTERVAL_INT, Integer.valueOf(iOptInt));
        }
    }
}
