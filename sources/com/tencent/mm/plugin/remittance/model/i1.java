package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class i1 extends u95.a {

    /* renamed from: f, reason: collision with root package name */
    public int f147546f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f147547g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f147548h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f147549i;

    /* renamed from: m, reason: collision with root package name */
    public String f147550m;

    public i1(int i16) {
        m2.j("MicroMsg.NetSceneTenpayh5Index", "NetSceneTenpayh5Index create", null);
        HashMap map = new HashMap();
        map.put("wallet_type", i16 + "");
        setRequestData(map);
    }

    @Override // u95.a
    public String K() {
        return "/cgi-bin/mmpay-bin/h5transferoperate";
    }

    @Override // u95.a
    public int L() {
        return 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1574;
    }

    @Override // u95.a
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneTenpayh5Index", "errCode " + i16 + " errMsg: " + str, null);
        if (i16 != 0) {
            m2.j("MicroMsg.NetSceneTenpayh5Index", "NetSceneTransferChargeQuery request error", null);
            return;
        }
        StringBuffer stringBuffer = new StringBuffer();
        this.f147546f = jSONObject.optInt(oa.b.CURRENCY);
        this.f147547g = jSONObject.optString("currencyUint");
        this.f147548h = jSONObject.optString("currencyWording");
        this.f147549i = jSONObject.optString("notice");
        this.f147550m = jSONObject.optString("notice_url");
        stringBuffer.append("currency:" + this.f147546f);
        stringBuffer.append(" currencyuint:" + this.f147547g);
        stringBuffer.append(" currencywording:" + this.f147548h);
        stringBuffer.append(" notice:" + this.f147549i);
        stringBuffer.append(" notice_url:" + this.f147550m);
        m2.j("MicroMsg.NetSceneTenpayh5Index", "resp " + stringBuffer.toString(), null);
    }
}
