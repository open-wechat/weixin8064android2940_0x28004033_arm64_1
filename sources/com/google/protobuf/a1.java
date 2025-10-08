package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class a1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        c1 c1Var = new c1();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 8) {
                                c1Var.f26563d |= 1;
                                c1Var.f26564e = d0Var.t();
                            } else if (iF == 16) {
                                c1Var.f26563d |= 2;
                                c1Var.f26565f = d0Var.t();
                            } else if (!c1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = c1Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = c1Var;
                    throw e17;
                }
            } finally {
                c1Var.unknownFields = saVarB.build();
                c1Var.makeExtensionsImmutable();
            }
        }
        return c1Var;
    }
}
