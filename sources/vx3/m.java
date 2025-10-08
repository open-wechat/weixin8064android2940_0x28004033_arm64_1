package vx3;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.rtmp.TXLiveConstants;
import wq4.nc3;
import wq4.oc3;

/* loaded from: classes4.dex */
public class m extends n1 implements l0 {

    /* renamed from: d */
    public final o f387141d;

    /* renamed from: e */
    public u0 f387142e;

    public m(String str, String str2, String str3, String str4, String str5, String str6) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new nc3();
        lVar.f66575b = new oc3();
        lVar.f66576c = "/cgi-bin/mmoc-bin/adplayinfo/get_qywx_qrcode";
        lVar.f66577d = TXLiveConstants.PUSH_EVT_ROOM_IN_FAILED;
        o oVarA = lVar.a();
        this.f387141d = oVarA;
        nc3 nc3Var = (nc3) oVarA.f66620a.f66594a;
        nc3Var.f405576d = str;
        nc3Var.f405577e = str2;
        nc3Var.f405578f = str3;
        nc3Var.f405579g = str4;
        nc3Var.f405580h = str5;
        nc3Var.f405581i = str6;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        SnsMethodCalculate.markStartTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneUpdateQrUrl");
        this.f387142e = u0Var;
        int iDispatch = dispatch(sVar, this.f387141d, this);
        SnsMethodCalculate.markEndTimeMs("doScene", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneUpdateQrUrl");
        return iDispatch;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        SnsMethodCalculate.markStartTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneUpdateQrUrl");
        int i16 = this.f387141d.f66623d;
        SnsMethodCalculate.markEndTimeMs("getType", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneUpdateQrUrl");
        return i16;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneUpdateQrUrl");
        m2.j("NetSceneUpdateQrUrl", "errType=" + i17 + ", errCode=" + i18 + ", errMsg=" + str, null);
        u0 u0Var = this.f387142e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.storage.AdLandingPagesStorage.AdLandingPageComponent.model.NetSceneUpdateQrUrl");
    }
}
