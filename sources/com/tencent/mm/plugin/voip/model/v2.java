package com.tencent.mm.plugin.voip.model;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes13.dex */
public class v2 implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e3 f166764d;

    public v2(e3 e3Var) {
        this.f166764d = e3Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        e3 e3Var = this.f166764d;
        g1 g1Var = e3Var.f166394a;
        g1Var.I++;
        v2protocal v2protocalVar = g1Var.f166478x;
        if (v2protocalVar.f166832q == 0) {
            nd4.d0.b("MicroMsg.Voip.VoipServiceEx", eo.k.c() + "double link switch roomId == 0 ");
            e3Var.B.d();
        } else {
            v2protocalVar.app2EngineDataEx(v2protocalVar.f166819l1, v2protocalVar.f166822m1, v2protocalVar.f166825n1, 0, 0);
            g1 g1Var2 = e3Var.f166394a;
            if (!g1Var2.H && 1 == g1Var2.f166478x.field_mGetValidSample) {
                g1Var2.H = true;
                g1Var2.f166453J = g1Var2.I;
            }
            if (1 == g1Var2.f166472r) {
                g1Var2.f166472r = 15;
            }
            if (true == g1Var2.H) {
                int i16 = g1Var2.I;
                if (i16 - g1Var2.f166453J == g1Var2.f166472r) {
                    v2protocal v2protocalVar2 = g1Var2.f166478x;
                    if ((v2protocalVar2.f166792c1 & 1) == 0) {
                        g1Var2.f166453J = i16;
                        int iIsDCSameLan = v2protocalVar2.isDCSameLan();
                        int currentConnType = e3Var.f166394a.f166478x.getCurrentConnType();
                        if (1 == iIsDCSameLan && 1 == currentConnType) {
                            nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "zhengxue[DOUBLELINK]  In the Same LAN, isDCSameLan = " + iIsDCSameLan);
                            g1 g1Var3 = e3Var.f166394a;
                            g1Var3.I = g1Var3.I + 1;
                            return true;
                        }
                        int i17 = e3Var.f166394a.f166478x.getcurstrategy();
                        int iIsRelayConnReady = e3Var.f166394a.f166478x.isRelayConnReady();
                        int iIsDCReady = e3Var.f166394a.f166478x.isDCReady();
                        g1 g1Var4 = e3Var.f166394a;
                        int i18 = g1Var4.f166472r - 3;
                        g1Var4.f166478x.app2EngineLinkQualityEx(i18 <= 15 ? i18 : 15, e3Var.A);
                        v2protocal v2protocalVar3 = e3Var.f166394a.f166478x;
                        new ed4.k(v2protocalVar3.f166832q, v2protocalVar3.f166841t, v2protocalVar3.f166838s, currentConnType, iIsRelayConnReady, iIsDCReady, i17, e3Var.A, v2protocalVar3.field_realLinkQualityInfoBuffLen).O();
                        e3Var.f166394a.f166478x.f166798e1++;
                        nd4.d0.c("MicroMsg.Voip.VoipServiceEx", "zhengxue[DOUBLELINK]  doubleLinkSwitchReportStatus " + e3Var.f166394a.f166472r + " isFirstValidSampleSet " + e3Var.f166394a.H + " mGetValidSample " + e3Var.f166394a.f166478x.field_mGetValidSample + "mDoubleLinkSwitchReqCnt " + e3Var.f166394a.f166478x.f166798e1 + "mTimerCounter " + e3Var.f166394a.I + "mLastSwitchTimer " + e3Var.f166394a.f166453J);
                    }
                }
            }
        }
        return true;
    }
}
