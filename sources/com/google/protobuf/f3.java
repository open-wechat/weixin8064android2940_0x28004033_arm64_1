package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class f3 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        h3 h3Var = new h3();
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
                                if ((i16 & 1) == 0) {
                                    h3Var.f26768e = l6.newIntList();
                                    i16 |= 1;
                                }
                                ((m6) h3Var.f26768e).e(d0Var.t());
                            } else if (iF == 10) {
                                int iK = d0Var.k(d0Var.x());
                                if ((i16 & 1) == 0 && d0Var.d() > 0) {
                                    h3Var.f26768e = l6.newIntList();
                                    i16 |= 1;
                                }
                                while (d0Var.d() > 0) {
                                    ((m6) h3Var.f26768e).e(d0Var.t());
                                }
                                d0Var.j(iK);
                            } else if (iF == 16) {
                                if ((i16 & 2) == 0) {
                                    h3Var.f26770g = l6.newIntList();
                                    i16 |= 2;
                                }
                                ((m6) h3Var.f26770g).e(d0Var.t());
                            } else if (iF == 18) {
                                int iK2 = d0Var.k(d0Var.x());
                                if ((i16 & 2) == 0 && d0Var.d() > 0) {
                                    h3Var.f26770g = l6.newIntList();
                                    i16 |= 2;
                                }
                                while (d0Var.d() > 0) {
                                    ((m6) h3Var.f26770g).e(d0Var.t());
                                }
                                d0Var.j(iK2);
                            } else if (iF == 26) {
                                y yVarM = d0Var.m();
                                h3Var.f26767d = 1 | h3Var.f26767d;
                                h3Var.f26772i = yVarM;
                            } else if (iF == 34) {
                                y yVarM2 = d0Var.m();
                                h3Var.f26767d |= 2;
                                h3Var.f26773m = yVarM2;
                            } else if (iF == 50) {
                                y yVarM3 = d0Var.m();
                                if ((i16 & 16) == 0) {
                                    h3Var.f26774n = new f7();
                                    i16 |= 16;
                                }
                                h3Var.f26774n.i(yVarM3);
                            } else if (!h3Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = h3Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = h3Var;
                    throw e17;
                }
            } finally {
                if ((i16 & 1) != 0) {
                    ((h) h3Var.f26768e).f26761d = false;
                }
                if ((i16 & 2) != 0) {
                    ((h) h3Var.f26770g).f26761d = false;
                }
                if ((i16 & 16) != 0) {
                    h3Var.f26774n = h3Var.f26774n.b();
                }
                h3Var.unknownFields = saVarB.build();
                h3Var.makeExtensionsImmutable();
            }
        }
        return h3Var;
    }
}
