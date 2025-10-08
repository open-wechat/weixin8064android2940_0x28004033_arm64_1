package com.tencent.mm.plugin.appbrand.appusage;

import java.util.HashSet;
import wq4.uh6;
import wq4.vh6;

/* loaded from: classes4.dex */
public class m2 implements ru0.c {

    /* renamed from: d */
    public int f72109d = 0;

    public m2(n2 n2Var) {
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        ((HashSet) com.tencent.mm.plugin.appbrand.utils.s0.f85295a).remove(this);
        ((n20.e) ((o20.g) bv4.n0.c(o20.g.class))).getClass();
        ru0.p.d().k(this);
        int i17 = this.f72109d;
        this.f72109d = i17 + 1;
        if (i17 < 1 && z16) {
            com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
            lVar.f66576c = "/cgi-bin/mmbiz-bin/wxaapp/uploaduserlocationinfo";
            lVar.f66577d = 1154;
            lVar.f66575b = new vh6();
            uh6 uh6Var = new uh6();
            uh6Var.f411634d = f17;
            uh6Var.f411635e = f16;
            uh6Var.f411637g = d17;
            lVar.f66574a = uh6Var;
            com.tencent.mm.modelbase.c3.d(lVar.a(), new l2(this, f16, f17, d17), true);
        }
        return true;
    }
}
