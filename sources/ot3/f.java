package ot3;

import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes.dex */
public final class f implements l0 {

    /* renamed from: d */
    public final /* synthetic */ g f322339d;

    public f(g gVar) {
        this.f322339d = gVar;
    }

    @Override // com.tencent.mm.network.l0
    public final void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        SnsMethodCalculate.markStartTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1$doScene$wrapCallback$1");
        m2.j("CgiRequestHelper", "IOnGYNetEnd() called with: errType = " + i17 + ", errCode = " + i18 + ", errMsg = " + str, null);
        g gVar = this.f322339d;
        gVar.getClass();
        SnsMethodCalculate.markStartTimeMs("getSceneCallback", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1");
        u0 u0Var = gVar.f322340d;
        SnsMethodCalculate.markEndTimeMs("getSceneCallback", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1");
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, gVar);
        }
        SnsMethodCalculate.markEndTimeMs("onGYNetEnd", "com.tencent.mm.plugin.sns.ad.netscene.CgiRequestHelper$requestCgi$netScene$1$doScene$wrapCallback$1");
    }
}
