package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.wf3;
import wq4.xf3;

/* loaded from: classes4.dex */
public class f extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387124d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387125e;

    public f(String str, String str2, int i16, String str3, String str4, String str5) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wf3();
        lVar.f66575b = new xf3();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/get_twist_adcard";
        lVar.f66577d = 4729;
        o oVarA = lVar.a();
        this.f387124d = oVarA;
        wf3 wf3Var = (wf3) oVarA.f66620a.f66594a;
        wf3Var.f413327d = str;
        wf3Var.f413329f = str2;
        wf3Var.f413328e = i16;
        wf3Var.f413330g = str3;
        wf3Var.f413332i = str4;
        wf3Var.f413331h = str5;
        m2.j("NetSceneAdGetTwistCard", "snsId=" + str2 + ", scene=" + i16 + ", canvasId=" + str3 + ", pageId=" + str4 + ", uxInfo=" + str + ", extra=" + str5, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCard");
        this.f387125e = u0Var;
        int iDispatch = dispatch(sVar, this.f387124d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCard");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCard");
        int i16 = this.f387124d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCard");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCard");
        m2.j("NetSceneAdGetTwistCard", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        u0 u0Var = this.f387125e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCard");
    }
}
