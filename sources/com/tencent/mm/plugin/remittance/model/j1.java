package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.tmassistantsdk.protocol.ProtocolPackage;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class j1 extends u95.a {

    /* renamed from: f, reason: collision with root package name */
    public String f147556f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f147557g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f147558h;

    /* renamed from: i, reason: collision with root package name */
    public int f147559i;

    public j1(double d16, String str, String str2, String str3, String str4, int i16) {
        m2.j("MicroMsg.NetSceneTenpayh5Pay", "NetSceneTenpayh5Pay create", null);
        HashMap map = new HashMap();
        try {
            map.put("transfer_amount", Math.round(100.0d * d16) + "");
            map.put("pay_nickname", URLEncoder.encode(str, ProtocolPackage.ServerEncoding) + "");
            map.put("rcvd_username", str2 + "");
            map.put("rcvd_nickname", URLEncoder.encode(str3, ProtocolPackage.ServerEncoding) + "");
            StringBuilder sb6 = new StringBuilder();
            boolean z16 = x8.f182599a;
            sb6.append(URLEncoder.encode(str4 == null ? "" : str4, ProtocolPackage.ServerEncoding));
            sb6.append("");
            map.put(TPReportKeys.PlayerStep.PLAYER_REASON, sb6.toString());
            map.put(oa.b.CURRENCY, i16 + "");
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneTenpayh5Pay", "error " + e16.getMessage(), null);
        }
        setRequestData(map);
    }

    @Override // u95.a
    public String K() {
        return "/cgi-bin/mmpay-bin/h5requesttransfer";
    }

    @Override // u95.a
    public int L() {
        return 1;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1622;
    }

    @Override // u95.a
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayh5Pay", "errCode " + i16 + " errMsg: " + str, null);
        if (i16 != 0) {
            m2.j("MicroMsg.NetSceneTenpayh5Pay", "NetSceneTenpayh5Pay request error", null);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        this.f147556f = jSONObject.optString("payurl");
        this.f147557g = jSONObject.optString("tradeurl");
        this.f147558h = jSONObject.optInt("transfering_num");
        this.f147559i = jSONObject.optInt("transfering_type");
        stringBuffer.append("payurl:" + this.f147556f);
        stringBuffer.append(" tradeurl:" + this.f147557g);
        stringBuffer.append(" transfering_num:" + this.f147558h);
        stringBuffer.append(" transfering_type:" + this.f147559i);
        m2.j("MicroMsg.NetSceneTenpayh5Pay", "resp " + stringBuffer.toString(), null);
    }
}
