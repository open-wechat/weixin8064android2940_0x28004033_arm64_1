package ih3;

import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.recharge.model.MallRechargeProduct;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.k83;
import wq4.l83;

/* loaded from: classes8.dex */
public class e extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f270058d;

    /* renamed from: e, reason: collision with root package name */
    public final o f270059e;

    /* renamed from: h, reason: collision with root package name */
    public final String f270062h;

    /* renamed from: m, reason: collision with root package name */
    public final int f270064m;

    /* renamed from: n, reason: collision with root package name */
    public final String f270065n;

    /* renamed from: o, reason: collision with root package name */
    public final String f270066o;

    /* renamed from: f, reason: collision with root package name */
    public MallRechargeProduct f270060f = null;

    /* renamed from: g, reason: collision with root package name */
    public List f270061g = null;

    /* renamed from: i, reason: collision with root package name */
    public String f270063i = null;

    public e(int i16, String str, String str2, String str3, String str4, String str5) {
        this.f270062h = str;
        this.f270064m = i16;
        this.f270065n = str5;
        this.f270066o = str2;
        l lVar = new l();
        lVar.f66574a = new k83();
        lVar.f66575b = new l83();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getlatestpayproductinfo";
        lVar.f66577d = com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX;
        lVar.f66578e = 229;
        lVar.f66579f = 1000000229;
        o oVarA = lVar.a();
        this.f270059e = oVarA;
        k83 k83Var = (k83) oVarA.f66620a.f66594a;
        k83Var.f402970d = str;
        k83Var.f402972f = str3;
        k83Var.f402971e = str2;
        k83Var.f402973g = str4;
        k83Var.f402974h = sf4.f.b().c(str);
        String.format("funcId:%s, appId:%s, productId:%s, remark:%s", str, str3, str2, str4);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f270058d = u0Var;
        return dispatch(sVar, this.f270059e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return com.tencent.mm.plugin.appbrand.jsapi.storage.l.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        String[] strArrSplit;
        l83 l83Var = (l83) ((o) v0Var).f66621b.f66604a;
        String str2 = l83Var.f403842g;
        this.f270063i = "";
        if (!x8.K0(str2) && (strArrSplit = str2.split("&")) != null && strArrSplit.length > 0) {
            boolean z16 = true;
            for (String str3 : strArrSplit) {
                String[] strArrSplit2 = str3.split("=");
                if (strArrSplit2.length == 2) {
                    if (z16) {
                        z16 = false;
                    } else {
                        this.f270063i += " ";
                    }
                    this.f270063i += strArrSplit2[1];
                }
            }
        }
        boolean zK0 = x8.K0(l83Var.f403845m);
        String str4 = this.f270062h;
        if (!zK0) {
            try {
                this.f270061g = b.d(str4, new JSONObject(l83Var.f403845m).optJSONArray("product_info"));
            } catch (JSONException e16) {
                m2.n("MicroMsg.NetSceneGetLatestPayProductInfo", e16, "", new Object[0]);
            }
        }
        if (i17 == 0 && i18 == 0) {
            String str5 = l83Var.f403839d;
            if (!x8.K0(str5)) {
                try {
                    MallRechargeProduct mallRechargeProductC = b.c(str4, new JSONObject(str5));
                    this.f270060f = mallRechargeProductC;
                    mallRechargeProductC.f145858h = this.f270063i;
                } catch (JSONException e17) {
                    m2.n("MicroMsg.NetSceneGetLatestPayProductInfo", e17, "", new Object[0]);
                }
            }
        }
        String.format("OutErrCode : %d ,OutErrMsg : %s , WxErrCode : %d , WxErrMsg : %s", Integer.valueOf(l83Var.f403840e), l83Var.f403841f, Integer.valueOf(l83Var.f403843h), l83Var.f403844i);
        if (i18 == 0 && (i18 = l83Var.f403843h) == 0) {
            i18 = l83Var.f403840e;
        }
        if (x8.K0(str)) {
            str = !x8.K0(l83Var.f403844i) ? l83Var.f403844i : l83Var.f403841f;
        }
        this.f270058d.onSceneEnd(i17, i18, str, this);
    }
}
