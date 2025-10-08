package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class k2 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        m2 m2Var = new m2();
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
                                m2Var.f26932d = 1 | m2Var.f26932d;
                                m2Var.f26933e = yVarM;
                            } else if (iF == 18) {
                                y yVarM2 = d0Var.m();
                                m2Var.f26932d |= 2;
                                m2Var.f26934f = yVarM2;
                            } else if (iF == 26) {
                                y yVarM3 = d0Var.m();
                                m2Var.f26932d |= 4;
                                m2Var.f26935g = yVarM3;
                            } else if (iF == 34) {
                                o2 builder = (m2Var.f26932d & 8) != 0 ? m2Var.f26936h.toBuilder() : null;
                                q2 q2Var = (q2) d0Var.v(q2.f27056n, t4Var);
                                m2Var.f26936h = q2Var;
                                if (builder != null) {
                                    builder.l(q2Var);
                                    m2Var.f26936h = builder.buildPartial();
                                }
                                m2Var.f26932d |= 8;
                            } else if (iF == 40) {
                                m2Var.f26932d |= 16;
                                m2Var.f26937i = d0Var.l();
                            } else if (iF == 48) {
                                m2Var.f26932d |= 32;
                                m2Var.f26938m = d0Var.l();
                            } else if (!m2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = m2Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = m2Var;
                    throw e17;
                }
            } finally {
                m2Var.unknownFields = saVarB.build();
                m2Var.makeExtensionsImmutable();
            }
        }
        return m2Var;
    }
}
