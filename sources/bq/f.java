package bq;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.tavkit.component.TAVExporter;
import dz0.w6;
import pp2.f5;
import wq4.nh5;
import wq4.ob3;
import wq4.pb3;
import yy0.j1;

/* loaded from: classes4.dex */
public final class f extends com.tencent.mm.modelbase.i {
    public f(int i16, byte[] bArr, boolean z16, int i17, kotlin.jvm.internal.i iVar) {
        z16 = (i17 & 4) != 0 ? false : z16;
        ob3 ob3Var = new ob3();
        pb3 pb3Var = new pb3();
        ob3Var.f406413d = i16;
        if (bArr == null) {
            ob3Var.f406414e = new nh5();
        } else {
            ob3Var.f406414e = j1.a(bArr);
        }
        ob3Var.f406415f = 0;
        ob3Var.f406416g = z16;
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = ob3Var;
        lVar.f66575b = pb3Var;
        lVar.f66576c = "/cgi-bin/micromsg-bin/mmgetpersonaldesigner";
        lVar.f66577d = TAVExporter.VIDEO_EXPORT_WIDTH;
        k(lVar.a());
        m2.j("CgiGetPersonalDesigner", "CgiGetPersonalDesigner start", null);
    }

    @Override // com.tencent.mm.modelbase.i
    public ma5.g j() {
        ((w6) ((f5) n0.c(f5.class))).getClass();
        qp2.k.f338754a.a(TAVExporter.VIDEO_EXPORT_WIDTH);
        ma5.g gVarJ = super.j();
        kotlin.jvm.internal.o.f(gVarJ, "run(...)");
        return gVarJ;
    }
}
