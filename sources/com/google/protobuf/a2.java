package com.google.protobuf;

import com.tencent.qqmusic.mediaplayer.PlayerException;
import com.tencent.thumbplayer.core.common.TPCodecParamers;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes14.dex */
public class a2 extends g {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v13 */
    /* JADX WARN: Type inference failed for: r4v15 */
    /* JADX WARN: Type inference failed for: r4v17 */
    /* JADX WARN: Type inference failed for: r4v19 */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v7 */
    /* JADX WARN: Type inference failed for: r4v9 */
    @Override // com.google.protobuf.e9
    public Object parsePartialFrom(d0 d0Var, t4 t4Var) {
        c2 c2Var = new c2();
        t4Var.getClass();
        sa saVarB = wa.b();
        boolean z16 = false;
        char c16 = 0;
        while (!z16) {
            try {
                try {
                    try {
                        int iF = d0Var.F();
                        switch (iF) {
                            case 0:
                                z16 = true;
                            case 10:
                                y yVarM = d0Var.m();
                                c2Var.f26569d |= 1;
                                c2Var.f26570e = yVarM;
                            case 18:
                                y yVarM2 = d0Var.m();
                                c2Var.f26569d |= 2;
                                c2Var.f26571f = yVarM2;
                            case 26:
                                y yVarM3 = d0Var.m();
                                int i16 = (c16 == true ? 1 : 0) & 4;
                                c16 = c16;
                                if (i16 == 0) {
                                    c2Var.f26572g = new f7();
                                    c16 = (c16 == true ? 1 : 0) | 4;
                                }
                                c2Var.f26572g.i(yVarM3);
                            case 34:
                                int i17 = (c16 == true ? 1 : 0) & 32;
                                c16 = c16;
                                if (i17 == 0) {
                                    c2Var.f26575m = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | ' ';
                                }
                                c2Var.f26575m.add(d0Var.v(x0.f27270t, t4Var));
                            case 42:
                                int i18 = (c16 == true ? 1 : 0) & 64;
                                c16 = c16;
                                if (i18 == 0) {
                                    c2Var.f26576n = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '@';
                                }
                                c2Var.f26576n.add(d0Var.v(d1.f26612o, t4Var));
                            case 50:
                                int i19 = (c16 == true ? 1 : 0) & 128;
                                c16 = c16;
                                if (i19 == 0) {
                                    c2Var.f26577o = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0080';
                                }
                                c2Var.f26577o.add(d0Var.v(z2.f27386m, t4Var));
                            case 58:
                                int i26 = (c16 == true ? 1 : 0) & 256;
                                c16 = c16;
                                if (i26 == 0) {
                                    c2Var.f26578p = new ArrayList();
                                    c16 = (c16 == true ? 1 : 0) | '\u0100';
                                }
                                c2Var.f26578p.add(d0Var.v(u1.f27176u, t4Var));
                            case 66:
                                e2 builder = (c2Var.f26569d & 4) != 0 ? c2Var.f26579q.toBuilder() : null;
                                g2 g2Var = (g2) d0Var.v(g2.F, t4Var);
                                c2Var.f26579q = g2Var;
                                if (builder != null) {
                                    builder.l(g2Var);
                                    c2Var.f26579q = builder.buildPartial();
                                }
                                c2Var.f26569d |= 4;
                            case 74:
                                e3 builder2 = (c2Var.f26569d & 8) != 0 ? c2Var.f26580r.toBuilder() : null;
                                i3 i3Var = (i3) d0Var.v(i3.f26804g, t4Var);
                                c2Var.f26580r = i3Var;
                                if (builder2 != null) {
                                    builder2.f(i3Var);
                                    c2Var.f26580r = builder2.buildPartial();
                                }
                                c2Var.f26569d |= 8;
                            case 80:
                                int i27 = (c16 == true ? 1 : 0) & 8;
                                c16 = c16;
                                if (i27 == 0) {
                                    c2Var.f26573h = l6.newIntList();
                                    c16 = (c16 == true ? 1 : 0) | '\b';
                                }
                                ((m6) c2Var.f26573h).e(d0Var.t());
                            case PlayerException.EXCEPTION_TYPE_ERROR_CREATE_JAVA_DATASOURCE /* 82 */:
                                int iK = d0Var.k(d0Var.x());
                                int i28 = (c16 == true ? 1 : 0) & 8;
                                c16 = c16;
                                if (i28 == 0) {
                                    c16 = c16;
                                    if (d0Var.d() > 0) {
                                        c2Var.f26573h = l6.newIntList();
                                        c16 = (c16 == true ? 1 : 0) | '\b';
                                    }
                                }
                                while (d0Var.d() > 0) {
                                    ((m6) c2Var.f26573h).e(d0Var.t());
                                }
                                d0Var.j(iK);
                            case TPCodecParamers.TP_PROFILE_H264_EXTENDED /* 88 */:
                                int i29 = (c16 == true ? 1 : 0) & 16;
                                c16 = c16;
                                if (i29 == 0) {
                                    c2Var.f26574i = l6.newIntList();
                                    c16 = (c16 == true ? 1 : 0) | 16;
                                }
                                ((m6) c2Var.f26574i).e(d0Var.t());
                            case 90:
                                int iK2 = d0Var.k(d0Var.x());
                                int i36 = (c16 == true ? 1 : 0) & 16;
                                c16 = c16;
                                if (i36 == 0) {
                                    c16 = c16;
                                    if (d0Var.d() > 0) {
                                        c2Var.f26574i = l6.newIntList();
                                        c16 = (c16 == true ? 1 : 0) | 16;
                                    }
                                }
                                while (d0Var.d() > 0) {
                                    ((m6) c2Var.f26574i).e(d0Var.t());
                                }
                                d0Var.j(iK2);
                            case 98:
                                y yVarM4 = d0Var.m();
                                c2Var.f26569d |= 16;
                                c2Var.f26581s = yVarM4;
                            default:
                                if (!c2Var.parseUnknownField(d0Var, saVarB, t4Var, iF)) {
                                    z16 = true;
                                }
                        }
                    } catch (y6 e16) {
                        e16.f27355d = c2Var;
                        throw e16;
                    }
                } catch (IOException e17) {
                    y6 y6Var = new y6(e17);
                    y6Var.f27355d = c2Var;
                    throw y6Var;
                }
            } finally {
                if (((c16 == true ? 1 : 0) & 4) != 0) {
                    c2Var.f26572g = c2Var.f26572g.b();
                }
                if (((c16 == true ? 1 : 0) & 32) != 0) {
                    c2Var.f26575m = Collections.unmodifiableList(c2Var.f26575m);
                }
                if (((c16 == true ? 1 : 0) & 64) != 0) {
                    c2Var.f26576n = Collections.unmodifiableList(c2Var.f26576n);
                }
                if (((c16 == true ? 1 : 0) & 128) != 0) {
                    c2Var.f26577o = Collections.unmodifiableList(c2Var.f26577o);
                }
                if (((c16 == true ? 1 : 0) & 256) != 0) {
                    c2Var.f26578p = Collections.unmodifiableList(c2Var.f26578p);
                }
                if (((c16 == true ? 1 : 0) & 8) != 0) {
                    ((h) c2Var.f26573h).f26761d = false;
                }
                if (((c16 == true ? 1 : 0) & 16) != 0) {
                    ((h) c2Var.f26574i).f26761d = false;
                }
                c2Var.unknownFields = saVarB.build();
                c2Var.makeExtensionsImmutable();
            }
        }
        return c2Var;
    }
}
