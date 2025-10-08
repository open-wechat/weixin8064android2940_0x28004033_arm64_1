package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.yf3;
import wq4.zf3;

/* loaded from: classes4.dex */
public class g extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387126d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387127e;

    public g(String str, int i16, String str2, String str3, String str4, int i17) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new yf3();
        lVar.f66575b = new zf3();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/get_twist_card_status";
        lVar.f66577d = 4689;
        lVar.f66582i = 5000;
        o oVarA = lVar.a();
        this.f387126d = oVarA;
        yf3 yf3Var = (yf3) oVarA.f66620a.f66594a;
        yf3Var.f415141d = str;
        yf3Var.f415142e = i16;
        yf3Var.f415146i = str2;
        yf3Var.f415143f = str3;
        yf3Var.f415144g = 0;
        yf3Var.f415145h = str4;
        yf3Var.f415147m = i17;
        m2.j("NetSceneAdGetTwistCardStatus", "scene=" + i16 + ", canvasId=" + str2 + ", cardId=" + str3 + ", giveCardId=" + str4 + ", uxInfo=" + str + ", opType=" + i17, null);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        this.f387127e = u0Var;
        int iDispatch = dispatch(sVar, this.f387126d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        int i16 = this.f387126d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
        m2.j("NetSceneAdGetTwistCardStatus", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        u0 u0Var = this.f387127e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetTwistCardStatus");
    }
}
