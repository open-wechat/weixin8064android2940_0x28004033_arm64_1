package a23;

import com.tencent.mm.plugin.luckymoney.model.k5;
import com.tencent.mm.plugin.luckymoney.model.s4;
import com.tencent.mm.plugin.luckymoney.model.t4;
import com.tencent.mm.plugin.luckymoney.model.x0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.wallet_core.ui.r1;
import j13.m;
import java.math.RoundingMode;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class a extends k5 {
    @Override // com.tencent.mm.plugin.luckymoney.model.k5, com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/ftfhb/channelliveoperationwxhb";
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.k5, com.tencent.mm.modelbase.n1
    public int getType() {
        return 4878;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.k5, com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        if (i16 != 0) {
            m2.e("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "hongbao operation fail, errCode:" + i16 + ", errMsg:" + str, null);
            return;
        }
        this.f136744m = jSONObject.optInt("randomAmount");
        this.f136742h = jSONObject.optString("randomWishing");
        this.f136745n = jSONObject.optString("notice");
        this.f136746o = jSONObject.optString("notice_url");
        this.f136743i = jSONObject.optInt("hasCanShareHongBao") == 1;
        jSONObject.optInt(oa.b.CURRENCY);
        this.f136747p = 1;
        this.f136748q = jSONObject.optString("currencyUint");
        this.f136749r = jSONObject.optString("currencyWording");
        this.f136750s = jSONObject.optString("unique_id");
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "currency=" + this.f136747p + ";currencyUint=" + this.f136748q + ";currencyWording=" + this.f136749r + ";uniqueId=" + this.f136750s, null);
        x0 x0Var = new x0();
        x0Var.f136958f = jSONObject.optString("groupHint");
        x0Var.f136959g = jSONObject.optString("personalHint");
        x0Var.f136956d = jSONObject.optInt("totalNum", 100);
        x0Var.f136957e = r1.j(jSONObject.optString("totalAmount", "0"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136960h = r1.j(jSONObject.optString("perPersonMaxValue", "0"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136961i = r1.j(jSONObject.optString("perGroupMaxValue", "0"), "100", 2, RoundingMode.HALF_UP);
        x0Var.f136962m = r1.j(jSONObject.optString("perMinValue", "0"), "100", 2, RoundingMode.HALF_UP);
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "config.maxTotalAmount: %s, config.perPersonMaxValue: %s\uff0cconfig.perGroupMaxValue\uff1a%s , config.perMinValue:%s", Double.valueOf(x0Var.f136957e), Double.valueOf(x0Var.f136960h), Double.valueOf(x0Var.f136961i), Double.valueOf(x0Var.f136962m));
        x0Var.f136963n = jSONObject.optInt("payShowBGFlag");
        x0Var.f136964o = this.f136747p;
        x0Var.f136965p = this.f136748q;
        x0Var.f136966q = this.f136749r;
        x0Var.f136967r = jSONObject.optString("foreignFaqUrl");
        x0Var.f136968s = jSONObject.optString("foreignHongBaoName");
        x0Var.f136969t = jSONObject.optString("showSourceAndMac");
        x0Var.f136970u = jSONObject.optString("coverinfo");
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "foreignFaqUrl: %s, foreignHongBaoName: %s", x0Var.f136967r, x0Var.f136968s);
        m.ma().fa().i(x0Var);
        this.f136751t = t4.h(jSONObject.optJSONObject("operationHeader"));
        this.f136752u = t4.h(jSONObject.optJSONObject("operationTail"));
        this.f136753v = t4.h(jSONObject.optJSONObject("operationNext"));
        this.f136754w = t4.h(jSONObject.optJSONObject("operationMiddle"));
        int iOptInt = jSONObject.optInt("sceneSwitch");
        j1.i();
        j1.u().d().x(y2.USERINFO_LUCKY_MONEY_NEWYEAR_SWITCH_INT_SYNC, Integer.valueOf(iOptInt));
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "sceneSwitch:" + iOptInt, null);
        this.f136756y = jSONObject.optInt("scenePicSwitch");
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "scenePicSwitch:" + this.f136756y, null);
        int iOptInt2 = jSONObject.optInt("enableYearHbExpression");
        this.A = iOptInt2;
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "enableYearHbExpression:%s", Integer.valueOf(iOptInt2));
        this.f136757z = jSONObject.optInt("enableSelfie");
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "enableSelfIe:" + this.f136757z, null);
        this.B = jSONObject.optInt("enableNormalSelfie");
        this.C = jSONObject.optInt("enableNormalAllExpression");
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "enableNormalSelfie:%s enableNormalAllExpression:%s", Integer.valueOf(this.B), Integer.valueOf(this.C));
        int iOptInt3 = jSONObject.optInt("enableWeishiHb");
        j1.i();
        j1.u().d().x(y2.USERINFO_LUCKY_MONEY_WEISHI_SWITCH_INT_SYNC, Integer.valueOf(iOptInt3));
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "weishiHbSwitch:" + iOptInt3, null);
        String strOptString = jSONObject.optString("wishing");
        this.f136755x = strOptString;
        m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "wishing: %s", strOptString);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("yearMess");
        if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
            m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "yearMessJson is empty!", null);
        } else {
            m2.j("MicroMsg.NetSceneLiveLuckyMoneyGetConfig", "yearMessJson length:" + jSONArrayOptJSONArray.length(), null);
            this.D = new LinkedList();
            for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                s4 s4Var = new s4();
                s4Var.f136877a = jSONObjectOptJSONObject.optInt("yearAmount", 0);
                s4Var.f136878b = jSONObjectOptJSONObject.optString("yearWish");
                this.D.add(s4Var);
            }
        }
        N();
    }
}
