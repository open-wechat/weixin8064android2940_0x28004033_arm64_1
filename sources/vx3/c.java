package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.bi3;
import wq4.ci3;

/* loaded from: classes2.dex */
public class c extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387118d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387119e;

    public c(String str, String str2) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new bi3();
        lVar.f66575b = new ci3();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/get_wx_user_name";
        lVar.f66577d = 4353;
        o oVarA = lVar.a();
        this.f387118d = oVarA;
        bi3 bi3Var = (bi3) oVarA.f66620a.f66594a;
        bi3Var.f395581d = str;
        bi3Var.f395582e = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetBtnPersonalUserName");
        this.f387119e = u0Var;
        int iDispatch = dispatch(sVar, this.f387118d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetBtnPersonalUserName");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetBtnPersonalUserName");
        int i16 = this.f387118d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetBtnPersonalUserName");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetBtnPersonalUserName");
        m2.j("NetSceneAdGetBtnPersonalUserName", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        u0 u0Var = this.f387119e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdGetBtnPersonalUserName");
    }
}
