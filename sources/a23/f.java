package a23;

import bv4.n0;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.plugin.luckymoney.model.p5;
import com.tencent.mm.plugin.luckymoney.model.s4;
import com.tencent.mm.plugin.luckymoney.model.x0;
import com.tencent.mm.plugin.luckymoney.model.x3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.y2;
import iw.i;
import j13.m;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONObject;
import rg0.j1;

/* loaded from: classes10.dex */
public class f extends p5 {

    /* renamed from: h, reason: collision with root package name */
    public final int f800h;

    /* renamed from: i, reason: collision with root package name */
    public String f801i;

    /* renamed from: m, reason: collision with root package name */
    public int f802m;

    /* renamed from: n, reason: collision with root package name */
    public String f803n;

    /* renamed from: o, reason: collision with root package name */
    public String f804o;

    /* renamed from: p, reason: collision with root package name */
    public int f805p;

    /* renamed from: q, reason: collision with root package name */
    public LinkedList f806q;

    public f() {
        this("");
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public String K() {
        return "/cgi-bin/mmpay-bin/h5operationwxhb";
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2832;
    }

    @Override // com.tencent.mm.plugin.luckymoney.model.b5
    public void onGYNetEnd(int i16, String str, JSONObject jSONObject) {
        m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigHK", "errCode: %s, errMsg: %s \uff0cjson\uff1a%s", Integer.valueOf(i16), str, jSONObject.toString());
        if (i16 == 0) {
            this.f802m = jSONObject.optInt("randomAmount");
            this.f803n = jSONObject.optString("randomWishing");
            this.f804o = jSONObject.optString("sceneName");
            jSONObject.optString("sceneBackgroup");
            this.f805p = jSONObject.optInt("sceneSwitch");
            j1.i();
            j1.u().d().x(y2.USERINFO_LUCKY_MONEY_HK_NEWYEAR_SWITCH_INT_SYNC, Integer.valueOf(this.f805p));
            j1.i();
            j1.u().d().x(y2.USERINFO_LUCKY_MONEY_HK_NEWYEAR_NAME_STRING_SYNC, this.f804o);
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("yearMess");
            if (jSONArrayOptJSONArray == null || jSONArrayOptJSONArray.length() <= 0) {
                m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigHK", "yearMessJson is empty!", null);
            } else {
                this.f806q = new LinkedList();
                for (int i17 = 0; i17 < jSONArrayOptJSONArray.length(); i17++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i17);
                    s4 s4Var = new s4();
                    s4Var.f136877a = jSONObjectOptJSONObject.optInt("yearAmount", 0);
                    s4Var.f136878b = jSONObjectOptJSONObject.optString("yearWish");
                    this.f806q.add(s4Var);
                }
            }
            x0 x0Var = new x0();
            x0Var.f136958f = jSONObject.optString("groupHint");
            x0Var.f136959g = jSONObject.optString("personalHint");
            x0Var.f136957e = jSONObject.optLong("totalAmount", 200000L) / 100.0d;
            x0Var.f136956d = jSONObject.optInt("totalNum", 100);
            x0Var.f136960h = jSONObject.optLong("perPersonMaxValue", 20000L) / 100.0d;
            x0Var.f136961i = jSONObject.optLong("perGroupMaxValue", 20000L) / 100.0d;
            x0Var.f136962m = jSONObject.optLong("perMinValue", 1L) / 100.0d;
            x0Var.f136971v = jSONObject.optBoolean("enableExclusiveHb");
            x0Var.f136964o = jSONObject.optInt(oa.b.CURRENCY);
            x0Var.f136965p = jSONObject.optString("currencyUint");
            x0Var.f136966q = jSONObject.optString("currencyWording");
            x0Var.f136967r = jSONObject.optString("foreignFaqUrl");
            x0Var.f136968s = jSONObject.optString("foreignHongBaoName");
            x3 x3VarDa = m.ma().da();
            x3VarDa.f136982a = x0Var;
            m2.j("MicroMsg.LuckyMoneyHKConfigManager", "setConfig maxTotalAmount:" + x3VarDa.f136982a.f136957e + " maxTotalNum:" + x3VarDa.f136982a.f136956d + " perGroupMaxValue:" + x3VarDa.f136982a.f136961i + " perMinValue:" + x3VarDa.f136982a.f136962m + " perPersonMaxValue:" + x3VarDa.f136982a.f136960h, null);
            try {
                String str2 = new String(x3VarDa.f136982a.toByteArray(), KindaConfigCacheStg.SAVE_CHARSET);
                j1.i();
                j1.u().d().x(y2.USERINFO_LUCKY_MONEY_HK_CONFIG_STRING_SYNC, str2);
                j1.i();
                j1.u().d().i(true);
            } catch (UnsupportedEncodingException e16) {
                m2.s("MicroMsg.LuckyMoneyHKConfigManager", "save config exp, " + e16.getLocalizedMessage(), null);
            } catch (IOException e17) {
                m2.s("MicroMsg.LuckyMoneyHKConfigManager", "save config exp, " + e17.getLocalizedMessage(), null);
            }
            this.f801i = x0Var.f136965p;
        }
    }

    public f(String str) {
        this.f800h = 2;
        m2.j("MicroMsg.NetSceneLuckyMoneyGetConfigHK", "request 2", null);
        HashMap map = new HashMap();
        map.put(oa.b.CURRENCY, "2");
        if (!x8.K0(str) && d3.E4(str)) {
            map.put("chatroomUserCnt", ((hw.a) ((i) n0.c(i.class))).aa(str) + "");
        }
        setRequestData(map);
    }
}
