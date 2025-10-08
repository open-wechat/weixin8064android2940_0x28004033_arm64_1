package jf4;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.i1;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class x extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d, reason: collision with root package name */
    public int f279755d;

    /* renamed from: e, reason: collision with root package name */
    public String f279756e;

    /* renamed from: f, reason: collision with root package name */
    public String f279757f;

    public x(String str, int i16, String str2) {
        K(str, i16, str2, "");
    }

    public final void K(String str, int i16, String str2, String str3) {
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("req_key", str2);
        if (i16 == 6) {
            map.put("time_stamp", "" + System.currentTimeMillis());
        }
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("check_pwd_scene", i16 + "");
        if (!x8.K0(str3)) {
            map2.put("bus_info", str3);
        }
        if (i1.f200557a) {
            map2.put("uuid_for_bindcard", i1.f200559c);
            map2.put("bindcard_scene", "" + i1.f200558b);
        }
        setWXRequestData(map2);
        this.f279755d = i16;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return com.tencent.mm.plugin.appbrand.jsapi.advertise.e.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 18;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/tenpay/checkpwd";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        int i17 = this.f279755d;
        if (i17 == 6 || i17 == 8 || i17 == 18 || i17 == 1 || i17 == 10) {
            this.f279756e = jSONObject.optString("usertoken");
            this.f279757f = jSONObject.optString("token_type");
        }
    }

    public x(String str, int i16, String str2, String str3) {
        K(str, i16, str2, str3);
    }
}
