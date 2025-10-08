package com.tencent.mm.wallet_core.model;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import wq4.sl5;
import wq4.tl5;

/* loaded from: classes8.dex */
public class u0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final int f200636d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f200637e;

    /* renamed from: f, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f200638f;

    /* renamed from: g, reason: collision with root package name */
    public final mq4.q f200639g;

    public u0(Map map, String str, String str2, int i16, mq4.q qVar) {
        m2.j("MicroMsg.NetSceneJSAPISecureTunnel", "new pay sercuretunnel netscene url :" + str + " appid: " + str2, null);
        this.f200639g = qVar;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new sl5();
        lVar.f66575b = new tl5();
        lVar.f66576c = "/cgi-bin/mmpay-bin/securetunnel";
        lVar.f66588o = 2;
        this.f200636d = 2632;
        lVar.f66577d = 2632;
        if (map.containsKey("timeout")) {
            lVar.f66582i = ((Integer) map.get("timeout")).intValue();
        }
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f200638f = oVarA;
        sl5 sl5Var = (sl5) oVarA.f66620a.f66594a;
        sl5Var.f410006g = (String) map.get("reqbuf");
        sl5Var.f410003d = (String) map.get("cmd");
        sl5Var.f410005f = str;
        sl5Var.f410004e = str2;
        sl5Var.f410007h = i16;
        sl5Var.f410008i = 0;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f200637e = u0Var;
        return dispatch(sVar, this.f200638f, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return this.f200636d;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneJSAPISecureTunnel", "onGYNetEnd, netId : " + i16 + " errType :" + i17 + " errCode: " + i18 + " errMsg :" + str, null);
        mq4.q qVar = this.f200639g;
        if (qVar != null) {
            m2.j("MicroMsg.NetSceneJSAPISecureTunnel", "secureTunnel callback", null);
            if (i17 == 0 && i18 == 0) {
                m2.j("MicroMsg.NetSceneJSAPISecureTunnel", "secureTunnel callback success", null);
                qVar.onSuccess(((tl5) this.f200638f.f66621b.f66604a).f410864d);
            } else {
                m2.j("MicroMsg.NetSceneJSAPISecureTunnel", "secureTunnel callback fail", null);
                qVar.a(str);
            }
        }
        com.tencent.mm.modelbase.u0 u0Var = this.f200637e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
