package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.c73;
import wq4.d73;
import wq4.jm4;
import wq4.km4;

/* loaded from: classes2.dex */
public class l extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public final o f387138d;

    /* renamed from: e, reason: collision with root package name */
    public u0 f387139e;

    /* renamed from: f, reason: collision with root package name */
    public String f387140f;

    public l(String str, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new c73();
        lVar.f66575b = new d73();
        lVar.f66576c = "/cgi-bin/mmgame-bin/getgamecanvasinfo";
        lVar.f66577d = 1337;
        o oVarA = lVar.a();
        this.f387138d = oVarA;
        c73 c73Var = (c73) oVarA.f66620a.f66594a;
        c73Var.f396206d = str;
        c73Var.f396207e = str2;
        c73Var.f396208f = str3;
        m2.j("MicroMsg.NetSceneLandingPagesDynamicUpdate", "Req: shareType:" + str2 + " sharedAppId :" + str, null);
    }

    public String K() {
        SnsMethodCalculate.markStartTimeMs("getJsonString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        String str = this.f387140f;
        SnsMethodCalculate.markEndTimeMs("getJsonString", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        return str;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        this.f387139e = u0Var;
        int iDispatch = dispatch(sVar, this.f387138d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        int i16 = this.f387138d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
        m2.j("MicroMsg.NetSceneLandingPagesDynamicUpdate", "netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str + " sceneType: " + getType(), null);
        if (getType() == 1337) {
            this.f387140f = ((d73) ((o) v0Var).f66621b.f66604a).f397206d;
        } else if (getType() == 2721) {
            this.f387140f = ((km4) ((o) v0Var).f66621b.f66604a).f403257d;
        }
        this.f387139e.onSceneEnd(i17, i18, str, this);
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneLandingPagesDynamicUpdate");
    }

    public l(String str) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new jm4();
        lVar.f66575b = new km4();
        lVar.f66576c = "/cgi-bin/mmux-bin/wxaapp/mmuxwxa_officialsync";
        lVar.f66577d = 2721;
        o oVarA = lVar.a();
        this.f387138d = oVarA;
        ((jm4) oVarA.f66620a.f66594a).f402538d = str;
        m2.j("MicroMsg.NetSceneLandingPagesDynamicUpdate", "Req: syncBuffer:" + str, null);
    }
}
