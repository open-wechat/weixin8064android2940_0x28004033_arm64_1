package xe4;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class s extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public final Map f422933d;

    /* renamed from: e, reason: collision with root package name */
    public String f422934e = null;

    /* renamed from: f, reason: collision with root package name */
    public boolean f422935f;

    public s(Authen authen, boolean z16, int i16) {
        HashMap map = new HashMap();
        this.f422933d = map;
        map.put("flag", "" + authen.f169523d);
        if (!x8.K0(authen.f169539w)) {
            map.put("first_name", authen.f169539w);
            map.put("last_name", authen.f169540x);
            map.put("country", authen.f169541y);
            map.put("area", authen.f169542z);
            map.put("city", authen.A);
            map.put("address", authen.B);
            map.put("phone_number", authen.C);
            map.put("zip_code", authen.D);
            map.put(Scopes.EMAIL, authen.E);
        }
        map.put("business_source", i16 + "");
        map.put("bank_type", authen.f169526g);
        if (authen.f169530n > 0) {
            map.put("cre_type", authen.f169530n + "");
        }
        if (!x8.K0(authen.f169528i)) {
            map.put("true_name", authen.f169528i);
        }
        if (!x8.K0(authen.f169529m)) {
            map.put("identify_card", authen.f169529m);
        }
        map.put("mobile_no", authen.f169531o);
        map.put("bank_card_id", authen.f169532p);
        if (!x8.K0(authen.f169533q)) {
            map.put("cvv2", authen.f169533q);
        }
        if (!x8.K0(authen.f169534r)) {
            map.put("valid_thru", authen.f169534r);
        }
        map.put("new_card_reset_pwd", z16 ? "1" : "0");
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return y71.i.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 10;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String getToken() {
        return this.f422934e;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/resetpwdauthen";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            this.f422934e = jSONObject.optString("token");
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean resend() {
        super.resend();
        Map<String, String> map = this.f422933d;
        ((HashMap) map).put("is_repeat_send", "1");
        setRequestData(map);
        this.f422935f = true;
        return true;
    }
}
