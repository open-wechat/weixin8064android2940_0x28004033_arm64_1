package com.tencent.mm.console;

import android.content.Context;

/* loaded from: classes11.dex */
public class t implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ boolean f61758d;

    /* renamed from: e */
    public final /* synthetic */ Context f61759e;

    public t(boolean z16, Context context) {
        this.f61758d = z16;
        this.f61759e = context;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CommandProcessor", "summercert testdefaultrsa NetSceneManualAuth onSceneEnd [%d, %d, %s]", Integer.valueOf(i16), Integer.valueOf(i17), str);
        if (i16 != 4 || i17 == -102 || this.f61758d) {
            new com.tencent.mm.modelsimple.k0(0).doScene(rg0.j1.n().f345592b.f66669d, new s(this));
        } else {
            com.tencent.mm.sdk.platformtools.x3.h(new q(this));
        }
    }
}
