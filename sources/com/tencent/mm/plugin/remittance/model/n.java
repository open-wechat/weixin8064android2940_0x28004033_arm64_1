package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.an;
import wq4.bn;
import wq4.cn;
import wq4.mm0;
import wq4.nm0;

/* loaded from: classes10.dex */
public class n extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147591d;

    /* renamed from: e, reason: collision with root package name */
    public cn f147592e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147593f;

    /* renamed from: g, reason: collision with root package name */
    public e f147594g;

    /* renamed from: h, reason: collision with root package name */
    public final f f147595h;

    /* renamed from: m, reason: collision with root package name */
    public final String f147597m;

    /* renamed from: o, reason: collision with root package name */
    public final int f147599o;

    /* renamed from: i, reason: collision with root package name */
    public boolean f147596i = false;

    /* renamed from: n, reason: collision with root package name */
    public boolean f147598n = false;

    public n(m mVar, e eVar, f fVar) {
        this.f147597m = "";
        this.f147599o = 0;
        this.f147597m = System.currentTimeMillis() + "" + mVar.f147573b;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        this.f147599o = mVar.f147573b;
        lVar.f66574a = new bn();
        lVar.f66575b = new cn();
        lVar.f66577d = 2677;
        lVar.f66576c = "/cgi-bin/mmpay-bin/busif2fgetfavor";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147591d = oVarA;
        bn bnVar = (bn) oVarA.f66620a.f66594a;
        bnVar.f395744d = mVar.f147573b;
        bnVar.f395745e = mVar.f147574c;
        bnVar.f395746f = mVar.f147575d;
        bnVar.f395747g = mVar.f147576e;
        bnVar.f395748h = mVar.f147577f;
        bnVar.f395749i = mVar.f147578g;
        bnVar.f395750m = mVar.f147579h;
        bnVar.f395751n = mVar.f147580i;
        bnVar.f395752o = mVar.f147581j;
        bnVar.f395753p = mVar.f147582k;
        bnVar.f395754q = mVar.f147572a;
        bnVar.f395755r = mVar.f147583l;
        this.f147594g = eVar;
        this.f147595h = fVar;
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(String.format("request.amount %s", Integer.valueOf(bnVar.f395744d)));
        stringBuffer.append(String.format("request.channel %s", Integer.valueOf(bnVar.f395745e)));
        stringBuffer.append(String.format("request.scan_scene %s", Integer.valueOf(bnVar.f395746f)));
        stringBuffer.append(String.format("request.receiver_desc %s", bnVar.f395747g));
        stringBuffer.append(String.format("request.mch_name %s", bnVar.f395748h));
        stringBuffer.append(String.format("request.favor_req_sign %s", bnVar.f395749i));
        stringBuffer.append(String.format("request.receiver_openid %s", bnVar.f395750m));
        stringBuffer.append(String.format("request.receiver_username %s", bnVar.f395751n));
        stringBuffer.append(String.format("request.favor_req_extend %s", bnVar.f395752o));
        stringBuffer.append(String.format("request.fail_click_cell %s", Integer.valueOf(bnVar.f395753p)));
        m2.j("MicroMsg.NetSceneBusiF2fGetFavor", "NetSceneBusiF2fGetFavor req %s", stringBuffer.toString());
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147593f = u0Var;
        return dispatch(sVar, this.f147591d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2677;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) throws JSONException {
        JSONObject jSONObject;
        JSONArray jSONArray;
        m2.j("MicroMsg.NetSceneBusiF2fGetFavor", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        cn cnVar = (cn) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147592e = cnVar;
        Object[] objArr = new Object[3];
        objArr[0] = Integer.valueOf(cnVar.f396578d);
        cn cnVar2 = this.f147592e;
        objArr[1] = cnVar2.f396579e;
        an anVar = cnVar2.f396580f;
        if (anVar == null) {
            jSONObject = new JSONObject();
        } else {
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("favor_info_list", a.a(anVar.f394907d, new nm0()));
                LinkedList linkedList = anVar.f394908e;
                new mm0();
                if (linkedList == null) {
                    jSONArray = new JSONArray();
                } else {
                    JSONArray jSONArray2 = new JSONArray();
                    try {
                        Iterator it = linkedList.iterator();
                        int i19 = 0;
                        while (it.hasNext()) {
                            jSONArray2.put(i19, a.c((mm0) it.next()));
                            i19++;
                        }
                    } catch (Exception e16) {
                        m2.n("MicroMsg.BusiF2FFavorHelper", e16, "", new Object[0]);
                    }
                    jSONArray = jSONArray2;
                }
                jSONObject2.put("favor_compose_result_list", jSONArray);
                jSONObject2.put("default_fav_compose_id", anVar.f394909f);
                jSONObject2.put("favor_resp_sign", anVar.f394910g);
                jSONObject2.put("no_compose_wording", anVar.f394911h);
            } catch (Exception e17) {
                m2.n("MicroMsg.BusiF2FFavorHelper", e17, "", new Object[0]);
            }
            jSONObject = jSONObject2;
        }
        objArr[2] = jSONObject;
        m2.j("MicroMsg.NetSceneBusiF2fGetFavor", "ret_code: %s, ret_msg: %s favor_comm_resp : %s", objArr);
        com.tencent.mm.modelbase.u0 u0Var = this.f147593f;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
