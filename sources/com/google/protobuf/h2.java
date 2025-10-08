package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class h2 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        j2 j2Var = new j2();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            j2Var.f26841e |= 1;
                            j2Var.f26842f = d0Var.l();
                        } else if (iF == 16) {
                            j2Var.f26841e |= 2;
                            j2Var.f26843g = d0Var.l();
                        } else if (iF == 24) {
                            j2Var.f26841e |= 4;
                            j2Var.f26844h = d0Var.l();
                        } else if (iF == 56) {
                            j2Var.f26841e |= 8;
                            j2Var.f26845i = d0Var.l();
                        } else if (iF == 7994) {
                            if ((i16 & 16) == 0) {
                                j2Var.f26846m = new ArrayList();
                                i16 |= 16;
                            }
                            j2Var.f26846m.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!j2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = j2Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = j2Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 16) != 0) {
                    j2Var.f26846m = Collections.unmodifiableList(j2Var.f26846m);
                }
                j2Var.unknownFields = saVarB.build();
                j2Var.makeExtensionsImmutable();
            }
        }
        return j2Var;
    }
}
