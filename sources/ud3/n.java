package ud3;

import com.tencent.mm.plugin.order.model.MallTransactionObject;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public com.tencent.mm.plugin.order.model.a f372437d = null;

    public n(String str, String str2, int i16) {
        HashMap map = new HashMap();
        map.put("trans_id", str);
        if (!x8.K0(str2)) {
            map.put("bill_id", str2);
        }
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 108;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            com.tencent.mm.plugin.order.model.a aVar = new com.tencent.mm.plugin.order.model.a();
            this.f372437d = aVar;
            try {
                aVar.f144018a = MallTransactionObject.a(jSONObject);
            } catch (JSONException e16) {
                m2.n("MicroMsg.MallOrderDetailObject", e16, "", new Object[0]);
            } catch (Exception e17) {
                m2.n("MicroMsg.MallOrderDetailObject", e17, "", new Object[0]);
            }
            try {
                aVar.f144019b = aVar.e(jSONObject);
            } catch (JSONException e18) {
                m2.n("MicroMsg.MallOrderDetailObject", e18, "", new Object[0]);
            } catch (Exception e19) {
                m2.n("MicroMsg.MallOrderDetailObject", e19, "", new Object[0]);
            }
            try {
                aVar.f144020c = aVar.c(jSONObject);
            } catch (JSONException e26) {
                m2.n("MicroMsg.MallOrderDetailObject", e26, "", new Object[0]);
            } catch (Exception e27) {
                m2.n("MicroMsg.MallOrderDetailObject", e27, "", new Object[0]);
            }
            try {
                List listB = aVar.b(jSONObject);
                aVar.f144021d = listB;
                aVar.a(listB, jSONObject);
            } catch (JSONException e28) {
                m2.n("MicroMsg.MallOrderDetailObject", e28, "", new Object[0]);
            } catch (Exception e29) {
                m2.n("MicroMsg.MallOrderDetailObject", e29, "", new Object[0]);
            }
            aVar.f144022e = jSONObject.optString("safeguard_url");
            jSONObject.optString("share_url");
            int iOptInt = jSONObject.optInt("modifyTimeStamp");
            aVar.f144025h = iOptInt;
            c cVar = aVar.f144019b;
            if (cVar != null && iOptInt <= 0) {
                aVar.f144025h = cVar.f372417b;
            }
            MallTransactionObject mallTransactionObject = aVar.f144018a;
            if (mallTransactionObject != null) {
                aVar.f144023f = mallTransactionObject.D;
                aVar.f144024g = mallTransactionObject.C;
            }
        }
    }
}
