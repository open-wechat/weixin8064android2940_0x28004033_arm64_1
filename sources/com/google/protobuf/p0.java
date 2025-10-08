package com.google.protobuf;

import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class p0 extends g {
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        x0 x0Var = new x0();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        int i16 = 0;
        while (!z16) {
            try {
                try {
                    int iF = d0Var.F();
                    switch (iF) {
                        case 0:
                            z16 = true;
                        case 10:
                            y yVarM = d0Var.m();
                            x0Var.f27271d = 1 | x0Var.f27271d;
                            x0Var.f27272e = yVarM;
                        case 18:
                            if ((i16 & 2) == 0) {
                                x0Var.f27273f = new ArrayList();
                                i16 |= 2;
                            }
                            x0Var.f27273f.add(d0Var.v(u1.f27176u, t4Var));
                        case 26:
                            if ((i16 & 8) == 0) {
                                x0Var.f27275h = new ArrayList();
                                i16 |= 8;
                            }
                            x0Var.f27275h.add(d0Var.v(x0.f27270t, t4Var));
                        case 34:
                            if ((i16 & 16) == 0) {
                                x0Var.f27276i = new ArrayList();
                                i16 |= 16;
                            }
                            x0Var.f27276i.add(d0Var.v(d1.f26612o, t4Var));
                        case 42:
                            if ((i16 & 32) == 0) {
                                x0Var.f27277m = new ArrayList();
                                i16 |= 32;
                            }
                            x0Var.f27277m.add(d0Var.v(t0.f27124m, t4Var));
                        case 50:
                            if ((i16 & 4) == 0) {
                                x0Var.f27274g = new ArrayList();
                                i16 |= 4;
                            }
                            x0Var.f27274g.add(d0Var.v(u1.f27176u, t4Var));
                        case 58:
                            i2 builder = (x0Var.f27271d & 2) != 0 ? x0Var.f27279o.toBuilder() : null;
                            j2 j2Var = (j2) d0Var.v(j2.f26840p, t4Var);
                            x0Var.f27279o = j2Var;
                            if (builder != null) {
                                builder.l(j2Var);
                                x0Var.f27279o = builder.buildPartial();
                            }
                            x0Var.f27271d |= 2;
                        case 66:
                            if ((i16 & 64) == 0) {
                                x0Var.f27278n = new ArrayList();
                                i16 |= 64;
                            }
                            x0Var.f27278n.add(d0Var.v(t2.f27151i, t4Var));
                        case 74:
                            if ((i16 & 256) == 0) {
                                x0Var.f27280p = new ArrayList();
                                i16 |= 256;
                            }
                            x0Var.f27280p.add(d0Var.v(w0.f27244i, t4Var));
                        case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                            y yVarM2 = d0Var.m();
                            if ((i16 & 512) == 0) {
                                x0Var.f27281q = new f7();
                                i16 |= 512;
                            }
                            x0Var.f27281q.i(yVarM2);
                        default:
                            if (!x0Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                z16 = true;
                            }
                    }
                } catch (y6 e16) {
                    e16.f27355d = x0Var;
                    throw e16;
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = x0Var;
                    throw y6Var;
                }
            } finally {
                if ((i16 & 2) != 0) {
                    x0Var.f27273f = Collections.unmodifiableList(x0Var.f27273f);
                }
                if ((i16 & 8) != 0) {
                    x0Var.f27275h = Collections.unmodifiableList(x0Var.f27275h);
                }
                if ((i16 & 16) != 0) {
                    x0Var.f27276i = Collections.unmodifiableList(x0Var.f27276i);
                }
                if ((i16 & 32) != 0) {
                    x0Var.f27277m = Collections.unmodifiableList(x0Var.f27277m);
                }
                if ((i16 & 4) != 0) {
                    x0Var.f27274g = Collections.unmodifiableList(x0Var.f27274g);
                }
                if ((i16 & 64) != 0) {
                    x0Var.f27278n = Collections.unmodifiableList(x0Var.f27278n);
                }
                if ((i16 & 256) != 0) {
                    x0Var.f27280p = Collections.unmodifiableList(x0Var.f27280p);
                }
                if ((i16 & 512) != 0) {
                    x0Var.f27281q = x0Var.f27281q.b();
                }
                x0Var.unknownFields = saVarB.build();
                x0Var.makeExtensionsImmutable();
            }
        }
        return x0Var;
    }
}
