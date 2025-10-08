package com.tencent.mm.game.report;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.s;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class h extends n1 implements l0 {

    /* renamed from: d, reason: collision with root package name */
    public u0 f64202d;

    /* renamed from: e, reason: collision with root package name */
    public final o f64203e;

    public h(String str, int i16, int i17, String str2, String str3) {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new wd0.e();
        lVar.f66575b = new wd0.f();
        lVar.f66576c = "/cgi-bin/mmgame-bin/gamereport";
        lVar.f66577d = 1223;
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        o oVarA = lVar.a();
        this.f64203e = oVarA;
        wd0.e eVar = (wd0.e) oVarA.f66620a.f66594a;
        eVar.f390568d = str;
        eVar.f390570f = i16;
        eVar.f390571g = i17;
        eVar.f390572h = str2;
        eVar.f390573i = str3;
        eVar.f390569e = (int) (System.currentTimeMillis() / 1000);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(s sVar, u0 u0Var) {
        this.f64202d = u0Var;
        return dispatch(sVar, this.f64203e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1223;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.NetSceneGetGameIndex", "errType = " + i17 + ", errCode = " + i18, null);
        this.f64202d.onSceneEnd(i17, i18, str, this);
    }
}
