package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.nl0;
import wq4.ol0;

/* loaded from: classes2.dex */
public class k extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387135d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387136e;

    /* renamed from: f, reason: collision with root package name */
    public final String f387137f;

    public k(String str) {
        this.f387137f = "";
        this.f387137f = str;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nl0();
        lVar.f66575b = new ol0();
        lVar.f66576c = "/cgi-bin/mmux-bin/wxaapp/mmuxwxa_favofficialitem";
        lVar.f66577d = 2874;
        o oVarA = lVar.a();
        this.f387135d = oVarA;
        ((nl0) oVarA.f66620a.f66594a).f405737d = str;
        m2.j("MicroMsg.NetSceneFavOfficialItem", "Req: item_buff[%s]", str);
    }

    public String K() {
        SnsMethodCalculate.markStartTimeMs("getItemBuff", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        String str = this.f387137f;
        if (str == null) {
            str = "";
        }
        SnsMethodCalculate.markEndTimeMs("getItemBuff", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        return str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        this.f387136e = u0Var;
        int iDispatch = dispatch(sVar, this.f387135d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        return 2874;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
        m2.j("MicroMsg.NetSceneFavOfficialItem", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        this.f387136e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneFavOfficialItem");
    }
}
