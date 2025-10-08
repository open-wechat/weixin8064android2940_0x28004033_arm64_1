package com.tencent.mm.plugin.exdevice.model;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import wq4.m73;
import wq4.o73;
import wq4.p73;

/* loaded from: classes.dex */
public class t2 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.modelbase.o f93523d;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.modelbase.u0 f93524e = null;

    public t2(LinkedList linkedList, String str, String str2) {
        this.f93523d = null;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new o73();
        lVar.f66575b = new p73();
        lVar.f66576c = "/cgi-bin/micromsg-bin/getharddeviceoperticket";
        lVar.f66577d = 543;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f93523d = oVarA;
        o73 o73Var = (o73) oVarA.f66620a.f66594a;
        if (!x8.K0(str)) {
            m73 m73Var = new m73();
            m73Var.f404738d = str;
            o73Var.f406354e = m73Var;
        }
        o73Var.f406353d = linkedList;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f93524e = u0Var;
        return dispatch(sVar, this.f93523d, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 543;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.exdevice.NetsceneGetHardDeviceOperTicket", "GetHardDeviceOperTicket onGYNetEnd netId = %s, errType = %s, errCode = %s, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        com.tencent.mm.modelbase.u0 u0Var = this.f93524e;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }
}
