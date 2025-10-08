package ih3;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.ArrayList;
import java.util.List;
import me4.a1;
import me4.b1;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.au4;
import wq4.bu4;

/* loaded from: classes13.dex */
public class g extends n1 implements l0 {

    /* renamed from: d */
    public u0 f270075d;

    /* renamed from: e */
    public final o f270076e;

    /* renamed from: f */
    public final String f270077f;

    /* renamed from: m */
    public int f270081m;

    /* renamed from: n */
    public ArrayList f270082n;

    /* renamed from: o */
    public ArrayList f270083o;

    /* renamed from: p */
    public me4.e f270084p;

    /* renamed from: q */
    public me4.e f270085q;

    /* renamed from: r */
    public me4.e f270086r;

    /* renamed from: s */
    public me4.e f270087s;

    /* renamed from: t */
    public me4.e f270088t;

    /* renamed from: u */
    public a1 f270089u;

    /* renamed from: x */
    public List f270092x;

    /* renamed from: y */
    public final int f270093y;

    /* renamed from: g */
    public String f270078g = "";

    /* renamed from: h */
    public boolean f270079h = false;

    /* renamed from: i */
    public String f270080i = "";

    /* renamed from: v */
    public int f270090v = 0;

    /* renamed from: w */
    public String f270091w = "";

    public g(String str, int i16) {
        this.f270077f = "";
        this.f270077f = str;
        l lVar = new l();
        lVar.f66574a = new au4();
        lVar.f66575b = new bu4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/paychargeproxy";
        lVar.f66577d = 1571;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f270076e = oVarA;
        au4 au4Var = (au4) oVarA.f66620a.f66594a;
        au4Var.f395111d = i16;
        this.f270093y = i16;
        m2.j("MicroMsg.NetScenePayChargeProxy", "cmdId: %d", Integer.valueOf(i16));
        if (x8.K0(str)) {
            return;
        }
        m2.j("MicroMsg.NetScenePayChargeProxy", "hy: requesting phone num: %s", str);
        au4Var.f395112e = String.format("phone=%s", str);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f270075d = u0Var;
        return dispatch(sVar, this.f270076e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1571;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) throws JSONException {
        String string;
        m2.j("MicroMsg.NetScenePayChargeProxy", "hy: NetScenePayChargeProxy end: errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        this.f270090v = i18;
        if (i17 == 0 && i18 == 0) {
            try {
                JSONObject jSONObject = new JSONObject(((bu4) ((o) v0Var).f66621b.f66604a).f395922d);
                jSONObject.toString();
                this.f270078g = jSONObject.optString("appId");
                this.f270090v = jSONObject.optInt("errCode", -1);
                this.f270091w = jSONObject.optString("errMsg", a3.f181960a.getString(R.string.kng));
                if (this.f270090v < 0) {
                    this.f270079h = true;
                } else {
                    this.f270079h = false;
                }
                this.f270080i = jSONObject.optString("desc");
                this.f270081m = jSONObject.optInt("userTag", 0);
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("productList");
                if (jSONArrayOptJSONArray != null) {
                    this.f270082n = new ArrayList();
                    this.f270083o = new ArrayList();
                    int i19 = 0;
                    while (i19 < jSONArrayOptJSONArray.length()) {
                        JSONObject jSONObject2 = jSONArrayOptJSONArray.getJSONObject(i19);
                        JSONArray jSONArray = jSONArrayOptJSONArray;
                        b1 b1Var = new b1();
                        b1Var.f304488f = jSONObject2.optString("desc", "");
                        b1Var.f304486d = jSONObject2.optString(d4.COL_ID, "");
                        b1Var.f304487e = jSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "");
                        b1Var.f304489g = jSONObject2.optInt("status", 0);
                        b1Var.f304490h = jSONObject2.optString("url", "");
                        b1Var.f304491i = jSONObject2.optInt("type");
                        b1Var.f304492m = jSONObject2.optString("typeName");
                        b1Var.f304494o = jSONObject2.optString("isColor", "0");
                        b1Var.f304495p = jSONObject2.optString("colorCode", "0");
                        b1Var.f304496q = jSONObject2.optInt("isReConfirm", 0);
                        b1Var.f304497r = jSONObject2.optString("weappID");
                        b1Var.f304498s = jSONObject2.optString("weappPath");
                        b1Var.f304499t = jSONObject2.optInt("isRecommend", 0);
                        b1Var.f304500u = jSONObject2.optString("recommendId", "");
                        if (b1Var.f304491i == 1) {
                            this.f270082n.add(b1Var);
                        } else {
                            b1Var.f304493n = jSONObject2.optString("productAttr");
                            this.f270083o.add(b1Var);
                        }
                        i19++;
                        jSONArrayOptJSONArray = jSONArray;
                    }
                } else {
                    this.f270082n = null;
                    this.f270083o = null;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("weSim");
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("url");
                    String strOptString2 = jSONObjectOptJSONObject.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String strOptString3 = jSONObjectOptJSONObject.optString("weappID");
                    String strOptString4 = jSONObjectOptJSONObject.optString("weappPath");
                    if (x8.K0(strOptString2)) {
                        m2.s("MicroMsg.NetScenePayChargeProxy", "tf: weSim is missing", null);
                        this.f270087s = null;
                    } else {
                        me4.e eVar = new me4.e();
                        this.f270087s = eVar;
                        eVar.f304508d = strOptString;
                        eVar.f304509e = strOptString2;
                        eVar.f304510f = strOptString3;
                        eVar.f304511g = strOptString4;
                    }
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("wxRemind");
                if (jSONObjectOptJSONObject2 != null) {
                    String strOptString5 = jSONObjectOptJSONObject2.optString("url");
                    String strOptString6 = jSONObjectOptJSONObject2.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String strOptString7 = jSONObjectOptJSONObject2.optString("weappID");
                    String strOptString8 = jSONObjectOptJSONObject2.optString("weappPath");
                    if (x8.K0(strOptString6)) {
                        m2.s("MicroMsg.NetScenePayChargeProxy", "hy: remind unicom unnecessary element missing", null);
                        this.f270084p = null;
                    } else {
                        me4.e eVar2 = new me4.e();
                        this.f270084p = eVar2;
                        eVar2.f304508d = strOptString5;
                        eVar2.f304509e = strOptString6;
                        eVar2.f304510f = strOptString7;
                        eVar2.f304511g = strOptString8;
                    }
                } else {
                    this.f270084p = null;
                }
                JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("wxCard");
                if (jSONObjectOptJSONObject3 != null) {
                    String strOptString9 = jSONObjectOptJSONObject3.optString("url");
                    String strOptString10 = jSONObjectOptJSONObject3.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String strOptString11 = jSONObjectOptJSONObject3.optString("weappID");
                    String strOptString12 = jSONObjectOptJSONObject3.optString("weappPath");
                    if (x8.K0(strOptString10)) {
                        m2.s("MicroMsg.NetScenePayChargeProxy", "hy: phone card necessary element missing", null);
                        this.f270085q = null;
                    } else {
                        me4.e eVar3 = new me4.e();
                        this.f270085q = eVar3;
                        eVar3.f304508d = strOptString9;
                        eVar3.f304509e = strOptString10;
                        eVar3.f304510f = strOptString11;
                        eVar3.f304511g = strOptString12;
                    }
                } else {
                    this.f270085q = null;
                }
                JSONObject jSONObjectOptJSONObject4 = jSONObject.optJSONObject("wxWt");
                if (jSONObjectOptJSONObject4 != null) {
                    String strOptString13 = jSONObjectOptJSONObject4.optString("url");
                    String strOptString14 = jSONObjectOptJSONObject4.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String strOptString15 = jSONObjectOptJSONObject4.optString("weappID");
                    String strOptString16 = jSONObjectOptJSONObject4.optString("weappPath");
                    if (x8.K0(strOptString14)) {
                        m2.s("MicroMsg.NetScenePayChargeProxy", "hy: phone hall necessary element missing", null);
                        this.f270086r = null;
                    } else {
                        me4.e eVar4 = new me4.e();
                        this.f270086r = eVar4;
                        eVar4.f304508d = strOptString13;
                        eVar4.f304509e = strOptString14;
                        eVar4.f304510f = strOptString15;
                        eVar4.f304511g = strOptString16;
                    }
                } else {
                    this.f270086r = null;
                }
                JSONObject jSONObjectOptJSONObject5 = jSONObject.optJSONObject("banner");
                if (jSONObjectOptJSONObject5 != null) {
                    a1 a1Var = new a1();
                    this.f270089u = a1Var;
                    a1Var.f304471d = jSONObjectOptJSONObject5.getInt(d4.COL_ID);
                    this.f270089u.f304472e = jSONObjectOptJSONObject5.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    this.f270089u.f304473f = jSONObjectOptJSONObject5.optString("url");
                    this.f270089u.f304474g = jSONObjectOptJSONObject5.optString("weappID");
                    this.f270089u.f304475h = jSONObjectOptJSONObject5.optString("weappPath");
                } else {
                    this.f270089u = null;
                }
                JSONObject jSONObjectOptJSONObject6 = jSONObject.optJSONObject("headEnter");
                if (jSONObjectOptJSONObject6 != null) {
                    String strOptString17 = jSONObjectOptJSONObject6.optString(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME);
                    String strOptString18 = jSONObjectOptJSONObject6.optString("url");
                    String strOptString19 = jSONObjectOptJSONObject6.optString("weappID");
                    String strOptString20 = jSONObjectOptJSONObject6.optString("weappPath");
                    if (x8.K0(strOptString17)) {
                        m2.s("MicroMsg.NetScenePayChargeProxy", "tf: headEnter is missing", null);
                        this.f270088t = null;
                    } else {
                        me4.e eVar5 = new me4.e();
                        this.f270088t = eVar5;
                        eVar5.f304509e = strOptString17;
                        eVar5.f304508d = strOptString18;
                        eVar5.f304510f = strOptString19;
                        eVar5.f304511g = strOptString20;
                    }
                } else {
                    this.f270088t = null;
                }
                JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("numberList");
                if (jSONArrayOptJSONArray2 != null) {
                    x8.K0(this.f270077f);
                    if (jSONArrayOptJSONArray2.length() <= 0) {
                        m2.s("MicroMsg.NetScenePayChargeProxy", "number length is short! %s", Integer.valueOf(jSONArrayOptJSONArray2.length()));
                        this.f270092x = null;
                    } else {
                        this.f270092x = new ArrayList();
                        for (int i26 = 0; i26 < jSONArrayOptJSONArray2.length(); i26++) {
                            JSONObject jSONObjectOptJSONObject7 = jSONArrayOptJSONArray2.optJSONObject(i26);
                            if (jSONObjectOptJSONObject7 != null) {
                                String strOptString21 = jSONObjectOptJSONObject7.optString("number");
                                String strOptString22 = jSONObjectOptJSONObject7.optString("desc");
                                if (!x8.K0(strOptString21)) {
                                    this.f270092x.add(new a(strOptString21, "", strOptString22, 2));
                                }
                            }
                        }
                        m2.j("MicroMsg.NetScenePayChargeProxy", "number list: %s, %s", Integer.valueOf(this.f270092x.size()), jSONArrayOptJSONArray2.toString());
                    }
                } else {
                    this.f270092x = null;
                    m2.s("MicroMsg.NetScenePayChargeProxy", "empty numberList", null);
                }
            } catch (Exception e16) {
                m2.e("MicroMsg.NetScenePayChargeProxy", "hy: exception occurred when parsing json: %s", e16.toString());
                this.f270079h = true;
                this.f270091w = a3.f181960a.getString(R.string.kng);
            }
            string = str;
        } else {
            this.f270079h = true;
            string = x8.K0(str) ? a3.f181960a.getString(R.string.kkk) : str;
            this.f270091w = string;
        }
        this.f270075d.onSceneEnd(i17, i18, string, this);
    }
}
