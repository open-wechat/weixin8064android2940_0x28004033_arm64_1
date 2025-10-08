package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.j2;
import wq4.k2;

/* loaded from: classes4.dex */
public class a extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387114d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387115e;

    public a(String str, String str2, String str3, int i16, String str4, String str5, long j16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new j2();
        lVar.f66575b = new k2();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/ad_anti_abuse";
        lVar.f66577d = 4679;
        o oVarA = lVar.a();
        this.f387114d = oVarA;
        j2 j2Var = (j2) oVarA.f66620a.f66594a;
        j2Var.f402039d = str == null ? "" : str;
        j2Var.f402043h = str2 == null ? "" : str2;
        j2Var.f402040e = str3 == null ? "" : str3;
        j2Var.f402041f = i16;
        j2Var.f402042g = str4 == null ? "" : str4;
        j2Var.f402044i = str5 == null ? "" : str5;
        j2Var.f402045m = j16;
        m2.j("NetSceneAdAntiAbuse", "NetSceneAdAntiAbuse, canvasId=" + str + ", pageId=" + str2 + ", scene=" + i16 + ", uxInfo=" + str3 + ", localTime= " + j16, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdAntiAbuse");
        this.f387115e = u0Var;
        int iDispatch = dispatch(sVar, this.f387114d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdAntiAbuse");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdAntiAbuse");
        int i16 = this.f387114d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdAntiAbuse");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdAntiAbuse");
        m2.j("NetSceneAdAntiAbuse", "NetSceneAdAntiAbuse, errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        u0 u0Var = this.f387115e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdAntiAbuse");
    }
}
