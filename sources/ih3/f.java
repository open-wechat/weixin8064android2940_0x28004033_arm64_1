package ih3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.appbrand.jsapi.la;
import com.tencent.mm.plugin.appbrand.jsapi.storage.e0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.ib3;
import wq4.jb3;

/* loaded from: classes2.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f270067d;

    /* renamed from: e, reason: collision with root package name */
    public final o f270068e;

    /* renamed from: f, reason: collision with root package name */
    public ArrayList f270069f = null;

    /* renamed from: g, reason: collision with root package name */
    public final String f270070g;

    /* renamed from: h, reason: collision with root package name */
    public String f270071h;

    /* renamed from: i, reason: collision with root package name */
    public String f270072i;

    /* renamed from: m, reason: collision with root package name */
    public String f270073m;

    /* renamed from: n, reason: collision with root package name */
    public String f270074n;

    public f(String str) {
        l lVar = new l();
        lVar.f66574a = new ib3();
        lVar.f66575b = new jb3();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getpayfunctionproductlist";
        lVar.f66577d = e0.CTRL_INDEX;
        lVar.f66578e = la.CTRL_INDEX;
        lVar.f66579f = 1000000228;
        o oVarA = lVar.a();
        this.f270068e = oVarA;
        ib3 ib3Var = (ib3) oVarA.f66620a.f66594a;
        this.f270070g = str;
        ib3Var.f401445d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f270067d = u0Var;
        return dispatch(sVar, this.f270068e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return e0.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        if (i17 == 0 && i18 == 0) {
            jb3 jb3Var = (jb3) ((o) v0Var).f66621b.f66604a;
            String str2 = jb3Var.f402241d;
            if (!x8.K0(str2)) {
                try {
                    this.f270069f = b.d(this.f270070g, new JSONObject(str2).getJSONArray("pay_product_list"));
                } catch (JSONException e16) {
                    m2.n("MicroMsg.NetSceneGetPayFunctionProductList", e16, "", new Object[0]);
                }
            }
            if (!x8.K0(jb3Var.f402242e)) {
                try {
                    JSONObject jSONObject = new JSONObject(jb3Var.f402242e);
                    this.f270071h = jSONObject.optString("balance_link");
                    this.f270073m = jSONObject.optString("recharge_link");
                    this.f270072i = jSONObject.optString("balance_wording");
                    this.f270074n = jSONObject.optString("recharge_wording");
                } catch (JSONException e17) {
                    m2.n("MicroMsg.NetSceneGetPayFunctionProductList", e17, "", new Object[0]);
                }
            }
        }
        this.f270067d.onSceneEnd(i17, i18, str, this);
    }
}
