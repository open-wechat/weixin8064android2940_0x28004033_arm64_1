package com.google.protobuf;

import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.qqmusic.mediaplayer.PlayerException;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import sun.misc.Unsafe;

/* loaded from: classes14.dex */
public final class x8 implements q9 {

    /* renamed from: r, reason: collision with root package name */
    public static final int[] f27301r = new int[0];

    /* renamed from: s, reason: collision with root package name */
    public static final Unsafe f27302s = ib.p();

    /* renamed from: a, reason: collision with root package name */
    public final int[] f27303a;

    /* renamed from: b, reason: collision with root package name */
    public final Object[] f27304b;

    /* renamed from: c, reason: collision with root package name */
    public final int f27305c;

    /* renamed from: d, reason: collision with root package name */
    public final int f27306d;

    /* renamed from: e, reason: collision with root package name */
    public final o8 f27307e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f27308f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f27309g;

    /* renamed from: h, reason: collision with root package name */
    public final boolean f27310h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f27311i;

    /* renamed from: j, reason: collision with root package name */
    public final int[] f27312j;

    /* renamed from: k, reason: collision with root package name */
    public final int f27313k;

    /* renamed from: l, reason: collision with root package name */
    public final int f27314l;

    /* renamed from: m, reason: collision with root package name */
    public final a9 f27315m;

    /* renamed from: n, reason: collision with root package name */
    public final k7 f27316n;

    /* renamed from: o, reason: collision with root package name */
    public final qa f27317o;

    /* renamed from: p, reason: collision with root package name */
    public final u4 f27318p;

    /* renamed from: q, reason: collision with root package name */
    public final f8 f27319q;

    public x8(int[] iArr, Object[] objArr, int i16, int i17, o8 o8Var, boolean z16, boolean z17, int[] iArr2, int i18, int i19, a9 a9Var, k7 k7Var, qa qaVar, u4 u4Var, f8 f8Var) {
        this.f27303a = iArr;
        this.f27304b = objArr;
        this.f27305c = i16;
        this.f27306d = i17;
        this.f27309g = o8Var instanceof n5;
        this.f27310h = z16;
        this.f27308f = u4Var != null && u4Var.e(o8Var);
        this.f27311i = z17;
        this.f27312j = iArr2;
        this.f27313k = i18;
        this.f27314l = i19;
        this.f27315m = a9Var;
        this.f27316n = k7Var;
        this.f27317o = qaVar;
        this.f27318p = u4Var;
        this.f27307e = o8Var;
        this.f27319q = f8Var;
    }

    public static int A(Object obj, long j16) {
        return ((Integer) ib.o(obj, j16)).intValue();
    }

    public static long B(Object obj, long j16) {
        return ((Long) ib.o(obj, j16)).longValue();
    }

    public static Field L(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException unused) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            String name = cls.getName();
            String string = Arrays.toString(declaredFields);
            StringBuilder sb6 = new StringBuilder(String.valueOf(str).length() + 40 + name.length() + String.valueOf(string).length());
            sb6.append("Field ");
            sb6.append(str);
            sb6.append(" for ");
            sb6.append(name);
            sb6.append(" not found. Known fields are ");
            sb6.append(string);
            throw new RuntimeException(sb6.toString());
        }
    }

    public static xa o(Object obj) {
        n5 n5Var = (n5) obj;
        xa xaVar = n5Var.unknownFields;
        if (xaVar != xa.f27322f) {
            return xaVar;
        }
        xa xaVar2 = new xa();
        n5Var.unknownFields = xaVar2;
        return xaVar2;
    }

    public static List t(Object obj, long j16) {
        return (List) ib.o(obj, j16);
    }

    public static x8 x(Class cls, l8 l8Var, a9 a9Var, k7 k7Var, qa qaVar, u4 u4Var, f8 f8Var) {
        if (l8Var instanceof k9) {
            return y((k9) l8Var, a9Var, k7Var, qaVar, u4Var, f8Var);
        }
        ca caVar = (ca) l8Var;
        caVar.getClass();
        caVar.getClass();
        throw null;
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0281  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0284  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x032f  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0385  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static com.google.protobuf.x8 y(com.google.protobuf.k9 r33, com.google.protobuf.a9 r34, com.google.protobuf.k7 r35, com.google.protobuf.qa r36, com.google.protobuf.u4 r37, com.google.protobuf.f8 r38) {
        /*
            Method dump skipped, instructions count: 1027
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.y(com.google.protobuf.k9, com.google.protobuf.a9, com.google.protobuf.k7, com.google.protobuf.qa, com.google.protobuf.u4, com.google.protobuf.f8):com.google.protobuf.x8");
    }

    public static long z(int i16) {
        return i16 & 1048575;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v10, types: [int] */
    public final int C(Object obj, byte[] bArr, int i16, int i17, int i18, long j16, j jVar) throws y6 {
        int iK;
        Object objM = m(i18);
        Unsafe unsafe = f27302s;
        Object object = unsafe.getObject(obj, j16);
        f8 f8Var = this.f27319q;
        if (f8Var.h(object)) {
            Object objF = f8Var.f(objM);
            f8Var.a(objF, object);
            unsafe.putObject(obj, j16, objF);
            object = objF;
        }
        u7 u7VarB = f8Var.b(objM);
        Map mapE = f8Var.e(object);
        int iL = k.l(bArr, i16, jVar);
        int i19 = jVar.f26827a;
        if (i19 < 0 || i19 > i17 - iL) {
            throw y6.i();
        }
        int i26 = iL + i19;
        Object obj2 = u7VarB.f27196b;
        Object obj3 = u7VarB.f27198d;
        Object obj4 = obj2;
        Object obj5 = obj3;
        while (iL < i26) {
            int i27 = iL + 1;
            byte b16 = bArr[iL];
            if (b16 < 0) {
                iK = k.k(b16, bArr, i27, jVar);
                b16 = jVar.f26827a;
            } else {
                iK = i27;
            }
            int i28 = b16 >>> 3;
            int i29 = b16 & 7;
            if (i28 != 1) {
                if (i28 == 2) {
                    ub ubVar = u7VarB.f27197c;
                    if (i29 == ubVar.f27214e) {
                        iL = j(bArr, iK, i17, ubVar, obj3.getClass(), jVar);
                        obj5 = jVar.f26829c;
                    }
                }
                iL = k.o(b16, bArr, iK, i17, jVar);
            } else {
                ub ubVar2 = u7VarB.f27195a;
                if (i29 == ubVar2.f27214e) {
                    iL = j(bArr, iK, i17, ubVar2, null, jVar);
                    obj5 = obj5;
                    obj4 = jVar.f26829c;
                } else {
                    iL = k.o(b16, bArr, iK, i17, jVar);
                }
            }
        }
        if (iL != i26) {
            throw y6.g();
        }
        mapE.put(obj4, obj5);
        return i26;
    }

    public final int D(Object obj, byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, int i28, long j16, int i29, j jVar) throws y6 {
        long j17 = this.f27303a[i29 + 2] & 1048575;
        Unsafe unsafe = f27302s;
        switch (i28) {
            case 51:
                if (i26 == 1) {
                    unsafe.putObject(obj, j16, Double.valueOf(Double.longBitsToDouble(k.c(bArr, i16))));
                    int i36 = i16 + 8;
                    unsafe.putInt(obj, j17, i19);
                    return i36;
                }
                break;
            case 52:
                if (i26 == 5) {
                    unsafe.putObject(obj, j16, Float.valueOf(Float.intBitsToFloat(k.b(bArr, i16))));
                    int i37 = i16 + 4;
                    unsafe.putInt(obj, j17, i19);
                    return i37;
                }
                break;
            case 53:
            case 54:
                if (i26 == 0) {
                    int iN = k.n(bArr, i16, jVar);
                    unsafe.putObject(obj, j16, Long.valueOf(jVar.f26828b));
                    unsafe.putInt(obj, j17, i19);
                    return iN;
                }
                break;
            case 55:
            case 62:
                if (i26 == 0) {
                    int iL = k.l(bArr, i16, jVar);
                    unsafe.putObject(obj, j16, Integer.valueOf(jVar.f26827a));
                    unsafe.putInt(obj, j17, i19);
                    return iL;
                }
                break;
            case 56:
            case 65:
                if (i26 == 1) {
                    unsafe.putObject(obj, j16, Long.valueOf(k.c(bArr, i16)));
                    int i38 = i16 + 8;
                    unsafe.putInt(obj, j17, i19);
                    return i38;
                }
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
            case 64:
                if (i26 == 5) {
                    unsafe.putObject(obj, j16, Integer.valueOf(k.b(bArr, i16)));
                    int i39 = i16 + 4;
                    unsafe.putInt(obj, j17, i19);
                    return i39;
                }
                break;
            case 58:
                if (i26 == 0) {
                    int iN2 = k.n(bArr, i16, jVar);
                    unsafe.putObject(obj, j16, Boolean.valueOf(jVar.f26828b != 0));
                    unsafe.putInt(obj, j17, i19);
                    return iN2;
                }
                break;
            case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                if (i26 == 2) {
                    int iL2 = k.l(bArr, i16, jVar);
                    int i46 = jVar.f26827a;
                    if (i46 == 0) {
                        unsafe.putObject(obj, j16, "");
                    } else {
                        if ((i27 & 536870912) != 0) {
                            if (!(ob.f26987a.e(0, bArr, iL2, iL2 + i46) == 0)) {
                                throw y6.c();
                            }
                        }
                        unsafe.putObject(obj, j16, new String(bArr, iL2, i46, w6.f27264a));
                        iL2 += i46;
                    }
                    unsafe.putInt(obj, j17, i19);
                    return iL2;
                }
                break;
            case 60:
                if (i26 == 2) {
                    int iE = k.e(n(i29), bArr, i16, i17, jVar);
                    Object object = unsafe.getInt(obj, j17) == i19 ? unsafe.getObject(obj, j16) : null;
                    if (object == null) {
                        unsafe.putObject(obj, j16, jVar.f26829c);
                    } else {
                        unsafe.putObject(obj, j16, w6.c(object, jVar.f26829c));
                    }
                    unsafe.putInt(obj, j17, i19);
                    return iE;
                }
                break;
            case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                if (i26 == 2) {
                    int iA = k.a(bArr, i16, jVar);
                    unsafe.putObject(obj, j16, jVar.f26829c);
                    unsafe.putInt(obj, j17, i19);
                    return iA;
                }
                break;
            case 63:
                if (i26 == 0) {
                    int iL3 = k.l(bArr, i16, jVar);
                    int i47 = jVar.f26827a;
                    r6 r6VarL = l(i29);
                    if (r6VarL == null || r6VarL.isInRange(i47)) {
                        unsafe.putObject(obj, j16, Integer.valueOf(i47));
                        unsafe.putInt(obj, j17, i19);
                    } else {
                        o(obj).d(i18, Long.valueOf(i47));
                    }
                    return iL3;
                }
                break;
            case 66:
                if (i26 == 0) {
                    int iL4 = k.l(bArr, i16, jVar);
                    unsafe.putObject(obj, j16, Integer.valueOf(d0.b(jVar.f26827a)));
                    unsafe.putInt(obj, j17, i19);
                    return iL4;
                }
                break;
            case 67:
                if (i26 == 0) {
                    int iN3 = k.n(bArr, i16, jVar);
                    unsafe.putObject(obj, j16, Long.valueOf(d0.c(jVar.f26828b)));
                    unsafe.putInt(obj, j17, i19);
                    return iN3;
                }
                break;
            case 68:
                if (i26 == 3) {
                    int iD = k.d(n(i29), bArr, i16, i17, (i18 & (-8)) | 4, jVar);
                    Object object2 = unsafe.getInt(obj, j17) == i19 ? unsafe.getObject(obj, j16) : null;
                    if (object2 == null) {
                        unsafe.putObject(obj, j16, jVar.f26829c);
                    } else {
                        unsafe.putObject(obj, j16, w6.c(object2, jVar.f26829c));
                    }
                    unsafe.putInt(obj, j17, i19);
                    return iD;
                }
                break;
        }
        return i16;
    }

    /* JADX WARN: Code restructure failed: missing block: B:129:0x03af, code lost:
    
        if (r0 != r12) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x03b3, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x03e3, code lost:
    
        if (r0 != r15) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0402, code lost:
    
        if (r0 != r15) goto L142;
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x0404, code lost:
    
        r15 = r30;
        r14 = r31;
        r12 = r32;
        r13 = r34;
        r1 = r35;
        r11 = r36;
        r3 = r17;
        r2 = r20;
        r5 = r21;
        r6 = r23;
        r4 = r26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x04a0, code lost:
    
        if (r5 == 1048575) goto L164;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x04a2, code lost:
    
        r2 = r5;
        r5 = r31;
        r28.putInt(r5, r2, r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:164:0x04ab, code lost:
    
        r5 = r31;
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x04ad, code lost:
    
        r2 = r8.f27313k;
        r3 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x04b1, code lost:
    
        r6 = r8.f27314l;
        r7 = r8.f27317o;
     */
    /* JADX WARN: Code restructure failed: missing block: B:167:0x04b5, code lost:
    
        if (r2 >= r6) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:168:0x04b7, code lost:
    
        r3 = (com.google.protobuf.xa) r8.k(r5, r8.f27312j[r2], r3, r7);
        r2 = r2 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:169:0x04c4, code lost:
    
        if (r3 == null) goto L171;
     */
    /* JADX WARN: Code restructure failed: missing block: B:170:0x04c6, code lost:
    
        r7.c(r5, r3);
     */
    /* JADX WARN: Code restructure failed: missing block: B:171:0x04c9, code lost:
    
        if (r1 != 0) goto L177;
     */
    /* JADX WARN: Code restructure failed: missing block: B:173:0x04cd, code lost:
    
        if (r0 != r34) goto L175;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x04d4, code lost:
    
        throw com.google.protobuf.y6.g();
     */
    /* JADX WARN: Code restructure failed: missing block: B:178:0x04d7, code lost:
    
        if (r0 > r34) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:179:0x04d9, code lost:
    
        if (r4 != r1) goto L181;
     */
    /* JADX WARN: Code restructure failed: missing block: B:180:0x04db, code lost:
    
        return r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:182:0x04e0, code lost:
    
        throw com.google.protobuf.y6.g();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int E(java.lang.Object r31, byte[] r32, int r33, int r34, int r35, com.google.protobuf.j r36) {
        /*
            Method dump skipped, instructions count: 1290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.E(java.lang.Object, byte[], int, int, int, com.google.protobuf.j):int");
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0279, code lost:
    
        if (r0 != r32) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x027d, code lost:
    
        r4 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:117:0x02b3, code lost:
    
        if (r0 != r15) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:121:0x02d2, code lost:
    
        if (r0 != r15) goto L122;
     */
    /* JADX WARN: Code restructure failed: missing block: B:122:0x02d4, code lost:
    
        r5 = r17;
        r2 = r18;
        r6 = r25;
     */
    /* JADX WARN: Failed to find 'out' block for switch in B:33:0x00a3. Please report as an issue. */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int F(java.lang.Object r30, byte[] r31, int r32, int r33, com.google.protobuf.j r34) throws com.google.protobuf.y6 {
        /*
            Method dump skipped, instructions count: 840
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.F(java.lang.Object, byte[], int, int, com.google.protobuf.j):int");
    }

    public final int G(Object obj, byte[] bArr, int i16, int i17, int i18, int i19, int i26, int i27, long j16, int i28, long j17, j jVar) throws y6 {
        int iM;
        int iL = i16;
        Unsafe unsafe = f27302s;
        v6 v6VarC = (v6) unsafe.getObject(obj, j17);
        if (!((h) v6VarC).f26761d) {
            int size = v6VarC.size();
            v6VarC = v6VarC.C(size == 0 ? 10 : size * 2);
            unsafe.putObject(obj, j17, v6VarC);
        }
        switch (i28) {
            case 18:
            case 35:
                if (i26 == 2) {
                    j4 j4Var = (j4) v6VarC;
                    int iL2 = k.l(bArr, iL, jVar);
                    int i29 = jVar.f26827a + iL2;
                    while (iL2 < i29) {
                        j4Var.e(Double.longBitsToDouble(k.c(bArr, iL2)));
                        iL2 += 8;
                    }
                    if (iL2 == i29) {
                        return iL2;
                    }
                    throw y6.i();
                }
                if (i26 == 1) {
                    j4 j4Var2 = (j4) v6VarC;
                    j4Var2.e(Double.longBitsToDouble(k.c(bArr, i16)));
                    while (true) {
                        int i36 = iL + 8;
                        if (i36 >= i17) {
                            return i36;
                        }
                        iL = k.l(bArr, i36, jVar);
                        if (i18 != jVar.f26827a) {
                            return i36;
                        }
                        j4Var2.e(Double.longBitsToDouble(k.c(bArr, iL)));
                    }
                }
                break;
            case 19:
            case 36:
                if (i26 == 2) {
                    e5 e5Var = (e5) v6VarC;
                    int iL3 = k.l(bArr, iL, jVar);
                    int i37 = jVar.f26827a + iL3;
                    while (iL3 < i37) {
                        e5Var.e(Float.intBitsToFloat(k.b(bArr, iL3)));
                        iL3 += 4;
                    }
                    if (iL3 == i37) {
                        return iL3;
                    }
                    throw y6.i();
                }
                if (i26 == 5) {
                    e5 e5Var2 = (e5) v6VarC;
                    e5Var2.e(Float.intBitsToFloat(k.b(bArr, i16)));
                    while (true) {
                        int i38 = iL + 4;
                        if (i38 >= i17) {
                            return i38;
                        }
                        iL = k.l(bArr, i38, jVar);
                        if (i18 != jVar.f26827a) {
                            return i38;
                        }
                        e5Var2.e(Float.intBitsToFloat(k.b(bArr, iL)));
                    }
                }
                break;
            case 20:
            case 21:
            case 37:
            case 38:
                if (i26 == 2) {
                    l7 l7Var = (l7) v6VarC;
                    int iL4 = k.l(bArr, iL, jVar);
                    int i39 = jVar.f26827a + iL4;
                    while (iL4 < i39) {
                        iL4 = k.n(bArr, iL4, jVar);
                        l7Var.e(jVar.f26828b);
                    }
                    if (iL4 == i39) {
                        return iL4;
                    }
                    throw y6.i();
                }
                if (i26 == 0) {
                    l7 l7Var2 = (l7) v6VarC;
                    int iN = k.n(bArr, iL, jVar);
                    l7Var2.e(jVar.f26828b);
                    while (iN < i17) {
                        int iL5 = k.l(bArr, iN, jVar);
                        if (i18 != jVar.f26827a) {
                            return iN;
                        }
                        iN = k.n(bArr, iL5, jVar);
                        l7Var2.e(jVar.f26828b);
                    }
                    return iN;
                }
                break;
            case 22:
            case 29:
            case 39:
            case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                if (i26 == 2) {
                    return k.g(bArr, iL, v6VarC, jVar);
                }
                if (i26 == 0) {
                    return k.m(i18, bArr, i16, i17, v6VarC, jVar);
                }
                break;
            case 23:
            case 32:
            case 40:
            case 46:
                if (i26 == 2) {
                    l7 l7Var3 = (l7) v6VarC;
                    int iL6 = k.l(bArr, iL, jVar);
                    int i46 = jVar.f26827a + iL6;
                    while (iL6 < i46) {
                        l7Var3.e(k.c(bArr, iL6));
                        iL6 += 8;
                    }
                    if (iL6 == i46) {
                        return iL6;
                    }
                    throw y6.i();
                }
                if (i26 == 1) {
                    l7 l7Var4 = (l7) v6VarC;
                    l7Var4.e(k.c(bArr, i16));
                    while (true) {
                        int i47 = iL + 8;
                        if (i47 >= i17) {
                            return i47;
                        }
                        iL = k.l(bArr, i47, jVar);
                        if (i18 != jVar.f26827a) {
                            return i47;
                        }
                        l7Var4.e(k.c(bArr, iL));
                    }
                }
                break;
            case 24:
            case 31:
            case 41:
            case 45:
                if (i26 == 2) {
                    m6 m6Var = (m6) v6VarC;
                    int iL7 = k.l(bArr, iL, jVar);
                    int i48 = jVar.f26827a + iL7;
                    while (iL7 < i48) {
                        m6Var.e(k.b(bArr, iL7));
                        iL7 += 4;
                    }
                    if (iL7 == i48) {
                        return iL7;
                    }
                    throw y6.i();
                }
                if (i26 == 5) {
                    m6 m6Var2 = (m6) v6VarC;
                    m6Var2.e(k.b(bArr, i16));
                    while (true) {
                        int i49 = iL + 4;
                        if (i49 >= i17) {
                            return i49;
                        }
                        iL = k.l(bArr, i49, jVar);
                        if (i18 != jVar.f26827a) {
                            return i49;
                        }
                        m6Var2.e(k.b(bArr, iL));
                    }
                }
                break;
            case 25:
            case 42:
                if (i26 == 2) {
                    o oVar = (o) v6VarC;
                    int iL8 = k.l(bArr, iL, jVar);
                    int i56 = jVar.f26827a + iL8;
                    while (iL8 < i56) {
                        iL8 = k.n(bArr, iL8, jVar);
                        oVar.e(jVar.f26828b != 0);
                    }
                    if (iL8 == i56) {
                        return iL8;
                    }
                    throw y6.i();
                }
                if (i26 == 0) {
                    o oVar2 = (o) v6VarC;
                    int iN2 = k.n(bArr, iL, jVar);
                    oVar2.e(jVar.f26828b != 0);
                    while (iN2 < i17) {
                        int iL9 = k.l(bArr, iN2, jVar);
                        if (i18 != jVar.f26827a) {
                            return iN2;
                        }
                        iN2 = k.n(bArr, iL9, jVar);
                        oVar2.e(jVar.f26828b != 0);
                    }
                    return iN2;
                }
                break;
            case 26:
                if (i26 == 2) {
                    if ((j16 & 536870912) == 0) {
                        int iL10 = k.l(bArr, iL, jVar);
                        int i57 = jVar.f26827a;
                        if (i57 < 0) {
                            throw y6.f();
                        }
                        if (i57 == 0) {
                            v6VarC.add("");
                        } else {
                            v6VarC.add(new String(bArr, iL10, i57, w6.f27264a));
                            iL10 += i57;
                        }
                        while (iL10 < i17) {
                            int iL11 = k.l(bArr, iL10, jVar);
                            if (i18 != jVar.f26827a) {
                                return iL10;
                            }
                            iL10 = k.l(bArr, iL11, jVar);
                            int i58 = jVar.f26827a;
                            if (i58 < 0) {
                                throw y6.f();
                            }
                            if (i58 == 0) {
                                v6VarC.add("");
                            } else {
                                v6VarC.add(new String(bArr, iL10, i58, w6.f27264a));
                                iL10 += i58;
                            }
                        }
                        return iL10;
                    }
                    int iL12 = k.l(bArr, iL, jVar);
                    int i59 = jVar.f26827a;
                    if (i59 < 0) {
                        throw y6.f();
                    }
                    if (i59 == 0) {
                        v6VarC.add("");
                    } else {
                        int i66 = iL12 + i59;
                        if (!(ob.f26987a.e(0, bArr, iL12, i66) == 0)) {
                            throw y6.c();
                        }
                        v6VarC.add(new String(bArr, iL12, i59, w6.f27264a));
                        iL12 = i66;
                    }
                    while (iL12 < i17) {
                        int iL13 = k.l(bArr, iL12, jVar);
                        if (i18 != jVar.f26827a) {
                            return iL12;
                        }
                        iL12 = k.l(bArr, iL13, jVar);
                        int i67 = jVar.f26827a;
                        if (i67 < 0) {
                            throw y6.f();
                        }
                        if (i67 == 0) {
                            v6VarC.add("");
                        } else {
                            int i68 = iL12 + i67;
                            if (!(ob.f26987a.e(0, bArr, iL12, i68) == 0)) {
                                throw y6.c();
                            }
                            v6VarC.add(new String(bArr, iL12, i67, w6.f27264a));
                            iL12 = i68;
                        }
                    }
                    return iL12;
                }
                break;
            case 27:
                if (i26 == 2) {
                    return k.f(n(i27), i18, bArr, i16, i17, v6VarC, jVar);
                }
                break;
            case 28:
                if (i26 == 2) {
                    int iL14 = k.l(bArr, iL, jVar);
                    int i69 = jVar.f26827a;
                    if (i69 < 0) {
                        throw y6.f();
                    }
                    if (i69 > bArr.length - iL14) {
                        throw y6.i();
                    }
                    if (i69 == 0) {
                        v6VarC.add(y.f27328e);
                    } else {
                        v6VarC.add(y.h(bArr, iL14, i69));
                        iL14 += i69;
                    }
                    while (iL14 < i17) {
                        int iL15 = k.l(bArr, iL14, jVar);
                        if (i18 != jVar.f26827a) {
                            return iL14;
                        }
                        iL14 = k.l(bArr, iL15, jVar);
                        int i76 = jVar.f26827a;
                        if (i76 < 0) {
                            throw y6.f();
                        }
                        if (i76 > bArr.length - iL14) {
                            throw y6.i();
                        }
                        if (i76 == 0) {
                            v6VarC.add(y.f27328e);
                        } else {
                            v6VarC.add(y.h(bArr, iL14, i76));
                            iL14 += i76;
                        }
                    }
                    return iL14;
                }
                break;
            case 30:
            case 44:
                if (i26 == 2) {
                    iM = k.g(bArr, iL, v6VarC, jVar);
                } else if (i26 == 0) {
                    iM = k.m(i18, bArr, i16, i17, v6VarC, jVar);
                }
                n5 n5Var = (n5) obj;
                xa xaVar = n5Var.unknownFields;
                if (xaVar == xa.f27322f) {
                    xaVar = null;
                }
                xa xaVar2 = (xa) s9.w(i19, v6VarC, l(i27), xaVar, this.f27317o);
                if (xaVar2 != null) {
                    n5Var.unknownFields = xaVar2;
                }
                return iM;
            case 33:
            case 47:
                if (i26 == 2) {
                    m6 m6Var3 = (m6) v6VarC;
                    int iL16 = k.l(bArr, iL, jVar);
                    int i77 = jVar.f26827a + iL16;
                    while (iL16 < i77) {
                        iL16 = k.l(bArr, iL16, jVar);
                        m6Var3.e(d0.b(jVar.f26827a));
                    }
                    if (iL16 == i77) {
                        return iL16;
                    }
                    throw y6.i();
                }
                if (i26 == 0) {
                    m6 m6Var4 = (m6) v6VarC;
                    int iL17 = k.l(bArr, iL, jVar);
                    m6Var4.e(d0.b(jVar.f26827a));
                    while (iL17 < i17) {
                        int iL18 = k.l(bArr, iL17, jVar);
                        if (i18 != jVar.f26827a) {
                            return iL17;
                        }
                        iL17 = k.l(bArr, iL18, jVar);
                        m6Var4.e(d0.b(jVar.f26827a));
                    }
                    return iL17;
                }
                break;
            case 34:
            case 48:
                if (i26 == 2) {
                    l7 l7Var5 = (l7) v6VarC;
                    int iL19 = k.l(bArr, iL, jVar);
                    int i78 = jVar.f26827a + iL19;
                    while (iL19 < i78) {
                        iL19 = k.n(bArr, iL19, jVar);
                        l7Var5.e(d0.c(jVar.f26828b));
                    }
                    if (iL19 == i78) {
                        return iL19;
                    }
                    throw y6.i();
                }
                if (i26 == 0) {
                    l7 l7Var6 = (l7) v6VarC;
                    int iN3 = k.n(bArr, iL, jVar);
                    l7Var6.e(d0.c(jVar.f26828b));
                    while (iN3 < i17) {
                        int iL20 = k.l(bArr, iN3, jVar);
                        if (i18 != jVar.f26827a) {
                            return iN3;
                        }
                        iN3 = k.n(bArr, iL20, jVar);
                        l7Var6.e(d0.c(jVar.f26828b));
                    }
                    return iN3;
                }
                break;
            case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                if (i26 == 3) {
                    q9 q9VarN = n(i27);
                    int i79 = (i18 & (-8)) | 4;
                    iL = k.d(q9VarN, bArr, i16, i17, i79, jVar);
                    v6VarC.add(jVar.f26829c);
                    while (iL < i17) {
                        int iL21 = k.l(bArr, iL, jVar);
                        if (i18 != jVar.f26827a) {
                            break;
                        } else {
                            iL = k.d(q9VarN, bArr, iL21, i17, i79, jVar);
                            v6VarC.add(jVar.f26829c);
                        }
                    }
                    break;
                }
                break;
        }
        return iL;
    }

    public final void H(Object obj, long j16, l9 l9Var, q9 q9Var, t4 t4Var) {
        l9Var.x(this.f27316n.c(obj, j16), q9Var, t4Var);
    }

    public final void I(Object obj, int i16, l9 l9Var, q9 q9Var, t4 t4Var) {
        l9Var.z(this.f27316n.c(obj, i16 & 1048575), q9Var, t4Var);
    }

    public final void J(Object obj, int i16, l9 l9Var) {
        if ((536870912 & i16) != 0) {
            ib.w(obj, i16 & 1048575, l9Var.O());
        } else if (this.f27309g) {
            ib.w(obj, i16 & 1048575, l9Var.L());
        } else {
            ib.w(obj, i16 & 1048575, l9Var.h());
        }
    }

    public final void K(Object obj, int i16, l9 l9Var) {
        boolean z16 = (536870912 & i16) != 0;
        k7 k7Var = this.f27316n;
        if (z16) {
            l9Var.E(k7Var.c(obj, i16 & 1048575));
        } else {
            l9Var.p(k7Var.c(obj, i16 & 1048575));
        }
    }

    public final void M(Object obj, int i16) {
        int i17 = this.f27303a[i16 + 2];
        long j16 = 1048575 & i17;
        if (j16 == 1048575) {
            return;
        }
        ib.u(obj, j16, (1 << (i17 >>> 20)) | ib.m(obj, j16));
    }

    public final void N(Object obj, int i16, int i17) {
        ib.u(obj, this.f27303a[i17 + 2] & 1048575, i16);
    }

    public final int O(int i16, int i17) {
        int[] iArr = this.f27303a;
        int length = (iArr.length / 3) - 1;
        while (i17 <= length) {
            int i18 = (length + i17) >>> 1;
            int i19 = i18 * 3;
            int i26 = iArr[i19];
            if (i16 == i26) {
                return i19;
            }
            if (i16 < i26) {
                length = i18 - 1;
            } else {
                i17 = i18 + 1;
            }
        }
        return -1;
    }

    public final int P(int i16) {
        return this.f27303a[i16 + 1];
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void Q(java.lang.Object r21, com.google.protobuf.bc r22) {
        /*
            Method dump skipped, instructions count: 1534
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.Q(java.lang.Object, com.google.protobuf.bc):void");
    }

    public final void R(bc bcVar, int i16, Object obj, int i17) {
        if (obj != null) {
            Object objM = m(i17);
            f8 f8Var = this.f27319q;
            u7 u7VarB = f8Var.b(objM);
            Map mapG = f8Var.g(obj);
            k0 k0Var = ((l0) bcVar).f26889a;
            k0Var.getClass();
            for (Map.Entry entry : mapG.entrySet()) {
                k0Var.Q(i16, 2);
                k0Var.S(v7.a(u7VarB, entry.getKey(), entry.getValue()));
                v7.d(k0Var, u7VarB, entry.getKey(), entry.getValue());
            }
        }
    }

    public final void S(int i16, Object obj, bc bcVar) {
        if (obj instanceof String) {
            ((l0) bcVar).f26889a.O(i16, (String) obj);
        } else {
            ((l0) bcVar).b(i16, (y) obj);
        }
    }

    @Override // com.google.protobuf.q9
    public void a(Object obj, Object obj2) {
        obj2.getClass();
        int i16 = 0;
        while (true) {
            int[] iArr = this.f27303a;
            if (i16 >= iArr.length) {
                s9.y(this.f27317o, obj, obj2);
                if (this.f27308f) {
                    u4 u4Var = this.f27318p;
                    b5 b5VarC = u4Var.c(obj2);
                    if (b5VarC.f26537a.isEmpty()) {
                        return;
                    }
                    u4Var.d(obj).t(b5VarC);
                    return;
                }
                return;
            }
            int iP = P(i16);
            long j16 = 1048575 & iP;
            int i17 = iArr[i16];
            switch ((iP & 267386880) >>> 20) {
                case 0:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.f26821d.o(obj, j16, ib.k(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 1:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.f26821d.p(obj, j16, ib.l(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 2:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.v(obj, j16, ib.n(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 3:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.v(obj, j16, ib.n(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 4:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.u(obj, j16, ib.m(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 5:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.v(obj, j16, ib.n(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 6:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.u(obj, j16, ib.m(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 7:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.f26821d.m(obj, j16, ib.f(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 8:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.w(obj, j16, ib.o(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 9:
                    v(obj, obj2, i16);
                    break;
                case 10:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.w(obj, j16, ib.o(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 11:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.u(obj, j16, ib.m(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 12:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.u(obj, j16, ib.m(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 13:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.u(obj, j16, ib.m(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 14:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.v(obj, j16, ib.n(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 15:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.u(obj, j16, ib.m(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 16:
                    if (!r(obj2, i16)) {
                        break;
                    } else {
                        ib.v(obj, j16, ib.n(obj2, j16));
                        M(obj, i16);
                        break;
                    }
                case 17:
                    v(obj, obj2, i16);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                case 44:
                case 45:
                case 46:
                case 47:
                case 48:
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                    this.f27316n.b(obj, obj2, j16);
                    break;
                case 50:
                    Class cls = s9.f27114a;
                    ib.w(obj, j16, this.f27319q.a(ib.o(obj, j16), ib.o(obj2, j16)));
                    break;
                case 51:
                case 52:
                case 53:
                case 54:
                case 55:
                case 56:
                case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                case 58:
                case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                    if (!s(obj2, i17, i16)) {
                        break;
                    } else {
                        ib.w(obj, j16, ib.o(obj2, j16));
                        N(obj, i17, i16);
                        break;
                    }
                case 60:
                    w(obj, obj2, i16);
                    break;
                case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                case 62:
                case 63:
                case 64:
                case 65:
                case 66:
                case 67:
                    if (!s(obj2, i17, i16)) {
                        break;
                    } else {
                        ib.w(obj, j16, ib.o(obj2, j16));
                        N(obj, i17, i16);
                        break;
                    }
                case 68:
                    w(obj, obj2, i16);
                    break;
            }
            i16 += 3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x002a  */
    @Override // com.google.protobuf.q9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.Object r18, com.google.protobuf.bc r19) {
        /*
            Method dump skipped, instructions count: 1678
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.b(java.lang.Object, com.google.protobuf.bc):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d2  */
    @Override // com.google.protobuf.q9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean c(java.lang.Object r14) {
        /*
            Method dump skipped, instructions count: 309
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.c(java.lang.Object):boolean");
    }

    @Override // com.google.protobuf.q9
    public void d(Object obj, byte[] bArr, int i16, int i17, j jVar) throws y6 {
        if (this.f27310h) {
            F(obj, bArr, i16, i17, jVar);
        } else {
            E(obj, bArr, i16, i17, 0, jVar);
        }
    }

    @Override // com.google.protobuf.q9
    public void e(Object obj) {
        int[] iArr;
        int i16;
        int i17 = this.f27313k;
        while (true) {
            iArr = this.f27312j;
            i16 = this.f27314l;
            if (i17 >= i16) {
                break;
            }
            long jP = P(iArr[i17]) & 1048575;
            Object objO = ib.o(obj, jP);
            if (objO != null) {
                ib.w(obj, jP, this.f27319q.c(objO));
            }
            i17++;
        }
        int length = iArr.length;
        while (i16 < length) {
            this.f27316n.a(obj, iArr[i16]);
            i16++;
        }
        ((ya) this.f27317o).getClass();
        ((n5) obj).unknownFields.f27327e = false;
        if (this.f27308f) {
            this.f27318p.f(obj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x01c8  */
    @Override // com.google.protobuf.q9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r11, java.lang.Object r12) {
        /*
            Method dump skipped, instructions count: 654
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.equals(java.lang.Object, java.lang.Object):boolean");
    }

    @Override // com.google.protobuf.q9
    public int f(Object obj) {
        return this.f27310h ? q(obj) : p(obj);
    }

    @Override // com.google.protobuf.q9
    public Object g() {
        return this.f27315m.a(this.f27307e);
    }

    /* JADX WARN: Removed duplicated region for block: B:170:0x0660 A[Catch: all -> 0x0690, TryCatch #0 {all -> 0x0690, blocks: (B:161:0x0645, B:168:0x065b, B:170:0x0660, B:172:0x0667, B:174:0x066f), top: B:198:0x0645 }] */
    /* JADX WARN: Removed duplicated region for block: B:192:0x069e A[LOOP:1: B:191:0x069c->B:192:0x069e, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:194:0x06a9  */
    /* JADX WARN: Removed duplicated region for block: B:217:0x0675 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x0688 A[SYNTHETIC] */
    @Override // com.google.protobuf.q9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(java.lang.Object r23, com.google.protobuf.l9 r24, com.google.protobuf.t4 r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1852
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.h(java.lang.Object, com.google.protobuf.l9, com.google.protobuf.t4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x01d2  */
    @Override // com.google.protobuf.q9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int hashCode(java.lang.Object r10) {
        /*
            Method dump skipped, instructions count: 752
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.hashCode(java.lang.Object):int");
    }

    public final boolean i(Object obj, Object obj2, int i16) {
        return r(obj, i16) == r(obj2, i16);
    }

    public final int j(byte[] bArr, int i16, int i17, ub ubVar, Class cls, j jVar) {
        switch (ubVar.ordinal()) {
            case 0:
                jVar.f26829c = Double.valueOf(Double.longBitsToDouble(k.c(bArr, i16)));
                return i16 + 8;
            case 1:
                jVar.f26829c = Float.valueOf(Float.intBitsToFloat(k.b(bArr, i16)));
                return i16 + 4;
            case 2:
            case 3:
                int iN = k.n(bArr, i16, jVar);
                jVar.f26829c = Long.valueOf(jVar.f26828b);
                return iN;
            case 4:
            case 12:
            case 13:
                int iL = k.l(bArr, i16, jVar);
                jVar.f26829c = Integer.valueOf(jVar.f26827a);
                return iL;
            case 5:
            case 15:
                jVar.f26829c = Long.valueOf(k.c(bArr, i16));
                return i16 + 8;
            case 6:
            case 14:
                jVar.f26829c = Integer.valueOf(k.b(bArr, i16));
                return i16 + 4;
            case 7:
                int iN2 = k.n(bArr, i16, jVar);
                jVar.f26829c = Boolean.valueOf(jVar.f26828b != 0);
                return iN2;
            case 8:
                return k.i(bArr, i16, jVar);
            case 9:
            default:
                throw new RuntimeException("unsupported field type.");
            case 10:
                return k.e(h9.f26782c.a(cls), bArr, i16, i17, jVar);
            case 11:
                return k.a(bArr, i16, jVar);
            case 16:
                int iL2 = k.l(bArr, i16, jVar);
                jVar.f26829c = Integer.valueOf(d0.b(jVar.f26827a));
                return iL2;
            case 17:
                int iN3 = k.n(bArr, i16, jVar);
                jVar.f26829c = Long.valueOf(d0.c(jVar.f26828b));
                return iN3;
        }
    }

    public final Object k(Object obj, int i16, Object obj2, qa qaVar) {
        r6 r6VarL;
        int i17 = this.f27303a[i16];
        Object objO = ib.o(obj, P(i16) & 1048575);
        if (objO == null || (r6VarL = l(i16)) == null) {
            return obj2;
        }
        f8 f8Var = this.f27319q;
        Map mapE = f8Var.e(objO);
        u7 u7VarB = f8Var.b(m(i16));
        Iterator it = mapE.entrySet().iterator();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            if (!r6VarL.isInRange(((Integer) entry.getValue()).intValue())) {
                if (obj2 == null) {
                    ((ya) qaVar).getClass();
                    obj2 = new xa();
                }
                int iA = v7.a(u7VarB, entry.getKey(), entry.getValue());
                byte[] bArr = new byte[iA];
                Logger logger = k0.f26862b;
                h0 h0Var = new h0(bArr, 0, iA);
                try {
                    v7.d(h0Var, u7VarB, entry.getKey(), entry.getValue());
                    if (h0Var.v() != 0) {
                        throw new IllegalStateException("Did not write as much data as expected.");
                    }
                    w wVar = new w(bArr);
                    ((ya) qaVar).getClass();
                    ((xa) obj2).d((i17 << 3) | 2, wVar);
                    it.remove();
                } catch (IOException e16) {
                    throw new RuntimeException(e16);
                }
            }
        }
        return obj2;
    }

    public final r6 l(int i16) {
        return (r6) this.f27304b[((i16 / 3) * 2) + 1];
    }

    public final Object m(int i16) {
        return this.f27304b[(i16 / 3) * 2];
    }

    public final q9 n(int i16) {
        int i17 = (i16 / 3) * 2;
        Object[] objArr = this.f27304b;
        q9 q9Var = (q9) objArr[i17];
        if (q9Var != null) {
            return q9Var;
        }
        q9 q9VarA = h9.f26782c.a((Class) objArr[i17 + 1]);
        objArr[i17] = q9VarA;
        return q9VarA;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int p(Object obj) {
        int i16;
        int i17;
        int iE;
        int iB;
        int iP;
        int iO;
        int iP2;
        int iP3;
        int iP4;
        int iT;
        int iP5;
        int iR;
        int iJ;
        int i18 = 1048575;
        int i19 = 1048575;
        int i26 = 0;
        int i27 = 0;
        int i28 = 0;
        while (true) {
            int[] iArr = this.f27303a;
            if (i26 >= iArr.length) {
                ((ya) this.f27317o).getClass();
                int iA = i27 + ((n5) obj).unknownFields.a();
                return this.f27308f ? iA + this.f27318p.c(obj).m() : iA;
            }
            int iP6 = P(i26);
            int i29 = iArr[i26];
            int i36 = (267386880 & iP6) >>> 20;
            boolean z16 = this.f27311i;
            Unsafe unsafe = f27302s;
            if (i36 <= 17) {
                i16 = iArr[i26 + 2];
                int i37 = i16 & i18;
                i17 = 1 << (i16 >>> 20);
                if (i37 != i19) {
                    i28 = unsafe.getInt(obj, i37);
                    i19 = i37;
                }
            } else {
                i16 = (!z16 || i36 < d5.f26627f.f26632d || i36 > d5.f26628g.f26632d) ? 0 : iArr[i26 + 2] & i18;
                i17 = 0;
            }
            long j16 = iP6 & i18;
            switch (i36) {
                case 0:
                    if ((i28 & i17) != 0) {
                        iE = k0.e(i29, 0.0d);
                        i27 += iE;
                        break;
                    } else {
                        break;
                    }
                case 1:
                    if ((i28 & i17) != 0) {
                        iE = k0.i(i29, 0.0f);
                        i27 += iE;
                        break;
                    } else {
                        break;
                    }
                case 2:
                    if ((i28 & i17) != 0) {
                        iE = k0.m(i29, unsafe.getLong(obj, j16));
                        i27 += iE;
                        break;
                    } else {
                        break;
                    }
                case 3:
                    if ((i28 & i17) != 0) {
                        iE = k0.s(i29, unsafe.getLong(obj, j16));
                        i27 += iE;
                        break;
                    } else {
                        break;
                    }
                case 4:
                    if ((i28 & i17) != 0) {
                        iE = k0.k(i29, unsafe.getInt(obj, j16));
                        i27 += iE;
                        break;
                    } else {
                        break;
                    }
                case 5:
                    if ((i28 & i17) != 0) {
                        iE = k0.h(i29, 0L);
                        i27 += iE;
                        break;
                    } else {
                        break;
                    }
                case 6:
                    if ((i28 & i17) != 0) {
                        iE = k0.g(i29, 0);
                        i27 += iE;
                        break;
                    }
                    break;
                case 7:
                    if ((i28 & i17) != 0) {
                        iB = k0.b(i29, true);
                        i27 += iB;
                    }
                    break;
                case 8:
                    if ((i28 & i17) != 0) {
                        Object object = unsafe.getObject(obj, j16);
                        if (object instanceof y) {
                            iB = k0.c(i29, (y) object);
                            i27 += iB;
                        } else {
                            iP = k0.p(i29);
                            iO = k0.o((String) object);
                            iB = iO + iP;
                            i27 += iB;
                        }
                    }
                    break;
                case 9:
                    if ((i28 & i17) != 0) {
                        iB = s9.l(i29, unsafe.getObject(obj, j16), n(i26));
                        i27 += iB;
                    }
                    break;
                case 10:
                    if ((i28 & i17) != 0) {
                        iB = k0.c(i29, (y) unsafe.getObject(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 11:
                    if ((i28 & i17) != 0) {
                        iB = k0.q(i29, unsafe.getInt(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 12:
                    if ((i28 & i17) != 0) {
                        iB = k0.f(i29, unsafe.getInt(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 13:
                    if ((i28 & i17) != 0) {
                        iP2 = k0.p(i29);
                        iB = iP2 + 4;
                        i27 += iB;
                    }
                    break;
                case 14:
                    if ((i28 & i17) != 0) {
                        iP3 = k0.p(i29);
                        iB = iP3 + 8;
                        i27 += iB;
                    }
                    break;
                case 15:
                    if ((i28 & i17) != 0) {
                        int i38 = unsafe.getInt(obj, j16);
                        iP = k0.p(i29);
                        iO = k0.r((i38 >> 31) ^ (i38 << 1));
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 16:
                    if ((i28 & i17) != 0) {
                        long j17 = unsafe.getLong(obj, j16);
                        iP4 = k0.p(i29);
                        iT = k0.t((j17 >> 63) ^ (j17 << 1));
                        iB = iT + iP4;
                        i27 += iB;
                    }
                    break;
                case 17:
                    if ((i28 & i17) != 0) {
                        iB = k0.j(i29, (o8) unsafe.getObject(obj, j16), n(i26));
                        i27 += iB;
                    }
                    break;
                case 18:
                    iB = s9.f(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iB;
                    break;
                case 19:
                    iE = s9.d(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 20:
                    iE = s9.j(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 21:
                    iE = s9.u(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 22:
                    iE = s9.h(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 23:
                    iE = s9.f(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 24:
                    iE = s9.d(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 25:
                    List list = (List) unsafe.getObject(obj, j16);
                    Class cls = s9.f27114a;
                    int size = list.size();
                    iE = size == 0 ? 0 : size * k0.b(i29, true);
                    i27 += iE;
                    break;
                case 26:
                    iB = s9.r(i29, (List) unsafe.getObject(obj, j16));
                    i27 += iB;
                    break;
                case 27:
                    iB = s9.m(i29, (List) unsafe.getObject(obj, j16), n(i26));
                    i27 += iB;
                    break;
                case 28:
                    iB = s9.a(i29, (List) unsafe.getObject(obj, j16));
                    i27 += iB;
                    break;
                case 29:
                    iB = s9.s(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iB;
                    break;
                case 30:
                    iE = s9.b(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 31:
                    iE = s9.d(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 32:
                    iE = s9.f(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 33:
                    iE = s9.n(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 34:
                    iE = s9.p(i29, (List) unsafe.getObject(obj, j16), false);
                    i27 += iE;
                    break;
                case 35:
                    iO = s9.g((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 36:
                    iO = s9.e((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 37:
                    iO = s9.k((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 38:
                    iO = s9.v((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 39:
                    iO = s9.i((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 40:
                    iO = s9.g((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 41:
                    iO = s9.e((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 42:
                    List list2 = (List) unsafe.getObject(obj, j16);
                    Class cls2 = s9.f27114a;
                    iO = list2.size();
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case ConstantsAPI.COMMAND_GETA8KEY /* 43 */:
                    iO = s9.t((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 44:
                    iO = s9.c((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 45:
                    iO = s9.e((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 46:
                    iO = s9.g((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 47:
                    iO = s9.o((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 48:
                    iO = s9.q((List) unsafe.getObject(obj, j16));
                    if (iO > 0) {
                        if (z16) {
                            unsafe.putInt(obj, i16, iO);
                        }
                        iP5 = k0.p(i29);
                        iR = k0.r(iO);
                        iP = iP5 + iR;
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case WXMediaMessage.IMediaObject.TYPE_OPENSDK_WEWORK_OBJECT /* 49 */:
                    List list3 = (List) unsafe.getObject(obj, j16);
                    q9 q9VarN = n(i26);
                    Class cls3 = s9.f27114a;
                    int size2 = list3.size();
                    if (size2 == 0) {
                        iJ = 0;
                    } else {
                        iJ = 0;
                        for (int i39 = 0; i39 < size2; i39++) {
                            iJ += k0.j(i29, (o8) list3.get(i39), q9VarN);
                        }
                    }
                    iB = iJ;
                    i27 += iB;
                    break;
                case 50:
                    iB = this.f27319q.d(i29, unsafe.getObject(obj, j16), m(i26));
                    i27 += iB;
                    break;
                case 51:
                    if (s(obj, i29, i26)) {
                        iB = k0.e(i29, 0.0d);
                        i27 += iB;
                    }
                    break;
                case 52:
                    if (s(obj, i29, i26)) {
                        iB = k0.i(i29, 0.0f);
                        i27 += iB;
                    }
                    break;
                case 53:
                    if (s(obj, i29, i26)) {
                        iB = k0.m(i29, B(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 54:
                    if (s(obj, i29, i26)) {
                        iB = k0.s(i29, B(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 55:
                    if (s(obj, i29, i26)) {
                        iB = k0.k(i29, A(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 56:
                    if (s(obj, i29, i26)) {
                        iB = k0.h(i29, 0L);
                        i27 += iB;
                    }
                    break;
                case com.tencent.mm.plugin.appbrand.jsapi.pay.s1.CTRL_INDEX /* 57 */:
                    if (s(obj, i29, i26)) {
                        iB = k0.g(i29, 0);
                        i27 += iB;
                    }
                    break;
                case 58:
                    if (s(obj, i29, i26)) {
                        iB = k0.b(i29, true);
                        i27 += iB;
                    }
                    break;
                case com.tencent.mm.plugin.appbrand.jsapi.a9.CTRL_INDEX /* 59 */:
                    if (s(obj, i29, i26)) {
                        Object object2 = unsafe.getObject(obj, j16);
                        if (object2 instanceof y) {
                            iB = k0.c(i29, (y) object2);
                            i27 += iB;
                        } else {
                            iP = k0.p(i29);
                            iO = k0.o((String) object2);
                            iB = iO + iP;
                            i27 += iB;
                        }
                    }
                    break;
                case 60:
                    if (s(obj, i29, i26)) {
                        iB = s9.l(i29, unsafe.getObject(obj, j16), n(i26));
                        i27 += iB;
                    }
                    break;
                case PlayerException.EXCEPTION_TYPE_INITLIB /* 61 */:
                    if (s(obj, i29, i26)) {
                        iB = k0.c(i29, (y) unsafe.getObject(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 62:
                    if (s(obj, i29, i26)) {
                        iB = k0.q(i29, A(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 63:
                    if (s(obj, i29, i26)) {
                        iB = k0.f(i29, A(obj, j16));
                        i27 += iB;
                    }
                    break;
                case 64:
                    if (s(obj, i29, i26)) {
                        iP2 = k0.p(i29);
                        iB = iP2 + 4;
                        i27 += iB;
                    }
                    break;
                case 65:
                    if (s(obj, i29, i26)) {
                        iP3 = k0.p(i29);
                        iB = iP3 + 8;
                        i27 += iB;
                    }
                    break;
                case 66:
                    if (s(obj, i29, i26)) {
                        int iA2 = A(obj, j16);
                        iP = k0.p(i29);
                        iO = k0.r((iA2 >> 31) ^ (iA2 << 1));
                        iB = iO + iP;
                        i27 += iB;
                    }
                    break;
                case 67:
                    if (s(obj, i29, i26)) {
                        long jB = B(obj, j16);
                        iP4 = k0.p(i29);
                        iT = k0.t((jB >> 63) ^ (jB << 1));
                        iB = iT + iP4;
                        i27 += iB;
                    }
                    break;
                case 68:
                    if (s(obj, i29, i26)) {
                        iB = k0.j(i29, (o8) unsafe.getObject(obj, j16), n(i26));
                        i27 += iB;
                    }
                    break;
            }
            i26 += 3;
            i18 = 1048575;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x019a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int q(java.lang.Object r17) {
        /*
            Method dump skipped, instructions count: 1478
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.protobuf.x8.q(java.lang.Object):int");
    }

    public final boolean r(Object obj, int i16) {
        boolean zEquals;
        int i17 = this.f27303a[i16 + 2];
        long j16 = i17 & 1048575;
        if (j16 != 1048575) {
            return (ib.m(obj, j16) & (1 << (i17 >>> 20))) != 0;
        }
        int iP = P(i16);
        long j17 = iP & 1048575;
        switch ((iP & 267386880) >>> 20) {
            case 0:
                return ib.k(obj, j17) != 0.0d;
            case 1:
                return ib.l(obj, j17) != 0.0f;
            case 2:
                return ib.n(obj, j17) != 0;
            case 3:
                return ib.n(obj, j17) != 0;
            case 4:
                return ib.m(obj, j17) != 0;
            case 5:
                return ib.n(obj, j17) != 0;
            case 6:
                return ib.m(obj, j17) != 0;
            case 7:
                return ib.f(obj, j17);
            case 8:
                Object objO = ib.o(obj, j17);
                if (objO instanceof String) {
                    zEquals = ((String) objO).isEmpty();
                    break;
                } else {
                    if (!(objO instanceof y)) {
                        throw new IllegalArgumentException();
                    }
                    zEquals = y.f27328e.equals(objO);
                    break;
                }
            case 9:
                return ib.o(obj, j17) != null;
            case 10:
                zEquals = y.f27328e.equals(ib.o(obj, j17));
                break;
            case 11:
                return ib.m(obj, j17) != 0;
            case 12:
                return ib.m(obj, j17) != 0;
            case 13:
                return ib.m(obj, j17) != 0;
            case 14:
                return ib.n(obj, j17) != 0;
            case 15:
                return ib.m(obj, j17) != 0;
            case 16:
                return ib.n(obj, j17) != 0;
            case 17:
                return ib.o(obj, j17) != null;
            default:
                throw new IllegalArgumentException();
        }
        return !zEquals;
    }

    public final boolean s(Object obj, int i16, int i17) {
        return ib.m(obj, (long) (this.f27303a[i17 + 2] & 1048575)) == i16;
    }

    public final void u(Object obj, int i16, Object obj2, t4 t4Var, l9 l9Var) {
        long jP = P(i16) & 1048575;
        Object objO = ib.o(obj, jP);
        f8 f8Var = this.f27319q;
        if (objO == null) {
            objO = f8Var.f(obj2);
            ib.w(obj, jP, objO);
        } else if (f8Var.h(objO)) {
            Object objF = f8Var.f(obj2);
            f8Var.a(objF, objO);
            ib.w(obj, jP, objF);
            objO = objF;
        }
        l9Var.g(f8Var.e(objO), f8Var.b(obj2), t4Var);
    }

    public final void v(Object obj, Object obj2, int i16) {
        long jP = P(i16) & 1048575;
        if (r(obj2, i16)) {
            Object objO = ib.o(obj, jP);
            Object objO2 = ib.o(obj2, jP);
            if (objO != null && objO2 != null) {
                ib.w(obj, jP, w6.c(objO, objO2));
                M(obj, i16);
            } else if (objO2 != null) {
                ib.w(obj, jP, objO2);
                M(obj, i16);
            }
        }
    }

    public final void w(Object obj, Object obj2, int i16) {
        int iP = P(i16);
        int i17 = this.f27303a[i16];
        long j16 = iP & 1048575;
        if (s(obj2, i17, i16)) {
            Object objO = ib.o(obj, j16);
            Object objO2 = ib.o(obj2, j16);
            if (objO != null && objO2 != null) {
                ib.w(obj, j16, w6.c(objO, objO2));
                N(obj, i17, i16);
            } else if (objO2 != null) {
                ib.w(obj, j16, objO2);
                N(obj, i17, i16);
            }
        }
    }
}
