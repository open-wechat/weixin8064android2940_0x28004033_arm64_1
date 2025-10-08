package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public class r0 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        t0 t0Var = new t0();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            t0Var.f27125d |= 1;
                            t0Var.f27126e = d0Var.t();
                        } else if (iF == 16) {
                            t0Var.f27125d |= 2;
                            t0Var.f27127f = d0Var.t();
                        } else if (iF == 26) {
                            o1 builder = (t0Var.f27125d & 4) != 0 ? t0Var.f27128g.toBuilder() : null;
                            p1 p1Var = (p1) d0Var.v(p1.f26989h, t4Var);
                            t0Var.f27128g = p1Var;
                            if (builder != null) {
                                builder.l(p1Var);
                                t0Var.f27128g = builder.buildPartial();
                            }
                            t0Var.f27125d |= 4;
                        } else if (!t0Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = t0Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = t0Var;
                    throw y6Var;
                }
            } finally {
                t0Var.unknownFields = saVarB.build();
                t0Var.makeExtensionsImmutable();
            }
        }
        return t0Var;
    }
}
