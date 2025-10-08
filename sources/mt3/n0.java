package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.oe3;
import wq4.pe3;

/* loaded from: classes4.dex */
public class n0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public final com.tencent.mm.modelbase.o f306750d;

    /* renamed from: e */
    public com.tencent.mm.modelbase.u0 f306751e;

    public n0(int i16, String str, String str2, String str3, String str4, int i17, int i18, int i19) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new oe3();
        lVar.f66575b = new pe3();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/get_sns_ad_metric";
        lVar.f66577d = 4342;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f306750d = oVarA;
        oe3 oe3Var = (oe3) oVarA.f66620a.f66594a;
        oe3Var.f406512d = i16;
        oe3Var.f406513e = str;
        oe3Var.f406514f = str2;
        oe3Var.f406515g = str3;
        oe3Var.f406516h = str4;
        oe3Var.f406517i = i17;
        oe3Var.f406518m = i18;
        oe3Var.f406519n = i19;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.model.NetSceneDynamicAdDataUpdate");
        this.f306751e = u0Var;
        int iDispatch = dispatch(sVar, this.f306750d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.ad.model.NetSceneDynamicAdDataUpdate");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.ad.model.NetSceneDynamicAdDataUpdate");
        int i16 = this.f306750d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.ad.model.NetSceneDynamicAdDataUpdate");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.model.NetSceneDynamicAdDataUpdate");
        m2.j("NetSceneDynamicAdDataUpdate", "errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        com.tencent.mm.modelbase.u0 u0Var = this.f306751e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.model.NetSceneDynamicAdDataUpdate");
    }
}
