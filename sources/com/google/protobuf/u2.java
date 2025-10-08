package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class u2 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        w2 w2Var = new w2();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 7994) {
                            if (!(z17 & true)) {
                                w2Var.f27260e = new ArrayList();
                                z17 |= true;
                            }
                            w2Var.f27260e.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!w2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = w2Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = w2Var;
                    throw y6Var;
                }
            } finally {
                if (z17 & true) {
                    w2Var.f27260e = Collections.unmodifiableList(w2Var.f27260e);
                }
                w2Var.unknownFields = saVarB.build();
                w2Var.makeExtensionsImmutable();
            }
        }
        return w2Var;
    }
}
