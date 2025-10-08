package wm4;

import wq4.vu6;
import wq4.wu6;

/* loaded from: classes4.dex */
public final class a extends com.tencent.mm.modelbase.i {
    public a() {
        vu6 vu6Var = new vu6();
        wu6 wu6Var = new wu6();
        if (qa5.i.f334114a == 0) {
            qa5.i.f334114a = 2014100;
        }
        vu6Var.f412871d = qa5.i.f334114a;
        vu6Var.f412872e = vn.q.f384894c;
        vu6Var.f412873f = com.tencent.mm.sdk.platformtools.z.f182626k ? 64 : 32;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = vu6Var;
        lVar.f66575b = wu6Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/wevisiongetdevicemodelscore";
        lVar.f66577d = 7179;
        k(lVar.a());
    }
}
