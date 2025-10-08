package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class h1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        j1 j1Var = new j1();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            y yVarM = d0Var.m();
                            j1Var.f26834d = 1 | j1Var.f26834d;
                            j1Var.f26835e = yVarM;
                        } else if (iF == 16) {
                            j1Var.f26834d |= 2;
                            j1Var.f26836f = d0Var.t();
                        } else if (iF == 26) {
                            l1 builder = (j1Var.f26834d & 4) != 0 ? j1Var.f26837g.toBuilder() : null;
                            m1 m1Var = (m1) d0Var.v(m1.f26925m, t4Var);
                            j1Var.f26837g = m1Var;
                            if (builder != null) {
                                builder.l(m1Var);
                                j1Var.f26837g = builder.buildPartial();
                            }
                            j1Var.f26834d |= 4;
                        } else if (!j1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = j1Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = j1Var;
                    throw y6Var;
                }
            } finally {
                j1Var.unknownFields = saVarB.build();
                j1Var.makeExtensionsImmutable();
            }
        }
        return j1Var;
    }
}
