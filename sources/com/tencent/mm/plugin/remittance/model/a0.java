package com.tencent.mm.plugin.remittance.model;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class a0 extends u95.a {

    /* renamed from: f, reason: collision with root package name */
    public String f147465f;

    /* renamed from: g, reason: collision with root package name */
    public String f147466g;

    /* renamed from: h, reason: collision with root package name */
    public String f147467h;

    /* renamed from: i, reason: collision with root package name */
    public String f147468i;

    /* renamed from: m, reason: collision with root package name */
    public long f147469m;

    /* renamed from: n, reason: collision with root package name */
    public int f147470n;

    /* renamed from: o, reason: collision with root package name */
    public int f147471o;

    /* renamed from: p, reason: collision with root package name */
    public String f147472p;

    /* renamed from: q, reason: collision with root package name */
    public String f147473q;

    /* renamed from: r, reason: collision with root package name */
    public String f147474r;

    /* renamed from: s, reason: collision with root package name */
    public String f147475s;

    /* renamed from: t, reason: collision with root package name */
    public String f147476t;

    public a0(String str) {
        HashMap map = new HashMap();
        try {
            if (!x8.K0(str)) {
                map.put("qrcode_url", URLEncoder.encode(str, rv.f32703b));
            }
        } catch (UnsupportedEncodingException e16) {
            m2.n("MicroMsg.NetSceneH5F2fTransferScanQrCode", e16, "", new Object[0]);
        }
        setRequestData(map);
        m2.j("MicroMsg.NetSceneH5F2fTransferScanQrCode", "qrcode_url: %s", str);
    }

    @Override // u95.a
    public String K() {
        return "/cgi-bin/mmpay-bin/h5f2ftransferscanqrcode";
    }

    @Override // u95.a
    public int L() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.pay.n.CTRL_INDEX;
    }

    @Override // u95.a
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f147465f = jSONObject.optString("recv_username", "");
        this.f147466g = jSONObject.optString("recv_realname", "");
        this.f147467h = jSONObject.optString("recv_nickname", "");
        this.f147468i = jSONObject.optString("desc", "");
        this.f147469m = jSONObject.optLong("amount", 0L);
        this.f147470n = jSONObject.optInt("set_amount", 0);
        this.f147471o = jSONObject.optInt(oa.b.CURRENCY, 0);
        this.f147472p = jSONObject.optString("currencyunit", "");
        this.f147473q = jSONObject.optString("qrcodeid", "");
        this.f147474r = jSONObject.optString("notice", "");
        this.f147475s = jSONObject.optString("notice_url", "");
        this.f147476t = jSONObject.optString("recv_headimgurl", "");
        m2.j("MicroMsg.NetSceneH5F2fTransferScanQrCode", "recv_username: %s, recv_nickname: %s, desc: %s, amount: %s, setAmount: %s, currencyunit: %s recv_headimgurl: %s", this.f147465f, this.f147467h, this.f147468i, Long.valueOf(this.f147469m), Integer.valueOf(this.f147470n), this.f147472p, this.f147476t);
    }
}
