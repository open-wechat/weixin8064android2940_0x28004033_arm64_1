package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class n1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        p1 p1Var = new p1();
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
                                p1Var.f26990e = new ArrayList();
                                z17 |= true;
                            }
                            p1Var.f26990e.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!p1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = p1Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = p1Var;
                    throw y6Var;
                }
            } finally {
                if (z17 & true) {
                    p1Var.f26990e = Collections.unmodifiableList(p1Var.f26990e);
                }
                p1Var.unknownFields = saVarB.build();
                p1Var.makeExtensionsImmutable();
            }
        }
        return p1Var;
    }
}
