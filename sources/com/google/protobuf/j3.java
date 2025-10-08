package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class j3 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        o3 o3Var = new o3();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        boolean z17 = false;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        if (iF != 0) {
                            if (iF == 18) {
                                if (!(z17 & true)) {
                                    o3Var.f26971e = new ArrayList();
                                    z17 |= true;
                                }
                                o3Var.f26971e.add(d0Var.v(n3.f26949i, t4Var));
                            } else if (iF == 26) {
                                y yVarM = d0Var.m();
                                o3Var.f26970d |= 1;
                                o3Var.f26972f = yVarM;
                            } else if (iF == 32) {
                                o3Var.f26970d |= 2;
                                o3Var.f26973g = d0Var.H();
                            } else if (iF == 40) {
                                o3Var.f26970d |= 4;
                                o3Var.f26974h = d0Var.u();
                            } else if (iF == 49) {
                                o3Var.f26970d |= 8;
                                o3Var.f26975i = d0Var.n();
                            } else if (iF == 58) {
                                o3Var.f26970d |= 16;
                                o3Var.f26976m = d0Var.m();
                            } else if (iF == 66) {
                                y yVarM2 = d0Var.m();
                                o3Var.f26970d = 32 | o3Var.f26970d;
                                o3Var.f26977n = yVarM2;
                            } else if (!o3Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                            }
                        }
                        z16 = true;
                    } catch (IOException e16) {
                        y6 y6Var = new y6(e16);
                        y6Var.f27355d = o3Var;
                        throw y6Var;
                    }
                } catch (y6 e17) {
                    e17.f27355d = o3Var;
                    throw e17;
                }
            } finally {
                if (z17 & true) {
                    o3Var.f26971e = Collections.unmodifiableList(o3Var.f26971e);
                }
                o3Var.unknownFields = saVarB.build();
                o3Var.makeExtensionsImmutable();
            }
        }
        return o3Var;
    }
}
