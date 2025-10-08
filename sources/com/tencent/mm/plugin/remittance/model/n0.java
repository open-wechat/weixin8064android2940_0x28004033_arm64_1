package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import gl.d4;
import java.util.HashMap;
import java.util.Map;
import nt0.b2;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class n0 extends com.tencent.mm.wallet_core.tenpay.model.o {

    /* renamed from: d */
    public final String f147600d;

    /* renamed from: e */
    public com.tencent.mm.plugin.wallet_core.utils.n f147601e;

    /* renamed from: f */
    public com.tencent.mm.plugin.wallet_core.utils.n f147602f;

    /* renamed from: g */
    public String f147603g;

    /* renamed from: h */
    public String f147604h;

    /* renamed from: i */
    public m0 f147605i;

    /* renamed from: m */
    public final String f147606m;

    /* renamed from: n */
    public final String f147607n;

    public n0(String str, String str2, int i16, String str3, String str4, int i17, String str5, int i18, Map map, long j16, String str6) {
        this(str, str2, i16, str3, str4, i17, "", str5, i18, map, j16, str6);
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getFuncId() {
        return 1691;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public int getTenpayCgicmd() {
        return 0;
    }

    @Override // com.tencent.mm.wallet_core.tenpay.model.o
    public String getUri() {
        return "/cgi-bin/mmpay-bin/transferoperation";
    }

    /* JADX WARN: Removed duplicated region for block: B:128:0x0101  */
    @Override // com.tencent.mm.wallet_core.model.z0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onGYNetEnd(int r9, java.lang.String r10, org.json.JSONObject r11) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.remittance.model.n0.onGYNetEnd(int, java.lang.String, org.json.JSONObject):void");
    }

    public n0(String str, String str2, int i16, String str3, String str4, int i17, String str5, String str6, int i18, Map map, long j16, String str7) throws JSONException {
        this.f147600d = null;
        this.f147603g = "";
        this.f147604h = "";
        this.f147606m = "";
        this.f147607n = "";
        this.f147600d = str3;
        this.f147606m = str7;
        this.f147607n = str6;
        HashMap map2 = new HashMap();
        map2.put("trans_id", str2);
        map2.put(oa.b.TRANSACTION_ID, str);
        map2.put("op", str3);
        map2.put(d4.COL_USERNAME, str4);
        map2.put("invalid_time", i17 + "");
        map2.put("total_fee", String.valueOf(i16));
        map2.put("left_button_continue", str5);
        map2.put("group_username", str6);
        map2.put("sub_recv_channel_id", String.valueOf(j16));
        if (!x8.K0(str6)) {
            if (b2.C(str6)) {
                map2.put("group_type", "2");
            } else {
                map2.put("group_type", "1");
            }
        }
        map2.put("recv_account_type", i18 + "");
        if (map != null && map.size() > 0) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : map.entrySet()) {
                String str8 = (String) entry.getKey();
                String str9 = (String) entry.getValue();
                if (!x8.K0(str8) && !x8.K0(str9)) {
                    m2.j("Micromsg.NetSceneTenpayRemittanceConfirm", "account click info , key is %s, value is %s", str8, str9);
                    try {
                        jSONObject.put(str8, str9);
                    } catch (JSONException unused) {
                    }
                }
            }
            map2.put("sub_title_clicked", jSONObject.toString());
        }
        m2.j("Micromsg.NetSceneTenpayRemittanceConfirm", "trans_id\uff1a%s, transaction_id:%s\uff0c total_fee\uff1a%s \uff0crecv_channel_type\uff1a%s", str2, str, Integer.valueOf(i16), Integer.valueOf(i18));
        setRequestData(map2);
    }
}
