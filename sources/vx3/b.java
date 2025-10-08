package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a0;
import wq4.wv;
import wq4.xv;

/* loaded from: classes4.dex */
public class b extends n1 implements l0 {

    /* renamed from: d */
    public final o f387116d;

    /* renamed from: e */
    public u0 f387117e;

    public b(String str, String str2, String str3, boolean z16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wv();
        lVar.f66575b = new xv();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/channelpkginfo";
        lVar.f66577d = 1210;
        o oVarA = lVar.a();
        this.f387116d = oVarA;
        wv wvVar = (wv) oVarA.f66620a.f66594a;
        wvVar.f413764h = str;
        wvVar.f413761e = str3;
        wvVar.f413760d = str2;
        wvVar.f413762f = a0.c();
        wvVar.f413763g = z16 ? 1 : 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdChannelPkgInfo");
        this.f387117e = u0Var;
        int iDispatch = dispatch(sVar, this.f387116d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdChannelPkgInfo");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdChannelPkgInfo");
        int i16 = this.f387116d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdChannelPkgInfo");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdChannelPkgInfo");
        u0 u0Var = this.f387117e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneAdChannelPkgInfo");
    }
}
