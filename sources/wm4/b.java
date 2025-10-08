package wm4;

import wq4.yu6;
import wq4.zu6;

/* loaded from: classes4.dex */
public final class b extends com.tencent.mm.modelbase.i {
    public b() {
        yu6 yu6Var = new yu6();
        zu6 zu6Var = new zu6();
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        yu6Var.f415549d = qa5.i.f334114a;
        yu6Var.f415550e = vn.q.f384894c;
        yu6Var.f415551f = com.tencent.mm.sdk.platformtools.z.f182626k ? 64 : 32;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = yu6Var;
        lVar.f66575b = zu6Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/wevisiongeteffectconfig";
        lVar.f66577d = 8116;
        k(lVar.a());
    }
}
