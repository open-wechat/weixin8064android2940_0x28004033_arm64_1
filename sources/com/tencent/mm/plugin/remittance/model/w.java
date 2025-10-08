package com.tencent.mm.plugin.remittance.model;

import com.tencent.mm.plugin.appbrand.jsapi.w4;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.du;
import wq4.eu;

/* loaded from: classes4.dex */
public class w extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f147730d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f147731e;

    public w(String str, String str2, String str3, String str4, int i16) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new du();
        lVar.f66575b = new eu();
        lVar.f66577d = w4.CTRL_INDEX;
        lVar.f66576c = "/cgi-bin/mmpay-bin/f2fpaycheck";
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f147730d = oVarA;
        du duVar = (du) oVarA.f66620a.f66594a;
        duVar.f397634d = str;
        duVar.f397635e = str2;
        duVar.f397636f = str3;
        duVar.f397637g = str4;
        duVar.f397638h = i16;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f147731e = u0Var;
        return dispatch(sVar, this.f147730d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return w4.CTRL_INDEX;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneF2fPayCheck", "errType: %s, errCode: %s, errMsg: %s", Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f147731e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
