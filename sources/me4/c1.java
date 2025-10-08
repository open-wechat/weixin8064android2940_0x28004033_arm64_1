package me4;

import android.content.SharedPreferences;
import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.autogen.events.BankcardLogoReadyEvent;
import com.tencent.mm.autogen.events.SaveBankLogoEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.LinkedList;
import nt0.w1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class c1 extends com.tencent.mm.sdk.event.n {
    public c1() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws JSONException {
        LinkedList linkedList = ((SaveBankLogoEvent) iEvent).f52069g.f213610a;
        String str = uf4.b.f372634a;
        long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
        try {
            if (uf4.b.f372635b == null) {
                uf4.b.f372635b = new HashMap();
            }
            SharedPreferences.Editor editorEdit = a3.f181960a.getSharedPreferences("bank_logo", 0).edit();
            int size = linkedList.size();
            for (int i16 = 0; i16 < size; i16++) {
                JSONObject jSONObject = new JSONObject((String) linkedList.get(i16));
                String strOptString = w1.J() ? jSONObject.optString("bank_desc") : jSONObject.optString("bank_type");
                jSONObject.put(AppMeasurement.Param.TIMESTAMP, jCurrentTimeMillis);
                String string = jSONObject.toString();
                if (x8.K0(strOptString) || x8.K0(string)) {
                    break;
                }
                editorEdit.putString(strOptString, string);
                ((HashMap) uf4.b.f372635b).put(strOptString, string);
            }
            editorEdit.commit();
        } catch (Exception e16) {
            m2.e("MicroMsg.WalletBankLogoStorage", "parse band logo error. %s", e16.getMessage());
            m2.n("MicroMsg.WalletBankLogoStorage", e16, "", new Object[0]);
        }
        new BankcardLogoReadyEvent().e();
        return false;
    }
}
