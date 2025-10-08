package com.tencent.mm.plugin.remittance.model;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class z extends u95.a implements com.tencent.mm.wallet_core.model.t {

    /* renamed from: f, reason: collision with root package name */
    public String f147749f;

    public z(long j16, String str, String str2, String str3, String str4, String str5, int i16, int i17) {
        HashMap map = new HashMap();
        map.put("amount", String.valueOf(j16));
        map.put("recv_username", str);
        map.put("recv_nickname", str2);
        map.put("qrcodeid", str5);
        try {
            if (!x8.K0(str3)) {
                try {
                    map.put("desc", URLEncoder.encode(str3, rv.f32703b));
                } catch (UnsupportedEncodingException e16) {
                    e = e16;
                    m2.n("MicroMsg.NetSceneH5F2fTransferPay", e, "", new Object[0]);
                    map.put(oa.b.CURRENCY, String.valueOf(i16));
                    map.put("set_amount", String.valueOf(i17));
                    setRequestData(map);
                    m2.j("MicroMsg.NetSceneH5F2fTransferPay", "username: %s, nickname: %s, amount: %s, desc: %s, msg: %s, currency: %s", str, str2, Long.valueOf(j16), str3, str4, Integer.valueOf(i16));
                }
            }
            if (!x8.K0(str4)) {
                try {
                    map.put(StateEvent.Name.MESSAGE, URLEncoder.encode(str4, rv.f32703b));
                } catch (UnsupportedEncodingException e17) {
                    e = e17;
                    m2.n("MicroMsg.NetSceneH5F2fTransferPay", e, "", new Object[0]);
                    map.put(oa.b.CURRENCY, String.valueOf(i16));
                    map.put("set_amount", String.valueOf(i17));
                    setRequestData(map);
                    m2.j("MicroMsg.NetSceneH5F2fTransferPay", "username: %s, nickname: %s, amount: %s, desc: %s, msg: %s, currency: %s", str, str2, Long.valueOf(j16), str3, str4, Integer.valueOf(i16));
                }
            }
        } catch (UnsupportedEncodingException e18) {
            e = e18;
        }
        map.put(oa.b.CURRENCY, String.valueOf(i16));
        map.put("set_amount", String.valueOf(i17));
        setRequestData(map);
        m2.j("MicroMsg.NetSceneH5F2fTransferPay", "username: %s, nickname: %s, amount: %s, desc: %s, msg: %s, currency: %s", str, str2, Long.valueOf(j16), str3, str4, Integer.valueOf(i16));
    }

    @Override // u95.a
    public String K() {
        return "/cgi-bin/mmpay-bin/h5f2ftransferpay";
    }

    @Override // u95.a
    public int L() {
        return 1529;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1529;
    }

    @Override // u95.a
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        String strOptString = jSONObject.optString("payurl", "");
        this.f147749f = strOptString;
        m2.j("MicroMsg.NetSceneH5F2fTransferPay", "payurl: %s", strOptString);
    }
}
