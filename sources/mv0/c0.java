package mv0;

import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.r1;
import com.tencent.mm.modelbase.u0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import rg0.j1;

/* loaded from: classes8.dex */
public class c0 implements u0 {
    public c0() {
        j1.n().f345592b.a(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        j1.n().f345592b.a(160, this);
        j1.n().f345592b.g(new g0(5));
    }

    public final void a() {
        j1.n().f345592b.s(com.tencent.mm.plugin.appbrand.jsapi.audio.e0.CTRL_INDEX, this);
        j1.n().f345592b.s(160, this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if ((n1Var instanceof r1) && ((r1) n1Var).w() == 5) {
            int type = n1Var.getType();
            if (type != 159) {
                if (type == 160) {
                    if (i16 == 0 && i17 == 0) {
                        r2 r2VarD = j1.u().d();
                        boolean z16 = x8.f182599a;
                        r2VarD.w(81939, Long.valueOf(System.currentTimeMillis()));
                    }
                    a();
                    return;
                }
                return;
            }
            if (i16 != 0 || i17 != 0) {
                a();
                return;
            }
            r2 r2VarD2 = j1.u().d();
            boolean z17 = x8.f182599a;
            r2VarD2.w(81939, Long.valueOf(System.currentTimeMillis()));
            i0[] i0VarArrO0 = r0.fa().O0(5);
            if (i0VarArrO0 == null || i0VarArrO0.length == 0) {
                m2.j("MicroMsg.LangPackageUpdater", "error no pkg found.", null);
                a();
                return;
            }
            i0 i0Var = i0VarArrO0[0];
            m2.j("MicroMsg.LangPackageUpdater", "dkregcode Pkg id:" + i0Var.f307243a + " version:" + i0Var.f307244b + " status:" + i0Var.f307248f + " type:" + i0Var.f307249g, null);
            if (5 != i0Var.f307248f) {
                a();
            } else {
                j1.n().f345592b.g(new f0(i0Var.f307243a, 5));
            }
        }
    }
}
