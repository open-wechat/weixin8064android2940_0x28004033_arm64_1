package l05;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.q3;
import iw.i;
import iw.j;
import nt0.n8;
import nt0.s1;
import r53.y3;
import wq4.j80;
import wq4.uc4;

/* loaded from: classes7.dex */
public final class a implements y3 {
    @Override // r53.y3
    public void R(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.y3
    public void X(d3 d3Var, d3 d3Var2, uc4 uc4Var, byte[] bArr, boolean z16) {
    }

    @Override // r53.y3
    public void j0(d3 d3Var, j80 j80Var) {
        StringBuilder sb6 = new StringBuilder("del contact, talker: ");
        sb6.append(d3Var != null ? d3Var.h1() : null);
        m2.j("MicroMsg.ConvBoxContactAssemblerImpl", sb6.toString(), null);
        i iVar = (i) n0.c(i.class);
        String strH1 = d3Var != null ? d3Var.h1() : null;
        ((hw.a) iVar).getClass();
        if (s1.y(strH1)) {
            if (((k05.c) ((j) n0.c(j.class))).da() == 0) {
                ((q3) n8.b().s()).k("conversationboxservice");
            } else {
                ((k05.c) ((j) n0.c(j.class))).Fa(false);
            }
        }
    }
}
