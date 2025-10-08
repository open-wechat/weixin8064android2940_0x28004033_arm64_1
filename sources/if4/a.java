package if4;

import com.google.android.gms.common.Scopes;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.wallet_core.model.Authen;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import com.tencent.mm.wallet_core.tenpay.model.o;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;
import rf4.y0;
import rg0.j1;
import rj.v;

/* loaded from: classes10.dex */
public class a extends o {

    /* renamed from: d */
    public final Map f269779d;

    /* renamed from: e */
    public String f269780e = null;

    /* renamed from: f */
    public y0 f269781f;

    public a(Authen authen, String str, String str2) {
        HashMap map = new HashMap();
        this.f269779d = map;
        HashMap map2 = new HashMap();
        setPayInfo(authen.f169538v, map, map2);
        map.put("flag", "" + authen.f169523d);
        map.put("bank_type", authen.f169526g);
        map.put("mobile_area", authen.M);
        map.put("session_id", str2);
        if (!x8.K0(authen.f169525f)) {
            map.put("passwd", authen.f169525f);
        }
        if (!x8.K0(authen.f169535s)) {
            map.put("token", authen.f169535s);
        }
        if (!x8.K0(authen.F)) {
            j1.i();
            v vVar = new v(x8.j1((Integer) j1.u().d().l(9, null), 0));
            map.put("import_code", authen.F);
            map.put("qqid", vVar.toString());
            if (authen.f169530n > 0) {
                map.put("cre_type", authen.f169530n + "");
            }
            map.put("bind_serailno", authen.f169527h);
        }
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
            map.put(FFmpegMetadataRetriever.METADATA_KEY_LANGUAGE, k2.d());
        }
        if (!x8.K0(authen.f169528i)) {
            map.put("true_name", authen.f169528i);
        }
        if (!x8.K0(authen.f169529m)) {
            map.put("identify_card", authen.f169529m);
        }
        if (authen.f169530n > 0) {
            map.put("cre_type", authen.f169530n + "");
        }
        if (!x8.K0(authen.f169531o)) {
            map.put("mobile_no", authen.f169531o);
        }
        map.put("bank_card_id", authen.f169532p);
        if (!x8.K0(authen.f169533q)) {
            map.put("cvv2", authen.f169533q);
        }
        if (!x8.K0(authen.f169534r)) {
            map.put("valid_thru", authen.f169534r);
        }
        int i16 = authen.f169523d;
        if (i16 == 1 || i16 == 2) {
            map.put("creid_renewal", String.valueOf(authen.N));
            map.put("birth_date", authen.P);
            map.put("cre_expire_date", authen.Q);
        }
        int i17 = authen.f169523d;
        if ((i17 == 2 || i17 == 5) && authen.R == 1 && !x8.K0(authen.S)) {
            map.put("verify_user_token", "1");
            map.put("usertoken", authen.S);
        }
        if (!x8.K0(authen.T) && authen.T.isEmpty()) {
            map.put("checkpayjsapi_token", authen.T);
        }
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        if (!x8.K0(str)) {
            map.put("has_underage_alert", str);
        }
        setRequestData(map);
        setWXRequestData(map2);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 471;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 12;
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public String getToken() {
        return this.f269780e;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/bindauthen";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        if (jSONObject != null) {
            jSONObject.optString("req_key");
            this.f269780e = jSONObject.optString("token");
            this.f269781f = y0.b(jSONObject);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean resend() {
        super.resend();
        Map<String, String> map = this.f269779d;
        ((HashMap) map).put("is_repeat_send", "1");
        setRequestData(map);
        return true;
    }
}
