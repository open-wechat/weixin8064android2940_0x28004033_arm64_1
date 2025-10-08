package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class d2 extends g {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v3 */
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        g2 g2Var = new g2();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        char c16 = 0;
        while (true) {
            char c17 = 0;
            ?? unknownField = 1048576;
            if (z16) {
                return g2Var;
            }
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        switch (iF) {
                            case 0:
                                z16 = true;
                            case 10:
                                y yVarM = d0Var.m();
                                g2Var.f26718e = 1 | g2Var.f26718e;
                                g2Var.f26719f = yVarM;
                            case 66:
                                y yVarM2 = d0Var.m();
                                g2Var.f26718e |= 2;
                                g2Var.f26720g = yVarM2;
                            case 72:
                                int iO = d0Var.o();
                                if (f2.a(iO) == null) {
                                    saVarB.g(9, iO);
                                } else {
                                    g2Var.f26718e |= 32;
                                    g2Var.f26724n = iO;
                                }
                            case 80:
                                g2Var.f26718e |= 4;
                                g2Var.f26721h = d0Var.l();
                            case 90:
                                y yVarM3 = d0Var.m();
                                g2Var.f26718e |= 64;
                                g2Var.f26725o = yVarM3;
                            case 128:
                                g2Var.f26718e |= 128;
                                g2Var.f26726p = d0Var.l();
                            case 136:
                                g2Var.f26718e |= 256;
                                g2Var.f26727q = d0Var.l();
                            case 144:
                                g2Var.f26718e |= 512;
                                g2Var.f26728r = d0Var.l();
                            case 160:
                                g2Var.f26718e |= 8;
                                g2Var.f26722i = d0Var.l();
                            case 184:
                                g2Var.f26718e |= 2048;
                                g2Var.f26730t = d0Var.l();
                            case 216:
                                g2Var.f26718e |= 16;
                                g2Var.f26723m = d0Var.l();
                            case 248:
                                g2Var.f26718e |= 4096;
                                g2Var.f26731u = d0Var.l();
                            case com.tencent.mm.plugin.appbrand.jsapi.audio.a0.CTRL_INDEX /* 290 */:
                                y yVarM4 = d0Var.m();
                                g2Var.f26718e |= 8192;
                                g2Var.f26732v = yVarM4;
                            case com.tencent.mm.plugin.appbrand.jsapi.webview.t.CTRL_INDEX /* 298 */:
                                y yVarM5 = d0Var.m();
                                g2Var.f26718e |= 16384;
                                g2Var.f26733w = yVarM5;
                            case 314:
                                y yVarM6 = d0Var.m();
                                g2Var.f26718e |= 32768;
                                g2Var.f26734x = yVarM6;
                            case 322:
                                y yVarM7 = d0Var.m();
                                g2Var.f26718e |= 65536;
                                g2Var.f26735y = yVarM7;
                            case 330:
                                y yVarM8 = d0Var.m();
                                g2Var.f26718e |= 131072;
                                g2Var.f26736z = yVarM8;
                            case 336:
                                g2Var.f26718e |= 1024;
                                g2Var.f26729s = d0Var.l();
                            case com.tencent.mm.plugin.appbrand.jsapi.nfc.m.CTRL_INDEX /* 354 */:
                                y yVarM9 = d0Var.m();
                                g2Var.f26718e |= 262144;
                                g2Var.A = yVarM9;
                            case 362:
                                y yVarM10 = d0Var.m();
                                g2Var.f26718e |= 524288;
                                g2Var.B = yVarM10;
                            case 7994:
                                int i16 = (c16 == true ? 1 : 0) & 1048576;
                                c16 = c16;
                                if (i16 == 0) {
                                    g2Var.C = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | 0;
                                }
                                g2Var.C.add(d0Var.v(o3.f26969q, t4Var));
                            default:
                                unknownField = g2Var.parseUnknownField(d0Var, saVarB, t4Var, iF);
                                if (unknownField == 0) {
                                    z16 = true;
                                }
                        }
                    } catch (y6 e16) {
                        e16.f27355d = g2Var;
                        throw e16;
                    }
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = g2Var;
                    throw y6Var;
                }
            } finally {
                if (((c16 == true ? 1 : 0) & unknownField) != 0) {
                    g2Var.C = Collections.unmodifiableList(g2Var.C);
                }
                g2Var.unknownFields = saVarB.build();
                g2Var.makeExtensionsImmutable();
            }
        }
    }
}
