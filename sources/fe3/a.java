package fe3;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.RevokePatActionReportStruct;
import com.tencent.mm.modelbase.l;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import de3.j;
import nt0.w1;
import rg0.j1;
import wq4.kg5;
import wq4.lg5;

/* loaded from: classes7.dex */
public class a extends n1 implements l0 {

    /* renamed from: d */
    public final o f228401d;

    /* renamed from: e */
    public u0 f228402e;

    /* renamed from: f */
    public RevokePatActionReportStruct f228403f;

    /* renamed from: g */
    public final long f228404g;

    /* renamed from: h */
    public final long f228405h;

    /* renamed from: i */
    public final String f228406i;

    public a(String str, long j16, long j17, long j18, String str2) {
        Object objL = j1.u().d().l(290818, 0);
        int iO = objL != null ? x8.O(objL.toString(), 0) : 0;
        l lVar = new l();
        lVar.f66574a = new kg5();
        lVar.f66575b = new lg5();
        lVar.f66576c = "/cgi-bin/micromsg-bin/revokemsg";
        lVar.f66577d = 594;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        this.f228404g = j16;
        this.f228405h = j17;
        this.f228406i = str2;
        o oVarA = lVar.a();
        this.f228401d = oVarA;
        kg5 kg5Var = (kg5) oVarA.f66620a.f66594a;
        kg5Var.f403097d = str;
        kg5Var.f403098e = 0;
        kg5Var.f403100g = 0;
        kg5Var.f403104n = j17;
        kg5Var.f403099f = (int) (j18 / 1000);
        kg5Var.f403101h = w1.s();
        kg5Var.f403102i = str2;
        kg5Var.f403103m = iO;
        m2.j("MicroMsg.NetSceneRevokePatMsg", "clientMsgId:%s,newClientMsgId:%d,svrMsgId:%d,createTime:%d,fromUserName:%s,toUserName:%s,indexOfRequest:%d", kg5Var.f403097d, Integer.valueOf(kg5Var.f403098e), Integer.valueOf(kg5Var.f403100g), Integer.valueOf(kg5Var.f403099f), kg5Var.f403101h, kg5Var.f403102i, Integer.valueOf(kg5Var.f403103m));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f228402e = u0Var;
        return dispatch(sVar, this.f228401d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 594;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneRevokePatMsg", "onGYNetEnd errType %d, errCode %d, errMsg %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 == 0 && i18 == 0) {
            ((ce3.l) ((j) n0.c(j.class))).da(this.f228404g, this.f228405h, this.f228406i);
            Object objL = j1.u().d().l(290818, 0);
            j1.u().d().w(290818, Integer.valueOf((objL != null ? x8.O(objL.toString(), 0) : 0) + 1));
            RevokePatActionReportStruct revokePatActionReportStruct = this.f228403f;
            if (revokePatActionReportStruct != null) {
                revokePatActionReportStruct.f57096l = 2;
                revokePatActionReportStruct.k();
                RevokePatActionReportStruct struct = this.f228403f;
                kotlin.jvm.internal.o.g(struct, "struct");
                struct.o();
            }
        } else {
            RevokePatActionReportStruct revokePatActionReportStruct2 = this.f228403f;
            if (revokePatActionReportStruct2 != null) {
                revokePatActionReportStruct2.f57096l = 1;
                revokePatActionReportStruct2.k();
                RevokePatActionReportStruct struct2 = this.f228403f;
                kotlin.jvm.internal.o.g(struct2, "struct");
                struct2.o();
            }
        }
        this.f228402e.onSceneEnd(i17, i18, str, this);
    }
}
