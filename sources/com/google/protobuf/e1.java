package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class e1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        g1 g1Var = new g1();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 16) {
                            g1Var.f26713e |= 1;
                            g1Var.f26714f = d0Var.l();
                        } else if (iF == 24) {
                            g1Var.f26713e |= 2;
                            g1Var.f26715g = d0Var.l();
                        } else if (iF == 7994) {
                            if ((i16 & 4) == 0) {
                                g1Var.f26716h = new ArrayList();
                                i16 |= 4;
                            }
                            g1Var.f26716h.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!g1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = g1Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = g1Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 4) != 0) {
                    g1Var.f26716h = Collections.unmodifiableList(g1Var.f26716h);
                }
                g1Var.unknownFields = saVarB.build();
                g1Var.makeExtensionsImmutable();
            }
        }
        return g1Var;
    }
}
