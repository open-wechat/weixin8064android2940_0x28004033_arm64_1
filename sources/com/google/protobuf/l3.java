package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class l3 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        n3 n3Var = new n3();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 10) {
                                y yVarM = d0Var.m();
                                n3Var.f26950d = 1 | n3Var.f26950d;
                                n3Var.f26951e = yVarM;
                            } else if (iF == 16) {
                                n3Var.f26950d |= 2;
                                n3Var.f26952f = d0Var.l();
                            } else if (!n3Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = n3Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = n3Var;
                    throw e17;
                }
            } finally {
                n3Var.unknownFields = saVarB.build();
                n3Var.makeExtensionsImmutable();
            }
        }
        return n3Var;
    }
}
