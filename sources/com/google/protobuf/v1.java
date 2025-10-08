package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class v1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        z1 z1Var = new z1();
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
                            if (iF == 8) {
                                int iO = d0Var.o();
                                if (x1.a(iO) == null) {
                                    saVarB.g(1, iO);
                                } else {
                                    z1Var.f27376e = 1 | z1Var.f27376e;
                                    z1Var.f27377f = iO;
                                }
                            } else if (iF == 16) {
                                z1Var.f27376e |= 2;
                                z1Var.f27378g = d0Var.l();
                            } else if (iF == 24) {
                                z1Var.f27376e |= 16;
                                z1Var.f27381m = d0Var.l();
                            } else if (iF == 40) {
                                z1Var.f27376e |= 8;
                                z1Var.f27380i = d0Var.l();
                            } else if (iF == 48) {
                                int iO2 = d0Var.o();
                                if (y1.a(iO2) == null) {
                                    saVarB.g(6, iO2);
                                } else {
                                    z1Var.f27376e |= 4;
                                    z1Var.f27379h = iO2;
                                }
                            } else if (iF == 80) {
                                z1Var.f27376e |= 32;
                                z1Var.f27382n = d0Var.l();
                            } else if (iF == 7994) {
                                if ((i16 & 64) == 0) {
                                    z1Var.f27383o = new ArrayList();
                                    i16 |= 64;
                                }
                                z1Var.f27383o.add(d0Var.v(o3.f26969q, t4Var));
                            } else if (!z1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = z1Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = z1Var;
                    throw e17;
                }
            } finally {
                if ((i16 & 64) != 0) {
                    z1Var.f27383o = Collections.unmodifiableList(z1Var.f27383o);
                }
                z1Var.unknownFields = saVarB.build();
                z1Var.makeExtensionsImmutable();
            }
        }
        return z1Var;
    }
}
