package com.tencent.mm.plugin.voip.model;

import java.util.LinkedList;
import wq4.vj6;
import wq4.yh4;

/* loaded from: classes13.dex */
public class j2 extends com.tencent.mm.network.r0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i2 f166637d;

    public j2(i2 i2Var) {
        this.f166637d = i2Var;
    }

    @Override // com.tencent.mm.network.s0
    public void onNetworkChange(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Voip.VoipService", "network status change from " + i16, null);
        i2 i2Var = this.f166637d;
        if (i2Var.f166578e && i16 == 4) {
            g1 g1Var = i2Var.f166574a.f166394a;
            int i17 = g1Var.L;
            v2protocal v2protocalVar = g1Var.f166478x;
            if (i17 == 0) {
                g1Var.L = v2protocalVar.f166811j;
            }
            int iE = nd4.d0.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
            if (iE != g1Var.L) {
                nd4.d0.c("MicroMsg.Voip.VoipContext", "steve: onVoipLocalNetTypeChange: local network type change from " + g1Var.L + " to " + iE);
                try {
                    byte[] bArr = new byte[4];
                    bArr[0] = (byte) iE;
                    int appCmd = v2protocalVar.setAppCmd(301, bArr, 4);
                    if (appCmd < 0) {
                        nd4.d0.c("MicroMsg.Voip.VoipContext", "steve:[ENGINE]IMVQQEngine::SetAppCmd[EMethodSetLocalNetType] update local network type" + iE + "fail:" + appCmd + ", [roomid=" + v2protocalVar.f166838s + ", roomkey=" + v2protocalVar.f166841t + "]");
                    }
                    vj6 vj6Var = new vj6();
                    vj6Var.f412584d = 3;
                    vj6Var.f412585e = new com.tencent.mm.protobuf.g(bArr, 0, 1);
                    v2protocalVar.SendRUDP(vj6Var.toByteArray(), vj6Var.toByteArray().length);
                } catch (Exception unused) {
                    nd4.d0.c("MicroMsg.Voip.VoipContext", "onVoipLocalNetTypeChange Error");
                }
                g1Var.L = iE;
            }
            e3 e3Var = i2Var.f166574a;
            if (e3Var.f166394a.f166459e) {
                e3Var.getClass();
                LinkedList linkedList = new LinkedList();
                g1 g1Var2 = e3Var.f166394a;
                g1Var2.f166478x.c(linkedList);
                int i18 = 0;
                int i19 = 0;
                for (int i26 = 0; i26 < linkedList.size(); i26++) {
                    if (((yh4) linkedList.get(i26)).f415199g == 5 || ((yh4) linkedList.get(i26)).f415199g == 6) {
                        i19++;
                    }
                    if (((yh4) linkedList.get(i26)).f415199g == 4) {
                        i18++;
                    }
                }
                v2protocal v2protocalVar2 = g1Var2.f166478x;
                v2protocalVar2.f166842t0 += "|redirect:" + i18 + ":" + i19;
                int i27 = v2protocalVar2.f166832q;
                if (i27 == 0) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Voip.VoipServiceEx", "current room Id is unavailable,can not run redirect cgi", null);
                    return;
                }
                ed4.s sVar = new ed4.s(i27, v2protocalVar2.f166841t, v2protocalVar2.f166838s, 0, 0, null, linkedList);
                l1 l1Var = v2protocalVar2.Q1;
                l1Var.getClass();
                l1Var.Q = System.currentTimeMillis();
                sVar.O();
            }
        }
    }
}
