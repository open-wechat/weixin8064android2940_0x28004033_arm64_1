package com.tencent.mm.modelsimple;

import android.content.Context;
import android.net.NetworkInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import tq4.rg;
import tq4.sg;

/* loaded from: classes4.dex */
public class a0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f67142d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.network.v0 f67143e;

    public a0(boolean z16) {
        NetworkInfo networkInfoB;
        int subtype;
        z zVar = new z();
        this.f67143e = zVar;
        rg rgVar = (rg) zVar.getReqObj();
        Context context = a3.f181960a;
        if (!nt4.d.f314665h) {
            networkInfoB = w4.b(context);
        } else if (nt4.d.f314660c == null) {
            networkInfoB = w4.b(context);
            nt4.d.f314660c = networkInfoB;
        } else {
            ((rd5.t0) rd5.t0.f344539d).h(new nt4.c(context), "SystemServiceCallingCache-UpdateNetWorkCache");
            m2.j("NetWorkCache", "getActiveNetworkInfoFromCache", null);
            networkInfoB = nt4.d.f314660c;
        }
        int i16 = 0;
        if (networkInfoB != null) {
            try {
                subtype = networkInfoB.getSubtype();
            } catch (Exception e16) {
                boolean z17 = x8.f182599a;
                m2.e("MicroMsg.BgFgBase", "getNetType: %s", c4.c(e16));
            }
            if (networkInfoB.getType() == 1) {
                i16 = 1;
            } else if (subtype == 13 || subtype == 15 || subtype == 14) {
                i16 = 4;
            } else if (subtype == 3 || subtype == 4 || subtype == 5 || subtype == 6 || subtype == 12) {
                i16 = 3;
            } else if (subtype == 1 || subtype == 2) {
                i16 = 2;
            }
        }
        rgVar.f366659a = i16;
        rgVar.f366660b = z16 ? 1 : 2;
    }

    public static void K(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        Boolean boolValueOf2 = Boolean.valueOf(rg0.j1.a());
        boolean z17 = x8.f182599a;
        m2.j("MicroMsg.NetSceneBgFg", "summerbgfg setBgFgForMuteRoom isFg[%s], accHasReady[%s] stack[%s]", boolValueOf, boolValueOf2, new c4());
        if (rg0.j1.a()) {
            if (n8.e() == null || n8.e().f66669d == null || n8.e().f66669d.B() == null) {
                m2.j("MicroMsg.NetSceneBgFg", "summerbgfg setBgFgForMuteRoom push not rready", null);
                return;
            }
            n8.e().f66669d.B().x0(z16);
            if (z16) {
                n8.e().g(new a0(true));
                return;
            }
            int iO = yy0.o1.f440448J;
            if (iO == -1) {
                iO = 0;
                try {
                    iO = x8.O(((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).b().d("MuteRoomDisable"), 0);
                } catch (Exception e16) {
                    m2.n("MicroMsg.NetSceneBgFg", e16, "", new Object[0]);
                }
            }
            boolean z18 = vs4.c.f385905a;
            m2.j("MicroMsg.NetSceneBgFg", "somr DynamicConfig checkBit:%d TestMuteRoomEnable:%d muteRoomDisable:%d fg:%b", 1, Integer.valueOf(yy0.o1.f440448J), Integer.valueOf(iO), Boolean.valueOf(z18));
            n8.e().g(new a0((iO & 1) == 0 ? z18 : true));
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67142d = u0Var;
        return dispatch(sVar, this.f67143e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 0;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        int i19 = ((sg) v0Var.getRespObj()).f366667a.f398185d;
        this.f67142d.onSceneEnd(i17, i18, str, this);
    }
}
