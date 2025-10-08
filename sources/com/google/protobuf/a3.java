package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class a3 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        c3 c3Var = new c3();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 264) {
                            c3Var.f26585e |= 1;
                            c3Var.f26586f = d0Var.l();
                        } else if (iF == 7994) {
                            if ((i16 & 2) == 0) {
                                c3Var.f26587g = new ArrayList();
                                i16 |= 2;
                            }
                            c3Var.f26587g.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!c3Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = c3Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = c3Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 2) != 0) {
                    c3Var.f26587g = Collections.unmodifiableList(c3Var.f26587g);
                }
                c3Var.unknownFields = saVarB.build();
                c3Var.makeExtensionsImmutable();
            }
        }
        return c3Var;
    }
}
