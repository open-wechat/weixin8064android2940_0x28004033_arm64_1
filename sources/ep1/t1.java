package ep1;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes10.dex */
public class t1 extends u95.a {

    /* renamed from: f */
    public int f222843f;

    /* renamed from: g */
    public String f222844g;

    /* renamed from: h */
    public String f222845h;

    /* renamed from: i */
    public int f222846i;

    /* renamed from: m */
    public String f222847m;

    /* renamed from: n */
    public String f222848n;

    /* renamed from: o */
    public String f222849o;

    /* renamed from: p */
    public String f222850p;

    /* renamed from: q */
    public String f222851q;

    /* renamed from: r */
    public String f222852r;

    /* renamed from: s */
    public String f222853s;

    /* renamed from: t */
    public String f222854t;

    /* renamed from: u */
    public String f222855u;

    /* renamed from: v */
    public String f222856v;

    /* renamed from: w */
    public final long f222857w;

    /* renamed from: x */
    public final String f222858x;

    public t1(int i16, int i17) {
        HashMap map = new HashMap();
        map.put("set_amount", String.valueOf(i16));
        map.put("wallet_type", String.valueOf(i17));
        setRequestData(map);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneH5F2fTransferGetQrCode", "setAmount: %s, walletType: %s", Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // u95.a
    public String K() {
        return "/cgi-bin/mmpay-bin/h5f2ftransfergetqrcode";
    }

    @Override // u95.a
    public int L() {
        return 1335;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1335;
    }

    @Override // u95.a
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        this.f222843f = jSONObject.optInt("retcode", 0);
        this.f222844g = jSONObject.optString("retmsg", "");
        this.f222845h = jSONObject.optString("qrcode_url", "");
        this.f222846i = jSONObject.optInt("alert_type", 0);
        this.f222847m = jSONObject.optString("alert_title", "");
        this.f222848n = jSONObject.optString("left_button_text", "");
        this.f222849o = jSONObject.optString("right_button_text", "");
        this.f222850p = jSONObject.optString("right_button_url", "");
        this.f222851q = jSONObject.optString("bottom_text", "");
        this.f222852r = jSONObject.optString("bottom_url", "");
        jSONObject.optInt(oa.b.CURRENCY, 0);
        this.f222853s = jSONObject.optString("currencyunit", "");
        this.f222854t = jSONObject.optString("notice", "");
        this.f222855u = jSONObject.optString("notice_url", "");
        this.f222856v = jSONObject.optString("recv_realname", "");
        if (jSONObject.optInt("set_amount", 0) == 0) {
            rg0.j1.i();
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_WALLET_HK_PAY_URL_STRING, this.f222845h);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneH5F2fTransferGetQrCode", "set payurl: %s", this.f222845h);
        }
    }

    public t1(long j16, int i16, String str, int i17) {
        HashMap map = new HashMap();
        map.put("amount", String.valueOf(j16));
        map.put("set_amount", String.valueOf(i16));
        try {
            if (!x8.K0(str)) {
                map.put("desc", URLEncoder.encode(str, rv.f32703b));
            }
        } catch (UnsupportedEncodingException e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneH5F2fTransferGetQrCode", e16, "", new Object[0]);
        }
        map.put("wallet_type", String.valueOf(i17));
        setRequestData(map);
        this.f222857w = j16;
        this.f222858x = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneH5F2fTransferGetQrCode", "amount: %d, setAmount: %s, desc: %s, walletType: %s", Long.valueOf(j16), Integer.valueOf(i16), str, Integer.valueOf(i17));
    }
}
