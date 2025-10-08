package com.tencent.mm.modelsimple;

import com.tencent.mm.sdk.platformtools.x8;
import nt0.w1;
import tq4.sh;
import wq4.fm5;

/* loaded from: classes4.dex */
public class e1 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, p90.g {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67175d;

    /* renamed from: e */
    public final com.tencent.mm.network.v0 f67176e;

    public e1(int i16, String str, String str2) {
        y yVar = new y();
        this.f67176e = yVar;
        sh shVar = (sh) yVar.getReqObj();
        shVar.f366668a.f399187d = w1.s();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(i16 == 0 ? 64 : i16);
        sb6.append(";");
        sb6.append(str == null ? "" : str);
        String string = sb6.toString();
        fm5 fm5Var = shVar.f366668a;
        fm5Var.f399188e = string;
        String str3 = fm5Var.f399188e;
        fm5Var.f399189f = 64;
        if (str2 == null || str2.length() <= 0) {
            return;
        }
        fm5Var.f399191h = str2;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67175d = u0Var;
        return dispatch(sVar, this.f67176e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 26;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        updateDispatchId(i16);
        this.f67175d.onSceneEnd(i17, i18, v0Var.getRespObj().getErrMsg(), this);
    }

    public e1(String str) {
        y yVar = new y();
        this.f67176e = yVar;
        sh shVar = (sh) yVar.getReqObj();
        shVar.f366668a.f399187d = w1.s();
        fm5 fm5Var = shVar.f366668a;
        fm5Var.f399188e = str;
        fm5Var.f399190g = x8.q1((Integer) rg0.j1.u().d().l(66561, null));
        fm5Var.f399189f = 128;
    }

    public e1(String str, boolean z16, boolean z17, boolean z18, boolean z19) {
        y yVar = new y();
        this.f67176e = yVar;
        sh shVar = (sh) yVar.getReqObj();
        shVar.f366668a.f399187d = w1.s();
        fm5 fm5Var = shVar.f366668a;
        fm5Var.f399188e = str;
        fm5Var.f399190g = x8.q1((Integer) rg0.j1.u().d().l(66561, null));
        int i16 = (z16 ? 1 : 0) | 0 | (z17 ? 2 : 0) | (z18 ? 4 : 0) | (z19 ? 8 : 0);
        nh5.a.g("empty sendcard", i16 != 0);
        fm5Var.f399189f = i16;
    }
}
