package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import wq4.ga4;
import wq4.ha4;

/* loaded from: classes8.dex */
public class c0 extends com.tencent.mm.wallet_core.model.d1 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f147487d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f147488e;

    /* renamed from: f */
    public ha4 f147489f;

    public c0(String str, int i16, int i17, String str2, long j16, String str3, int i18) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new ga4();
        lVar.f66575b = new ha4();
        lVar.f66577d = 4708;
        lVar.f66576c = "/cgi-bin/mmpay-bin/sjtpayhome";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147488e = oVarA;
        ga4 ga4Var = (ga4) oVarA.f66620a.f66594a;
        ga4Var.f399741d = str;
        ga4Var.f399743f = i16;
        ga4Var.f399744g = i17;
        ga4Var.f399745h = str2;
        ga4Var.f399746i = j16;
        ga4Var.f399747m = str3;
        ga4Var.f399748n = i18;
        rg0.j1.i();
        int iIntValue = ((Integer) rg0.j1.u().d().m(y2.USERINFO_WALLET_REGION_TYPE_INT_SYNC, 0)).intValue();
        ga4Var.f399749o = iIntValue;
        m2.j("MicroMsg.NetSceneMerchantPayGetQRCodeInfo", "NetSceneMerchantPayGetQRCodeInfo, qrcode: %s,scan_scene:%s, channel :%s qrcodeSenderUsername:%s msgSvrId:%s username:%s chatType:%s wallet_region:%s", str, Integer.valueOf(i16), Integer.valueOf(i17), str2, Long.valueOf(j16), str3, Integer.valueOf(i18), Integer.valueOf(iIntValue));
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        m2.j("MicroMsg.NetSceneMerchantPayGetQRCodeInfo", "doScene", null);
        this.f147487d = u0Var;
        return dispatch(sVar, this.f147488e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 4708;
    }

    @Override // com.tencent.mm.wallet_core.model.d1
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr, long j16) {
        m2.j("MicroMsg.NetSceneMerchantPayGetQRCodeInfo", "onGYNetEnd, errType: %s, errCode: %s", Integer.valueOf(i17), Integer.valueOf(i18));
        ha4 ha4Var = (ha4) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147489f = ha4Var;
        m2.j("MicroMsg.NetSceneMerchantPayGetQRCodeInfo", "retcode: %s, retmsg: %s", Integer.valueOf(ha4Var.f400650d), this.f147489f.f400651e);
        com.tencent.mm.modelbase.u0 u0Var = this.f147487d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
