package com.tencent.mm.plugin.appbrand.appcache;

import wq4.b07;

/* loaded from: classes8.dex */
public class l4 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m4 f71250d;

    public l4(m4 m4Var) {
        this.f71250d = m4Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        da daVarFa;
        if (n1Var != null && (n1Var.getReqResp() instanceof com.tencent.mm.modelbase.o)) {
            b07 b07Var = (b07) ((com.tencent.mm.modelbase.o) n1Var.getReqResp()).f66621b.f66604a;
            int i18 = this.f71250d.f71273d.f71303g;
            int i19 = b07Var.f395220f;
            k4 k4Var = new k4(this);
            String strF = y7.f("@LibraryAppId", i18, i19);
            if (!com.tencent.mm.sdk.platformtools.x8.K0(strF) && (daVarFa = da.fa()) != null) {
                daVarFa.f71116e.d(strF, k4Var);
            }
        }
        rg0.j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.file.y1.CTRL_INDEX, this);
    }
}
