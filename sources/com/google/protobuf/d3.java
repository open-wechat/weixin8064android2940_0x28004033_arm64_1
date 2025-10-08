package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class d3 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        i3 i3Var = new i3();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    if (iF != 0) {
                        if (iF == 10) {
                            if (!(z17 & true)) {
                                i3Var.f26805d = new ArrayList();
                                z17 |= true;
                            }
                            i3Var.f26805d.add(d0Var.v(h3.f26766q, t4Var));
                        } else if (!i3Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                        }
                    }
                    z16 = true;
                } catch (y6 e16) {
                    e16.f27355d = i3Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = i3Var;
                    throw y6Var;
                }
            } finally {
                if (z17 & true) {
                    i3Var.f26805d = Collections.unmodifiableList(i3Var.f26805d);
                }
                i3Var.unknownFields = saVarB.build();
                i3Var.makeExtensionsImmutable();
            }
        }
        return i3Var;
    }
}
