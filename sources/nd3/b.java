package nd3;

import android.text.TextUtils;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.plugin.wallet_core.model.Bankcard;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tenpay.ndk.CertUtil;
import me4.f1;
import rg0.j1;
import vn.w0;
import wq4.sp5;
import wq4.tp5;

/* loaded from: classes10.dex */
public final class b extends com.tencent.mm.modelbase.i {

    /* renamed from: n, reason: collision with root package name */
    public static boolean f310273n;

    /* renamed from: m, reason: collision with root package name */
    public final String f310274m;

    public b(String bindSerial, String bankType, int i16) {
        String str;
        kotlin.jvm.internal.o.g(bindSerial, "bindSerial");
        kotlin.jvm.internal.o.g(bankType, "bankType");
        this.f310274m = bindSerial;
        sp5 sp5Var = new sp5();
        String strMa = com.tencent.mm.plugin.offline.c0.da().ma(196617);
        String strE = pd3.l.e();
        String strMa2 = com.tencent.mm.plugin.offline.c0.da().ma(196628);
        strMa2 = TextUtils.isEmpty(strMa2) ? w0.k() : strMa2;
        String str2 = "" + (System.currentTimeMillis() / 1000);
        int iRandom = ((int) (Math.random() * 1000000)) + 1000000;
        if (TextUtils.isEmpty(strE)) {
            str = strMa2 + '&' + str2 + '&' + iRandom;
        } else {
            str = strMa2 + '&' + str2 + '&' + iRandom + '&' + strE;
        }
        com.tencent.mm.wallet_core.model.g.c().getClass();
        boolean z16 = x8.f182599a;
        c4.b(true);
        String strGenUserSig = CertUtil.getInstance().genUserSig(strMa, str);
        String str3 = (String) j1.u().d().m(y2.USERINFO_WALLET_OFFLINE_CODE_VER_STRING, null);
        int iB = com.tencent.mm.plugin.offline.c0.da().aa().b();
        sp5Var.f410081d = strMa;
        sp5Var.f410082e = str;
        sp5Var.f410083f = strGenUserSig;
        sp5Var.f410085h = bankType;
        sp5Var.f410084g = bindSerial;
        sp5Var.f410087m = str3 != null ? Integer.parseInt(str3) : 0;
        sp5Var.f410086i = i16;
        sp5Var.f410088n = iB;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = sp5Var;
        lVar.f66575b = new tp5();
        lVar.f66577d = 7140;
        lVar.f66576c = "/cgi-bin/mmpay-bin/offlinesetpayment";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66588o = 2;
        k(lVar.a());
        this.f66560i = true;
        m2.j("MicroMsg.CgiSetOfflinePayment", "do setpayment: " + bankType + ", " + bindSerial + ", " + iB, null);
    }

    @Override // com.tencent.mm.modelbase.i
    /* renamed from: g */
    public void v(int i16, int i17, String str, com.tencent.mm.protobuf.f fVar, n1 n1Var) {
        Bankcard bankcardF;
        tp5 tp5Var = (tp5) fVar;
        if (i16 == 0 && i17 == 0) {
            if ((tp5Var != null && tp5Var.f410925d == 0) && (bankcardF = f1.aa().da().f(this.f310274m)) != null) {
                pd3.e eVar = pd3.e.f326649a;
                String field_bindSerial = bankcardF.field_bindSerial;
                kotlin.jvm.internal.o.f(field_bindSerial, "field_bindSerial");
                pd3.c cVar = pd3.e.f326650b;
                if (cVar == null) {
                    kotlin.jvm.internal.o.o("sImpl");
                    throw null;
                }
                cVar.d(field_bindSerial);
            }
        }
        f310273n = false;
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        f310273n = true;
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }
}
