package com.tencent.mm.modelsimple;

import java.util.List;
import tq4.pg;
import tq4.xg;
import tq4.yg;

/* loaded from: classes11.dex */
public class f0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0 {

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67177d;

    /* renamed from: e */
    public final com.tencent.mm.network.v0 f67178e;

    /* renamed from: f */
    public String f67179f;

    /* renamed from: g */
    public byte[] f67180g;

    public f0(int i16, List list, byte[] bArr) {
        this.f67179f = "";
        nh5.a.g(null, (list == null || list.size() <= 0 || bArr == null) ? false : true);
        int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
        String str = (String) list.get(0);
        for (int i17 = 1; i17 < list.size(); i17++) {
            str = str + "," + ((String) list.get(i17)).trim();
        }
        e0 e0Var = new e0();
        this.f67178e = e0Var;
        xg xgVar = (xg) e0Var.getReqObj();
        xgVar.f366698a = i16;
        xgVar.f366699b = 0;
        xgVar.f366700c = iCurrentTimeMillis;
        nh5.a.g(null, str != null);
        xgVar.f366701d = str;
        nh5.a.g(null, bArr != null);
        xgVar.f366702e = bArr;
        rj.u.a(bArr, 0);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67177d = u0Var;
        return dispatch(sVar, this.f67178e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 10;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        this.f67177d.onSceneEnd(i17, i18, str, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public boolean uniqueInNetsceneQueue() {
        return true;
    }

    public f0(pg pgVar) {
        this.f67179f = "";
        yg ygVar = (yg) pgVar;
        this.f67179f = ygVar.f366704a;
        this.f67180g = ygVar.f366705b;
    }
}
