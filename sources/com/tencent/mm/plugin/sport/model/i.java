package com.tencent.mm.plugin.sport.model;

import android.os.Build;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.network.l0;
import com.tencent.mm.network.v0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i9;
import tq4.lf;
import vn.w0;
import wq4.su6;
import wq4.tu6;

/* loaded from: classes11.dex */
public class i extends n1 implements l0 {

    /* renamed from: d */
    public u0 f161902d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f161903e;

    /* renamed from: f */
    public tu6 f161904f;

    public i() {
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 1947;
        lVar.f66576c = "/cgi-bin/mmoc-bin/hardware/getwxsportconfig";
        lVar.f66574a = new su6();
        lVar.f66575b = new tu6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        this.f161903e = oVarA;
        su6 su6Var = (su6) oVarA.f66620a.f66594a;
        su6Var.f410195g = lf.f366623d;
        su6Var.f410192d = i9.e0();
        su6Var.f410193e = Build.BRAND;
        String strM = w0.m();
        su6Var.f410194f = strM;
        su6Var.f410196h = vn.q.f384896e;
        String str = lf.f366624e;
        su6Var.f410197i = str;
        String str2 = vn.q.f384897f;
        su6Var.f410198m = str2;
        String str3 = com.tencent.mm.sdk.platformtools.z.f182622g;
        su6Var.f410199n = str3;
        String str4 = Build.MANUFACTURER;
        su6Var.f410200o = str4;
        m2.j("MicroMsg.Sport.NetSceneGetWeSportConfig", "request params=[%s, %s, %s, %s, %s, %s, %s, %s, %s]", su6Var.f410192d, su6Var.f410193e, strM, su6Var.f410195g, str2, str, str2, str3, str4);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, u0 u0Var) {
        this.f161902d = u0Var;
        return dispatch(sVar, this.f161903e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 1947;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, v0 v0Var, byte[] bArr) {
        m2.j("MicroMsg.Sport.NetSceneGetWeSportConfig", "onGYNetEnd %d %d %d %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), str);
        if (i17 != 0 || i18 != 0) {
            this.f161902d.onSceneEnd(i17, i18, str, this);
        } else {
            this.f161904f = (tu6) this.f161903e.f66621b.f66604a;
            this.f161902d.onSceneEnd(i17, i18, str, this);
        }
    }
}
