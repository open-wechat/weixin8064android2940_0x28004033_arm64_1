package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class r2 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        t2 t2Var = new t2();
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
                            t2Var.f27152d = 1 | t2Var.f27152d;
                            t2Var.f27153e = yVarM;
                        } else if (iF == 18) {
                            v2 builder = (t2Var.f27152d & 2) != 0 ? t2Var.f27154f.toBuilder() : null;
                            w2 w2Var = (w2) d0Var.v(w2.f27259h, t4Var);
                            t2Var.f27154f = w2Var;
                            if (builder != null) {
                                builder.l(w2Var);
                                t2Var.f27154f = builder.buildPartial();
                            }
                            t2Var.f27152d |= 2;
                        } else if (!t2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = t2Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = t2Var;
                    throw y6Var;
                }
            } finally {
                t2Var.unknownFields = saVarB.build();
                t2Var.makeExtensionsImmutable();
            }
        }
        return t2Var;
    }
}
