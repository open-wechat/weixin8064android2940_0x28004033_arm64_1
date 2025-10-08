package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class x2 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        z2 z2Var = new z2();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                y yVarM = d0Var.m();
                                z2Var.f27387d = 1 | z2Var.f27387d;
                                z2Var.f27388e = yVarM;
                            } else if (iF == 18) {
                                if ((i16 & 2) == 0) {
                                    z2Var.f27389f = new ArrayList();
                                    i16 |= 2;
                                }
                                z2Var.f27389f.add(d0Var.v(m2.f26931p, t4Var));
                            } else if (iF == 26) {
                                b3 builder = (z2Var.f27387d & 2) != 0 ? z2Var.f27390g.toBuilder() : null;
                                c3 c3Var = (c3) d0Var.v(c3.f26584m, t4Var);
                                z2Var.f27390g = c3Var;
                                if (builder != null) {
                                    builder.l(c3Var);
                                    z2Var.f27390g = builder.buildPartial();
                                }
                                z2Var.f27387d |= 2;
                            } else if (!z2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = z2Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = z2Var;
                    throw e17;
                }
            } finally {
                if ((i16 & 2) != 0) {
                    z2Var.f27389f = Collections.unmodifiableList(z2Var.f27389f);
                }
                z2Var.unknownFields = saVarB.build();
                z2Var.makeExtensionsImmutable();
            }
        }
        return z2Var;
    }
}
