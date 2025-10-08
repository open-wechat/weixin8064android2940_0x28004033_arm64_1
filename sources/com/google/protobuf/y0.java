package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class y0 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        d1 d1Var = new d1();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            y yVarM = d0Var.m();
                            d1Var.f26613d = 1 | d1Var.f26613d;
                            d1Var.f26614e = yVarM;
                        } else if (iF == 18) {
                            if ((i16 & 2) == 0) {
                                d1Var.f26615f = new ArrayList();
                                i16 |= 2;
                            }
                            d1Var.f26615f.add(d0Var.v(j1.f26833m, t4Var));
                        } else if (iF == 26) {
                            f1 builder = (d1Var.f26613d & 2) != 0 ? d1Var.f26616g.toBuilder() : null;
                            g1 g1Var = (g1) d0Var.v(g1.f26712n, t4Var);
                            d1Var.f26616g = g1Var;
                            if (builder != null) {
                                builder.l(g1Var);
                                d1Var.f26616g = builder.buildPartial();
                            }
                            d1Var.f26613d |= 2;
                        } else if (iF == 34) {
                            if ((i16 & 8) == 0) {
                                d1Var.f26617h = new ArrayList();
                                i16 |= 8;
                            }
                            d1Var.f26617h.add(d0Var.v(c1.f26562i, t4Var));
                        } else if (iF == 42) {
                            y yVarM2 = d0Var.m();
                            if ((i16 & 16) == 0) {
                                d1Var.f26618i = new f7();
                                i16 |= 16;
                            }
                            d1Var.f26618i.i(yVarM2);
                        } else if (!d1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = d1Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = d1Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 2) != 0) {
                    d1Var.f26615f = Collections.unmodifiableList(d1Var.f26615f);
                }
                if ((i16 & 8) != 0) {
                    d1Var.f26617h = Collections.unmodifiableList(d1Var.f26617h);
                }
                if ((i16 & 16) != 0) {
                    d1Var.f26618i = d1Var.f26618i.b();
                }
                d1Var.unknownFields = saVarB.build();
                d1Var.makeExtensionsImmutable();
            }
        }
        return d1Var;
    }
}
