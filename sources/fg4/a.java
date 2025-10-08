package fg4;

import com.tencent.mm.R;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.model.d1;
import wq4.mu4;
import wq4.nu4;

/* loaded from: classes4.dex */
public class a extends d1 {

    /* renamed from: d */
    public u0 f229210d;

    /* renamed from: e */
    public final o f229211e;

    /* renamed from: f */
    public String f229212f;

    /* renamed from: g */
    public String f229213g;

    public a(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i16, String str9) {
        l lVar = new l();
        lVar.f66574a = new mu4();
        lVar.f66575b = new nu4();
        lVar.f66576c = "/cgi-bin/mmpay-bin/payibggenprepay";
        lVar.f66577d = 1563;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f229211e = oVarA;
        mu4 mu4Var = (mu4) oVarA.f66620a.f66594a;
        mu4Var.f405169d = str;
        mu4Var.f405172g = str4;
        mu4Var.f405170e = str2;
        mu4Var.f405173h = str5;
        mu4Var.f405174i = str6;
        mu4Var.f405171f = str3;
        mu4Var.f405175m = str7;
        mu4Var.f405176n = str8;
        mu4Var.f405177o = i16;
        String.format("appid:%s,packageExt:%s,nonceStr:%s,paySignature:%s,signtype:%s,timeStamp:%s,url:%s,bizUsername:%s,", str, str4, str2, str5, str6, str3, str7, str8);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f229210d = u0Var;
        return dispatch(sVar, this.f229211e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1563;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneIbgPayGenPrepay", "hy: gen ibg prepay raw net errType: %d, errCode: %d, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        nu4 nu4Var = (nu4) ((o) v0Var).f66621b.f66604a;
        if (i17 == 0 && i18 == 0) {
            m2.j("MicroMsg.NetSceneIbgPayGenPrepay", "hy: gen ibg prepay jump url. biz_errcode: %d, biz_errmsg: %s", Integer.valueOf(nu4Var.f406027g), nu4Var.f406028h);
            str = nu4Var.f406028h;
            i18 = nu4Var.f406027g;
            this.f229212f = nu4Var.f406025e;
            this.f229213g = nu4Var.f406029i;
        } else {
            m2.e("MicroMsg.NetSceneIbgPayGenPrepay", "hy: gen ibg prepay jump url failed", null);
            this.f229212f = null;
        }
        if (x8.K0(str)) {
            str = a3.f181960a.getString(R.string.kkk);
        }
        this.f229210d.onSceneEnd(i17, i18, str, this);
    }
}
