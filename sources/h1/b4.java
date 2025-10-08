package h1;

import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;

/* loaded from: classes12.dex */
public abstract class b4 {

    /* renamed from: a */
    public static final long f257369a = i3.d.a(0, 0, 0, 0);

    /* renamed from: b */
    public static final float f257370b = 16;

    /* renamed from: c */
    public static final float f257371c = 12;

    /* renamed from: d */
    public static final v1.t f257372d;

    static {
        int i16 = v1.t.f377779a1;
        float f16 = 48;
        f257372d = z0.a3.d(v1.p.f377778d, f16, f16);
    }

    public static final void a(o4 type, String value, di5.p innerTextField, c3.t0 visualTransformation, di5.p pVar, di5.p pVar2, di5.p pVar3, di5.p pVar4, boolean z16, boolean z17, boolean z18, y0.n interactionSource, z0.d2 contentPadding, j3 colors, di5.p pVar5, j1.o oVar, int i16, int i17, int i18) {
        int i19;
        int i26;
        boolean z19;
        k0 k0Var;
        j1.y0 y0Var;
        di5.p pVar6;
        di5.p pVar7;
        di5.p pVar8;
        boolean z26;
        boolean z27;
        di5.p pVar9;
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(value, "value");
        kotlin.jvm.internal.o.g(innerTextField, "innerTextField");
        kotlin.jvm.internal.o.g(visualTransformation, "visualTransformation");
        kotlin.jvm.internal.o.g(interactionSource, "interactionSource");
        kotlin.jvm.internal.o.g(contentPadding, "contentPadding");
        kotlin.jvm.internal.o.g(colors, "colors");
        Object obj = j1.e1.f275590a;
        j1.y0 y0Var2 = (j1.y0) oVar;
        y0Var2.V(-712568069);
        if ((i18 & 1) != 0) {
            i19 = i16 | 6;
        } else if ((i16 & 14) == 0) {
            i19 = (y0Var2.e(type) ? 4 : 2) | i16;
        } else {
            i19 = i16;
        }
        if ((i18 & 2) != 0) {
            i19 |= 48;
        } else if ((i16 & 112) == 0) {
            i19 |= y0Var2.e(value) ? 32 : 16;
        }
        if ((i18 & 4) != 0) {
            i19 |= 384;
        } else if ((i16 & y61.h.CTRL_INDEX) == 0) {
            i19 |= y0Var2.e(innerTextField) ? 256 : 128;
        }
        if ((i18 & 8) != 0) {
            i19 |= 3072;
        } else if ((i16 & 7168) == 0) {
            i19 |= y0Var2.e(visualTransformation) ? 2048 : 1024;
        }
        if ((i18 & 16) != 0) {
            i19 |= 24576;
        } else if ((i16 & 57344) == 0) {
            i19 |= y0Var2.e(pVar) ? 16384 : 8192;
        }
        int i27 = i18 & 32;
        if (i27 != 0) {
            i19 |= 196608;
        } else if ((i16 & 458752) == 0) {
            i19 |= y0Var2.e(pVar2) ? 131072 : 65536;
        }
        int i28 = i18 & 64;
        if (i28 != 0) {
            i19 |= 1572864;
        } else if ((i16 & 3670016) == 0) {
            i19 |= y0Var2.e(pVar3) ? 1048576 : 524288;
        }
        int i29 = i18 & 128;
        if (i29 != 0) {
            i19 |= 12582912;
        } else if ((i16 & 29360128) == 0) {
            i19 |= y0Var2.e(pVar4) ? 8388608 : 4194304;
        }
        int i36 = i18 & 256;
        if (i36 != 0) {
            i19 |= 100663296;
        } else if ((i16 & 234881024) == 0) {
            i19 |= y0Var2.f(z16) ? 67108864 : TPMediaCodecProfileLevel.HEVCHighTierLevel62;
        }
        int i37 = i18 & 512;
        if (i37 != 0) {
            i19 |= 805306368;
        } else if ((i16 & 1879048192) == 0) {
            i19 |= y0Var2.f(z17) ? 536870912 : 268435456;
        }
        int i38 = i19;
        int i39 = i18 & 1024;
        if (i39 != 0) {
            i26 = i17 | 6;
        } else if ((i17 & 14) == 0) {
            i26 = i17 | (y0Var2.f(z18) ? 4 : 2);
        } else {
            i26 = i17;
        }
        if ((i18 & 2048) != 0) {
            i26 |= 48;
        } else if ((i17 & 112) == 0) {
            i26 |= y0Var2.e(interactionSource) ? 32 : 16;
        }
        int i46 = i26;
        if ((i18 & 4096) != 0) {
            i46 |= 384;
        } else if ((i17 & y61.h.CTRL_INDEX) == 0) {
            i46 |= y0Var2.e(contentPadding) ? 256 : 128;
        }
        if ((i18 & 8192) != 0) {
            i46 |= 3072;
        } else if ((i17 & 7168) == 0) {
            i46 |= y0Var2.e(colors) ? 2048 : 1024;
        }
        int i47 = i18 & 16384;
        if (i47 != 0) {
            i46 |= 24576;
        } else if ((i17 & 57344) == 0) {
            i46 |= y0Var2.e(pVar5) ? 16384 : 8192;
        }
        if ((i38 & 1533916891) == 306783378 && (46811 & i46) == 9362 && y0Var2.v()) {
            y0Var2.O();
            pVar6 = pVar2;
            pVar7 = pVar3;
            pVar8 = pVar4;
            z26 = z16;
            z27 = z17;
            z19 = z18;
            pVar9 = pVar5;
            y0Var = y0Var2;
        } else {
            di5.p pVar10 = i27 != 0 ? null : pVar2;
            di5.p pVar11 = i28 != 0 ? null : pVar3;
            di5.p pVar12 = i29 != 0 ? null : pVar4;
            boolean z28 = i36 != 0 ? false : z16;
            boolean z29 = i37 != 0 ? true : z17;
            z19 = i39 != 0 ? false : z18;
            di5.p pVar13 = i47 != 0 ? null : pVar5;
            y0Var2.U(511388516);
            boolean zE = y0Var2.e(value) | y0Var2.e(visualTransformation);
            Object objY = y0Var2.y();
            if (zE || objY == j1.n.f275719a) {
                objY = new c3.r0(new w2.d(value, null, null, 6, null), c3.u.f19337a);
                y0Var2.g0(objY);
            }
            y0Var2.o(false);
            String str = ((c3.r0) objY).f19333a.f388478d;
            if (((Boolean) y0.h.a(interactionSource, y0Var2, (i46 >> 3) & 14).getValue()).booleanValue()) {
                k0Var = k0.Focused;
            } else {
                k0Var = str.length() == 0 ? k0.UnfocusedEmpty : k0.UnfocusedNotEmpty;
            }
            k0 k0Var2 = k0Var;
            x3 x3Var = new x3(colors, z29, z19, interactionSource, i38, i46);
            j1.g3 g3Var = c5.f257390a;
            a5 a5Var = (a5) y0Var2.i(g3Var);
            w2.o1 o1Var = a5Var.f257346g;
            long jB = o1Var.b();
            long j16 = a2.y.f777j;
            boolean zC = a2.y.c(jB, j16);
            w2.o1 o1Var2 = a5Var.f257351l;
            boolean z36 = (zC && !a2.y.c(o1Var2.b(), j16)) || (!a2.y.c(o1Var.b(), j16) && a2.y.c(o1Var2.b(), j16));
            n4 n4Var = n4.f257617a;
            y0Var2.U(2129141006);
            long jB2 = ((a5) y0Var2.i(g3Var)).f257351l.b();
            if (z36) {
                if (!(jB2 != j16)) {
                    jB2 = ((a2.y) x3Var.invoke(k0Var2, y0Var2, 0)).f779a;
                }
            }
            long j17 = jB2;
            y0Var2.o(false);
            long jB3 = ((a5) y0Var2.i(g3Var)).f257346g.b();
            if (z36) {
                if (!(jB3 != j16)) {
                    jB3 = ((a2.y) x3Var.invoke(k0Var2, y0Var2, 0)).f779a;
                }
            }
            y0Var = y0Var2;
            n4Var.a(k0Var2, j17, jB3, x3Var, pVar != null, q1.i.b(y0Var, 341865432, true, new v3(pVar, pVar10, str, z19, i46, colors, z29, interactionSource, i38, pVar11, pVar12, type, innerTextField, z28, contentPadding, z36, pVar13)), y0Var, 1769472);
            pVar6 = pVar10;
            pVar7 = pVar11;
            pVar8 = pVar12;
            z26 = z28;
            z27 = z29;
            pVar9 = pVar13;
        }
        j1.e4 e4VarQ = y0Var.q();
        if (e4VarQ == null) {
            return;
        }
        ((j1.k3) e4VarQ).f275697d = new w3(type, value, innerTextField, visualTransformation, pVar, pVar6, pVar7, pVar8, z26, z27, z19, interactionSource, contentPadding, colors, pVar9, i16, i17, i18);
    }

    /* JADX WARN: Removed duplicated region for block: B:107:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:139:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void b(long r15, w2.o1 r17, java.lang.Float r18, di5.p r19, j1.o r20, int r21, int r22) {
        /*
            Method dump skipped, instructions count: 238
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: h1.b4.b(long, w2.o1, java.lang.Float, di5.p, j1.o, int, int):void");
    }

    public static final Object c(o2.t tVar) {
        kotlin.jvm.internal.o.g(tVar, "<this>");
        Object objG = tVar.g();
        o2.d0 d0Var = objG instanceof o2.d0 ? (o2.d0) objG : null;
        if (d0Var != null) {
            return ((o2.b0) d0Var).f315963d;
        }
        return null;
    }

    public static final int d(o2.m1 m1Var) {
        if (m1Var != null) {
            return m1Var.f316013e;
        }
        return 0;
    }

    public static final int e(o2.m1 m1Var) {
        if (m1Var != null) {
            return m1Var.f316012d;
        }
        return 0;
    }
}
