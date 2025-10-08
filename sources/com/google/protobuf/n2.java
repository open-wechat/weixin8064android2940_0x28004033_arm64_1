package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class n2 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        q2 q2Var = new q2();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 264) {
                            q2Var.f27057e |= 1;
                            q2Var.f27058f = d0Var.l();
                        } else if (iF == 272) {
                            int iO = d0Var.o();
                            if (p2.a(iO) == null) {
                                saVarB.g(34, iO);
                            } else {
                                q2Var.f27057e |= 2;
                                q2Var.f27059g = iO;
                            }
                        } else if (iF == 7994) {
                            if ((i16 & 4) == 0) {
                                q2Var.f27060h = new ArrayList();
                                i16 |= 4;
                            }
                            q2Var.f27060h.add(d0Var.v(o3.f26969q, t4Var));
                        } else if (!q2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = q2Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = q2Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 4) != 0) {
                    q2Var.f27060h = Collections.unmodifiableList(q2Var.f27060h);
                }
                q2Var.unknownFields = saVarB.build();
                q2Var.makeExtensionsImmutable();
            }
        }
        return q2Var;
    }
}
