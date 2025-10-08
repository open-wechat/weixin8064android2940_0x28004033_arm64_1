package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.l55;
import wq4.m55;

/* loaded from: classes2.dex */
public class d extends n1 implements l0 {

    /* renamed from: d */
    public final o f387120d;

    /* renamed from: e */
    public u0 f387121e;

    public d(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new l55();
        lVar.f66575b = new m55();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/query_ad_redpkt_state";
        lVar.f66577d = 2944;
        o oVarA = lVar.a();
        this.f387120d = oVarA;
        ((l55) oVarA.f66620a.f66594a).f403781d = str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetHbCoverState");
        this.f387121e = u0Var;
        int iDispatch = dispatch(sVar, this.f387120d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetHbCoverState");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetHbCoverState");
        int i16 = this.f387120d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetHbCoverState");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetHbCoverState");
        m2.j("NetSceneAdGetHbCoverState", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        u0 u0Var = this.f387121e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetHbCoverState");
    }
}
