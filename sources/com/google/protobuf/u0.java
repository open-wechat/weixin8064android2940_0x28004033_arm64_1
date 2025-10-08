package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class u0 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        w0 w0Var = new w0();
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
                                w0Var.f27245d |= 1;
                                w0Var.f27246e = d0Var.t();
                            } else if (iF == 16) {
                                w0Var.f27245d |= 2;
                                w0Var.f27247f = d0Var.t();
                            } else if (!w0Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = w0Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = w0Var;
                    throw e17;
                }
            } finally {
                w0Var.unknownFields = saVarB.build();
                w0Var.makeExtensionsImmutable();
            }
        }
        return w0Var;
    }
}
