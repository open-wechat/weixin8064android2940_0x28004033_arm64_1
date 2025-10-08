package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.r4;
import tq4.ai;
import tq4.og;
import tq4.pg;
import tq4.zh;
import wq4.in5;

/* loaded from: classes8.dex */
public final class l1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67222d;

    /* renamed from: e */
    public final com.tencent.mm.network.v0 f67223e;

    /* renamed from: f */
    public String f67224f;

    /* renamed from: g */
    public int f67225g;

    public l1(String str, int i16) {
        oh5.g gVarA = oh5.h.a(k1.f67220d);
        this.f67224f = "";
        if (str == null) {
            return;
        }
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        in5 in5Var = new in5();
        in5Var.f401754d = iCurrentTimeMillis;
        in5Var.f401756f = com.tencent.mm.protobuf.g.c(str);
        in5Var.f401755e = i16;
        r4 r4Var = (r4) ((oh5.n) gVarA).getValue();
        in5Var.f401757g = com.tencent.mm.protobuf.g.b(r4Var != null ? r4Var.j(str) : null);
        j1 j1Var = new j1();
        this.f67223e = j1Var;
        og reqObj = j1Var.getReqObj();
        kotlin.jvm.internal.o.e(reqObj, "null cannot be cast to non-null type com.tencent.mm.protocal.MMTypingSend.Req");
        zh zhVar = (zh) reqObj;
        byte[] byteArray = in5Var.toByteArray();
        nh5.a.g(null, byteArray != null);
        zhVar.f366708a = byteArray;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s autoAuth, com.tencent.mm.modelbase.u0 callback) {
        kotlin.jvm.internal.o.g(autoAuth, "autoAuth");
        kotlin.jvm.internal.o.g(callback, "callback");
        autoAuth.toString();
        this.f67222d = callback;
        return dispatch(autoAuth, this.f67223e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 100017;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        com.tencent.mm.modelbase.u0 u0Var = this.f67222d;
        if (u0Var != null) {
            u0Var.onSceneEnd(i17, i18, str, this);
        }
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }

    public l1(pg resp) {
        kotlin.jvm.internal.o.g(resp, "resp");
        oh5.h.a(k1.f67220d);
        this.f67224f = "";
        ai aiVar = (ai) resp;
        String str = aiVar.f366571a;
        kotlin.jvm.internal.o.f(str, "getSender(...)");
        this.f67224f = str;
        this.f67225g = aiVar.f366572b;
    }
}
