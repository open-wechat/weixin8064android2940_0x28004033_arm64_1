package com.google.protobuf;

import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.IOException;

/* loaded from: classes14.dex */
public class q1 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        u1 u1Var = new u1();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    switch (iF) {
                        case 0:
                            z16 = true;
                        case 10:
                            y yVarM = d0Var.m();
                            u1Var.f27177d = 1 | u1Var.f27177d;
                            u1Var.f27178e = yVarM;
                        case 18:
                            y yVarM2 = d0Var.m();
                            u1Var.f27177d |= 32;
                            u1Var.f27183m = yVarM2;
                        case 24:
                            u1Var.f27177d |= 2;
                            u1Var.f27179f = d0Var.t();
                        case 32:
                            int iO = d0Var.o();
                            if (s1.a(iO) == null) {
                                saVarB.g(4, iO);
                            } else {
                                u1Var.f27177d |= 4;
                                u1Var.f27180g = iO;
                            }
                        case 40:
                            int iO2 = d0Var.o();
                            if (t1.a(iO2) == null) {
                                saVarB.g(5, iO2);
                            } else {
                                u1Var.f27177d |= 8;
                                u1Var.f27181h = iO2;
                            }
                        case 50:
                            y yVarM3 = d0Var.m();
                            u1Var.f27177d |= 16;
                            u1Var.f27182i = yVarM3;
                        case 58:
                            y yVarM4 = d0Var.m();
                            u1Var.f27177d |= 64;
                            u1Var.f27184n = yVarM4;
                        case 66:
                            w1 builder = (u1Var.f27177d & 512) != 0 ? u1Var.f27187q.toBuilder() : null;
                            z1 z1Var = (z1) d0Var.v(z1.f27375r, t4Var);
                            u1Var.f27187q = z1Var;
                            if (builder != null) {
                                builder.l(z1Var);
                                u1Var.f27187q = builder.buildPartial();
                            }
                            u1Var.f27177d |= 512;
                        case 72:
                            u1Var.f27177d |= 128;
                            u1Var.f27185o = d0Var.t();
                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                            y yVarM5 = d0Var.m();
                            u1Var.f27177d |= 256;
                            u1Var.f27186p = yVarM5;
                        case 136:
                            u1Var.f27177d |= 1024;
                            u1Var.f27188r = d0Var.l();
                        default:
                            if (!u1Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                z16 = true;
                            }
                    }
                } catch (y6 e16) {
                    e16.f27355d = u1Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = u1Var;
                    throw y6Var;
                }
            } finally {
                u1Var.unknownFields = saVarB.build();
                u1Var.makeExtensionsImmutable();
            }
        }
        return u1Var;
    }
}
