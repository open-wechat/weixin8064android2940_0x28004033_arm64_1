package com.tencent.mm.plugin.luckymoney.model;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.Show261AlertEvent;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.mn3;
import wq4.nh5;
import wq4.nn3;

/* loaded from: classes10.dex */
public abstract class b5 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f136533d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.o f136534e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.wallet_core.model.p0 f136535f;

    /* renamed from: g, reason: collision with root package name */
    public a5 f136536g;

    public abstract String K();

    public int L() {
        return -1;
    }

    public void M(int i16, JSONObject jSONObject) {
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f136533d = u0Var;
        a5 a5Var = this.f136536g;
        if (a5Var == null || !a5Var.a()) {
            return dispatch(sVar, this.f136534e, this);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", "do fack response: %s", K());
        return this.f136536g.b(this.f136534e, this);
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public int getCgicmdForKV() {
        return L();
    }

    public boolean isJumpRemind() {
        return this.f136535f != null;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) throws JSONException {
        String string;
        int i19;
        int i26;
        JSONObject jSONObject;
        int i27;
        int i28;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", "Cmd : " + L() + ", errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        nn3 nn3Var = (nn3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            int i29 = nn3Var.f405825e;
            String strF = yy0.j1.f(nn3Var.f405824d);
            int i36 = 1000;
            if (i29 != 0 || x8.K0(strF)) {
                string = nn3Var.f405826f;
                i26 = 2;
            } else {
                int i37 = nn3Var.f405828h;
                try {
                    jSONObject = new JSONObject(strF);
                    if (!jSONObject.has("retcode") || !jSONObject.has("retmsg")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", v0Var.getUri() + " no retcode,retmsg", null);
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.y(1698, 11);
                    }
                    i27 = jSONObject.getInt("retcode");
                    string = nn3Var.f405829i;
                    if (x8.K0(string)) {
                        string = jSONObject.optString("retmsg");
                    }
                    this.f136535f = com.tencent.mm.wallet_core.model.p0.c(jSONObject);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.NetSceneLuckyMoneyBase", e16, "", new Object[0]);
                    string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kkk);
                    i26 = 2;
                }
                if (jSONObject.has("showmess") && i27 != 268502454) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", "has alert item", null);
                    rf4.a aVarO = u5.O(null, jSONObject);
                    Show261AlertEvent show261AlertEvent = new Show261AlertEvent();
                    show261AlertEvent.f52123g.f213875a = aVarO;
                    show261AlertEvent.e();
                } else if (i27 == 0 && i37 == 0) {
                    onGYNetEnd(i27, string, jSONObject);
                } else {
                    M(i27, jSONObject);
                    i28 = i37 == 0 ? -1000 : i37;
                    i26 = i28;
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", "Cmd : " + L() + ", tenpayErrType : " + i37 + ", resp = " + strF, null);
                }
                i36 = i17;
                i28 = i18;
                string = str;
                i26 = i28;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", "Cmd : " + L() + ", tenpayErrType : " + i37 + ", resp = " + strF, null);
            }
            i19 = i36;
        } else {
            Map mapC = da.c(str, "e", null);
            string = mapC != null ? (String) mapC.get(".e.Content") : com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.kkk);
            i19 = i17;
            i26 = i18;
        }
        if (i19 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.NetSceneLuckyMoneyBase", "Cmd : " + L() + ", errType = " + i19 + ", errCode = " + i26 + ", errMsg = " + string, null);
        }
        this.f136533d.onSceneEnd(i19, i26, string, this);
    }

    public abstract void onGYNetEnd(int i16, String str, JSONObject jSONObject);

    public void setRequestData(Map map) {
        if (map == null) {
            map = new HashMap();
        }
        String strS = nt0.w1.s();
        rg0.j1.i();
        com.tencent.mm.storage.d3 d3VarN = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).fa().n(strS, true);
        if (d3VarN != null) {
            map.put("province", d3VarN.x3());
            map.put("city", d3VarN.v3());
        }
        if (this.f136534e == null) {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66574a = new mn3();
            lVar.f66575b = new nn3();
            lVar.f66576c = K();
            lVar.f66577d = getType();
            lVar.f66578e = 0;
            lVar.f66579f = 0;
            com.tencent.mm.modelbase.o oVarA = lVar.a();
            this.f136534e = oVarA;
            oVarA.setIsUserCmd(true);
        }
        mn3 mn3Var = (mn3) this.f136534e.f66620a.f66594a;
        mn3Var.f405045d = L();
        mn3Var.f405046e = 1;
        Object[] array = map.keySet().toArray();
        Arrays.sort(array);
        StringBuilder sb6 = new StringBuilder();
        boolean z16 = false;
        for (Object obj : array) {
            String str = (String) map.get(obj);
            if (!x8.K0(str)) {
                if (z16) {
                    sb6.append("&");
                }
                sb6.append(obj);
                sb6.append("=");
                sb6.append(str);
                z16 = true;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.NetSceneLuckyMoneyBase", "Cmd : " + mn3Var.f405045d + ", req = " + sb6.toString(), null);
        byte[] bytes = sb6.toString().getBytes();
        nh5 nh5Var = new nh5();
        nh5Var.d(bytes);
        mn3Var.f405047f = nh5Var;
    }
}
