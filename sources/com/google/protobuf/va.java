package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class va extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) throws y6 {
        int iF;
        sa saVarB = wa.b();
        do {
            try {
                iF = d0Var.F();
                if (iF == 0) {
                    break;
                }
            } catch (y6 e16) {
                e16.f27355d = saVarB.build();
                throw e16;
            } catch (IOException e17) {
                y6 y6Var = new y6(e17);
                y6Var.f27355d = saVarB.build();
                throw y6Var;
            }
        } while (saVarB.e(iF, d0Var));
        return saVarB.build();
    }
}
