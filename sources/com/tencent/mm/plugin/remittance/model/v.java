package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.net.URLDecoder;
import wq4.dt;
import wq4.et;

/* loaded from: classes8.dex */
public class v extends com.tencent.mm.wallet_core.model.y0 {

    /* renamed from: r, reason: collision with root package name */
    public et f147725r;

    public v(int i16, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new dt();
        lVar.f66575b = new et();
        lVar.f66577d = 2736;
        lVar.f66576c = "/cgi-bin/mmpay-bin/f2fdynamiccode";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200676n = oVarA;
        dt dtVar = (dt) oVarA.f66620a.f66594a;
        dtVar.f397610d = i16;
        dtVar.f397611e = str;
        dtVar.f397612f = str2;
        dtVar.f397613g = URLDecoder.decode(str3);
        dtVar.f397614h = str4;
        dtVar.f397615i = str5;
        dtVar.f397616m = str6;
        dtVar.f397617n = str7;
        dtVar.f397618o = str8;
        m2.j("MicroMsg.NetSceneF2fDynamicCode", "amount: %s, username: %s, transfer_code_id: %s", Integer.valueOf(i16), str, URLDecoder.decode(str3));
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void K(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneF2fDynamicCode", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        et etVar = (et) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f147725r = etVar;
        m2.j("MicroMsg.NetSceneF2fDynamicCode", "retcode: %s, retmsg: %s", Integer.valueOf(etVar.f398490d), this.f147725r.f398491e);
        com.tencent.mm.modelbase.u0 u0Var = this.f200677o;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.wallet_core.model.y0
    public void L(com.tencent.mm.network.v0 v0Var) {
        et etVar = (et) ((com.tencent.mm.modelbase.o) v0Var).f66621b.f66604a;
        this.f200671f = etVar.f398490d;
        this.f200673h = etVar.f398491e;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 2736;
    }
}
