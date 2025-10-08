package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class k1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        m1 m1Var = new m1();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 8) {
                            m1Var.f26926e |= 1;
                            m1Var.f26927f = d0Var.l();
                        } else if (iF == 7994) {
                            if ((i16 & 2) == 0) {
                                m1Var.f26928g = new ArrayList();
                                i16 |= 2;
                            }
                            m1Var.f26928g.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!m1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = m1Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = m1Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 2) != 0) {
                    m1Var.f26928g = Collections.unmodifiableList(m1Var.f26928g);
                }
                m1Var.unknownFields = saVarB.build();
                m1Var.makeExtensionsImmutable();
            }
        }
        return m1Var;
    }
}
