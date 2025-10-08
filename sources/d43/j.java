package d43;

import bv4.n0;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.wallet_core.model.mall.MallNews;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import pb0.a3;
import rg0.j1;
import wq4.gb3;
import wq4.hb3;
import wq4.oh5;

/* loaded from: classes4.dex */
public class j extends d1 {

    /* renamed from: d, reason: collision with root package name */
    public ArrayList f208111d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f208112e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f208113f;

    /* renamed from: g, reason: collision with root package name */
    public final int f208114g;

    public j(int i16, String str, int i17) {
        this(i16, str, null, null, i17);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f208112e = u0Var;
        return dispatch(sVar, this.f208113f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneGetPayFunctionList", "errCode " + i18 + ", errMsg " + str, null);
        if (i17 == 0 && i18 == 0) {
            hb3 hb3Var = (hb3) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
            m2.j("MicroMsg.NetSceneGetPayFunctionList", "resp.PayFunctionList wallet_regionL " + this.f208114g + " " + hb3Var.f400703d, null);
            try {
                if (!x8.K0(hb3Var.f400703d)) {
                    JSONObject jSONObject = new JSONObject(hb3Var.f400703d);
                    String strOptString = jSONObject.optString("pay_func_list");
                    this.f208111d = sf4.d.h(new JSONArray(strOptString));
                    String strOptString2 = jSONObject.optString("global_activity_list");
                    String strOptString3 = jSONObject.optString("pay_banner_list");
                    String strOptString4 = jSONObject.optString("type_info_list");
                    a3 a3Var = (a3) n0.c(a3.class);
                    a3Var.getClass();
                    if (!j1.a()) {
                        throw new nt0.c();
                    }
                    ((uf4.f) a3Var.f326232p.a()).x0(this.f208114g, strOptString, strOptString2, strOptString3, strOptString4, hb3Var.f400706g);
                    r.aa().f208129d.clear();
                }
            } catch (JSONException e16) {
                m2.n("MicroMsg.NetSceneGetPayFunctionList", e16, "", new Object[0]);
            }
        }
        this.f208112e.onSceneEnd(i17, i18, str, this);
    }

    public j(int i16, String str, String str2, String str3, String str4, int i17) {
        this(i16, str, str3, String.format("appid=%s&funcid=%s&url=%s", str2, str3, URLEncoder.encode(str4, KindaConfigCacheStg.SAVE_CHARSET).toString()), i17);
    }

    public j(int i16, String str, String str2, String str3, int i17) {
        ArrayList<String> arrayList = null;
        this.f208111d = null;
        this.f208114g = 0;
        this.f208114g = i16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new gb3();
        lVar.f66575b = new hb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpayfunctionlist";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.bio.face.h.CTRL_INDEX;
        lVar.f66578e = 227;
        lVar.f66579f = 1000000227;
        lVar.f66588o = 1;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f208113f = oVarA;
        gb3 gb3Var = (gb3) oVarA.f66620a.f66594a;
        gb3Var.f399751d = str;
        LinkedList linkedList = new LinkedList();
        if (!x8.K0(str2)) {
            MallNews mallNews = (MallNews) ((HashMap) sf4.f.b().f355721a).get(str2);
            if (mallNews != null && !x8.K0(mallNews.f169805h)) {
                arrayList = new ArrayList();
                arrayList.add(mallNews.f169805h);
            }
        } else {
            sf4.f fVarB = sf4.f.b();
            fVarB.getClass();
            arrayList = new ArrayList();
            for (MallNews mallNews2 : ((HashMap) fVarB.f355721a).values()) {
                if (!x8.K0(mallNews2.f169805h)) {
                    arrayList.add(mallNews2.f169805h);
                }
            }
            arrayList.size();
        }
        if (arrayList != null && arrayList.size() > 0) {
            String str4 = "";
            for (String str5 : arrayList) {
                oh5 oh5Var = new oh5();
                oh5Var.c(str5);
                linkedList.add(oh5Var);
                str4 = str4 + "; + " + str5;
            }
        }
        gb3Var.f399753f = linkedList;
        gb3Var.f399752e = linkedList.size();
        if (x8.K0(str3)) {
            gb3Var.f399754g = String.format("tpa_country=%s", Integer.valueOf(i16));
        } else {
            gb3Var.f399754g = String.format("%s&tpa_country=%s", str3, Integer.valueOf(i16));
        }
        gb3Var.f399755h = i17;
    }
}
