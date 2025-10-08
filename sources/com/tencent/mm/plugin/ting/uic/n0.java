package com.tencent.mm.plugin.ting.uic;

import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;
import gf5.b80;
import gf5.dw;
import gf5.t70;
import gf5.u70;
import gf5.v70;
import wq4.eg4;

/* loaded from: classes9.dex */
public final class n0 implements u50.e {
    @Override // u50.e
    public Class get(int i16) {
        return m0.class;
    }

    @Override // u50.e
    public MultiTaskInfo k4(dw localStarData) {
        kotlin.jvm.internal.o.g(localStarData, "localStarData");
        MultiTaskInfo multiTaskInfo = new MultiTaskInfo();
        multiTaskInfo.E0().set(1, localStarData.b().getTitle());
        if (localStarData.b().f245300r[9] && localStarData.b().b().f244546d == 10 && localStarData.b().b().f244551i[6]) {
            eg4 eg4VarE0 = multiTaskInfo.E0();
            b80 b80VarB = localStarData.b().b().b();
            eg4VarE0.set(5, b80VarB.f238521g[2] ? b80VarB.f238519e : "");
            eg4 eg4VarE02 = multiTaskInfo.E0();
            b80 b80VarB2 = localStarData.b().b().b();
            eg4VarE02.set(10, b80VarB2.f238521g[1] ? b80VarB2.f238518d : "");
            eg4 eg4VarE03 = multiTaskInfo.E0();
            b80 b80VarB3 = localStarData.b().b().b();
            eg4VarE03.set(0, b80VarB3.f238521g[3] ? b80VarB3.f238520f : "");
            eg4 eg4VarE04 = multiTaskInfo.E0();
            u70 u70VarD = localStarData.b().d();
            eg4VarE04.set(2, u70VarD.f244947h[2] ? u70VarD.f244944e : "");
        }
        return multiTaskInfo;
    }

    @Override // u50.e
    public dw w3(MultiTaskInfo multiTaskInfo) {
        kotlin.jvm.internal.o.g(multiTaskInfo, "multiTaskInfo");
        dw dwVar = new dw();
        v70 v70Var = new v70();
        t70 t70Var = new t70();
        t70Var.f244546d = 10;
        boolean[] zArr = t70Var.f244551i;
        zArr[1] = true;
        b80 b80Var = new b80();
        b80Var.f238518d = multiTaskInfo.E0().getString(10);
        boolean[] zArr2 = b80Var.f238521g;
        zArr2[1] = true;
        b80Var.f238519e = multiTaskInfo.E0().getString(5);
        zArr2[2] = true;
        b80Var.f238520f = multiTaskInfo.E0().getString(0);
        zArr2[3] = true;
        t70Var.f244550h = b80Var;
        zArr[6] = true;
        v70Var.f245297o = t70Var;
        boolean[] zArr3 = v70Var.f245300r;
        zArr3[9] = true;
        u70 u70Var = new u70();
        u70Var.f244944e = multiTaskInfo.E0().getString(2);
        u70Var.f244947h[2] = true;
        v70Var.f245298p = u70Var;
        zArr3[10] = true;
        dwVar.f239421d = v70Var;
        dwVar.f239423f[1] = true;
        return dwVar;
    }
}
