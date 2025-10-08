package jf4;

import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class c0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public String f279656d;

    public c0(String str, int i16, String str2, String str3, String str4, String str5) {
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("check_pwd_scene", i16 + "");
        map.put("package", URLEncoder.encode(str2));
        map.put("sign", str3);
        map.put("sign_type", str4);
        map.put("busi_id", str5);
        setRequestData(map);
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public boolean callbackUIWhenWalletError() {
        return true;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 2704;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 2704;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/getpaypwdtoken";
    }

    @Override // com.tencent.mm.wallet_core.model.z0
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f279656d = jSONObject.optString("usertoken", "");
    }

    public c0(String str, int i16, String str2, String str3, String str4, String str5, int i17, String str6, String str7) {
        HashMap map = new HashMap();
        map.put("passwd", str);
        map.put("check_pwd_scene", i16 + "");
        map.put("package", URLEncoder.encode(str2));
        map.put("sign", str3);
        map.put("sign_type", str4);
        map.put("busi_id", str5);
        map.put("use_touch", i17 + "");
        setRequestData(map);
        HashMap map2 = new HashMap();
        map2.put("soter_req", str6);
        map2.put("fingerData", str7);
        setWXRequestData(map2);
    }
}
