package n3;

import java.util.Arrays;

/* loaded from: classes15.dex */
public class f {

    /* renamed from: o */
    public static int f308556o = 1000;

    /* renamed from: b */
    public final e f308558b;

    /* renamed from: e */
    public b[] f308561e;

    /* renamed from: k */
    public final c f308567k;

    /* renamed from: n */
    public final e f308570n;

    /* renamed from: a */
    public int f308557a = 0;

    /* renamed from: c */
    public int f308559c = 32;

    /* renamed from: d */
    public int f308560d = 32;

    /* renamed from: f */
    public boolean f308562f = false;

    /* renamed from: g */
    public boolean[] f308563g = new boolean[32];

    /* renamed from: h */
    public int f308564h = 1;

    /* renamed from: i */
    public int f308565i = 0;

    /* renamed from: j */
    public int f308566j = 32;

    /* renamed from: l */
    public j[] f308568l = new j[f308556o];

    /* renamed from: m */
    public int f308569m = 0;

    public f() {
        int i16 = 0;
        this.f308561e = null;
        this.f308561e = new b[32];
        while (true) {
            b[] bVarArr = this.f308561e;
            if (i16 >= bVarArr.length) {
                c cVar = new c();
                this.f308567k = cVar;
                this.f308558b = new d(cVar);
                this.f308570n = new b(cVar);
                return;
            }
            b bVar = bVarArr[i16];
            if (bVar != null) {
                h hVar = (h) this.f308567k.f308553a;
                int i17 = hVar.f308572b;
                Object[] objArr = hVar.f308571a;
                if (i17 < objArr.length) {
                    objArr[i17] = bVar;
                    hVar.f308572b = i17 + 1;
                }
            }
            bVarArr[i16] = null;
            i16++;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r4v0 */
    public final j a(i iVar, String str) {
        h hVar = (h) this.f308567k.f308554b;
        int i16 = hVar.f308572b;
        j jVar = null;
        if (i16 > 0) {
            int i17 = i16 - 1;
            ?? r36 = hVar.f308571a;
            ?? r46 = r36[i17];
            r36[i17] = 0;
            hVar.f308572b = i17;
            jVar = r46;
        }
        j jVar2 = jVar;
        if (jVar2 == null) {
            jVar2 = new j(iVar, str);
            jVar2.f308583f = iVar;
        } else {
            jVar2.c();
            jVar2.f308583f = iVar;
        }
        int i18 = this.f308569m;
        int i19 = f308556o;
        if (i18 >= i19) {
            int i26 = i19 * 2;
            f308556o = i26;
            this.f308568l = (j[]) Arrays.copyOf(this.f308568l, i26);
        }
        j[] jVarArr = this.f308568l;
        int i27 = this.f308569m;
        this.f308569m = i27 + 1;
        jVarArr[i27] = jVar2;
        return jVar2;
    }

    public void b(j jVar, j jVar2, int i16, float f16, j jVar3, j jVar4, int i17, int i18) {
        b bVarK = k();
        a aVar = bVarK.f308551c;
        if (jVar2 == jVar3) {
            aVar.f(jVar, 1.0f);
            aVar.f(jVar4, 1.0f);
            aVar.f(jVar2, -2.0f);
        } else if (f16 == 0.5f) {
            aVar.f(jVar, 1.0f);
            aVar.f(jVar2, -1.0f);
            aVar.f(jVar3, -1.0f);
            aVar.f(jVar4, 1.0f);
            if (i16 > 0 || i17 > 0) {
                bVarK.f308550b = (-i16) + i17;
            }
        } else if (f16 <= 0.0f) {
            aVar.f(jVar, -1.0f);
            aVar.f(jVar2, 1.0f);
            bVarK.f308550b = i16;
        } else if (f16 >= 1.0f) {
            aVar.f(jVar3, -1.0f);
            aVar.f(jVar4, 1.0f);
            bVarK.f308550b = i17;
        } else {
            float f17 = 1.0f - f16;
            aVar.f(jVar, f17 * 1.0f);
            aVar.f(jVar2, f17 * (-1.0f));
            aVar.f(jVar3, (-1.0f) * f16);
            aVar.f(jVar4, 1.0f * f16);
            if (i16 > 0 || i17 > 0) {
                bVarK.f308550b = ((-i16) * f17) + (i17 * f16);
            }
        }
        if (i18 != 6) {
            bVarK.a(this, i18);
        }
        c(bVarK);
    }

    /* JADX WARN: Removed duplicated region for block: B:221:0x00b7 A[PHI: r5
  0x00b7: PHI (r5v24 boolean) = (r5v23 boolean), (r5v25 boolean) binds: [B:220:0x00b5, B:215:0x00ab] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:222:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x00e6 A[PHI: r5
  0x00e6: PHI (r5v21 boolean) = (r5v20 boolean), (r5v22 boolean) binds: [B:241:0x00e4, B:236:0x00da] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:243:0x00e8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(n3.b r19) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.f.c(n3.b):void");
    }

    public b d(j jVar, j jVar2, int i16, int i17) {
        b bVarK = k();
        boolean z16 = false;
        if (i16 != 0) {
            if (i16 < 0) {
                i16 *= -1;
                z16 = true;
            }
            bVarK.f308550b = i16;
        }
        a aVar = bVarK.f308551c;
        if (z16) {
            aVar.f(jVar, 1.0f);
            aVar.f(jVar2, -1.0f);
        } else {
            aVar.f(jVar, -1.0f);
            aVar.f(jVar2, 1.0f);
        }
        if (i17 != 6) {
            bVarK.a(this, i17);
        }
        c(bVarK);
        return bVarK;
    }

    public void e(j jVar, int i16) {
        int i17 = jVar.f308579b;
        if (i17 == -1) {
            b bVarK = k();
            bVarK.f308549a = jVar;
            float f16 = i16;
            jVar.f308581d = f16;
            bVarK.f308550b = f16;
            bVarK.f308552d = true;
            c(bVarK);
            return;
        }
        b bVar = this.f308561e[i17];
        if (bVar.f308552d) {
            bVar.f308550b = i16;
            return;
        }
        if (bVar.f308551c.f308539a == 0) {
            bVar.f308552d = true;
            bVar.f308550b = i16;
            return;
        }
        b bVarK2 = k();
        a aVar = bVarK2.f308551c;
        if (i16 < 0) {
            bVarK2.f308550b = i16 * (-1);
            aVar.f(jVar, 1.0f);
        } else {
            bVarK2.f308550b = i16;
            aVar.f(jVar, -1.0f);
        }
        c(bVarK2);
    }

    public void f(j jVar, j jVar2, int i16, int i17) {
        b bVarK = k();
        j jVarL = l();
        jVarL.f308580c = 0;
        bVarK.b(jVar, jVar2, jVarL, i16);
        if (i17 != 6) {
            bVarK.f308551c.f(i(i17, null), (int) (r4.c(jVarL) * (-1.0f)));
        }
        c(bVarK);
    }

    public void g(j jVar, j jVar2, int i16, int i17) {
        b bVarK = k();
        j jVarL = l();
        jVarL.f308580c = 0;
        bVarK.c(jVar, jVar2, jVarL, i16);
        if (i17 != 6) {
            bVarK.f308551c.f(i(i17, null), (int) (r4.c(jVarL) * (-1.0f)));
        }
        c(bVarK);
    }

    public final void h(b bVar) {
        b[] bVarArr = this.f308561e;
        int i16 = this.f308565i;
        b bVar2 = bVarArr[i16];
        if (bVar2 != null) {
            h hVar = (h) this.f308567k.f308553a;
            int i17 = hVar.f308572b;
            Object[] objArr = hVar.f308571a;
            if (i17 < objArr.length) {
                objArr[i17] = bVar2;
                hVar.f308572b = i17 + 1;
            }
        }
        bVarArr[i16] = bVar;
        j jVar = bVar.f308549a;
        jVar.f308579b = i16;
        this.f308565i = i16 + 1;
        jVar.d(bVar);
    }

    public j i(int i16, String str) {
        if (this.f308564h + 1 >= this.f308560d) {
            n();
        }
        j jVarA = a(i.ERROR, str);
        int i17 = this.f308557a + 1;
        this.f308557a = i17;
        this.f308564h++;
        jVarA.f308578a = i17;
        jVarA.f308580c = i16;
        this.f308567k.f308555c[i17] = jVarA;
        ((d) this.f308558b).e(jVarA);
        return jVarA;
    }

    public j j(Object obj) {
        j jVar = null;
        if (obj == null) {
            return null;
        }
        if (this.f308564h + 1 >= this.f308560d) {
            n();
        }
        if (obj instanceof o3.g) {
            o3.g gVar = (o3.g) obj;
            jVar = gVar.f316140i;
            c cVar = this.f308567k;
            if (jVar == null) {
                gVar.e(cVar);
                jVar = gVar.f316140i;
            }
            int i16 = jVar.f308578a;
            if (i16 == -1 || i16 > this.f308557a || cVar.f308555c[i16] == null) {
                if (i16 != -1) {
                    jVar.c();
                }
                int i17 = this.f308557a + 1;
                this.f308557a = i17;
                this.f308564h++;
                jVar.f308578a = i17;
                jVar.f308583f = i.UNRESTRICTED;
                cVar.f308555c[i17] = jVar;
            }
        }
        return jVar;
    }

    public b k() {
        Object obj;
        c cVar = this.f308567k;
        h hVar = (h) cVar.f308553a;
        int i16 = hVar.f308572b;
        if (i16 > 0) {
            int i17 = i16 - 1;
            Object[] objArr = hVar.f308571a;
            obj = objArr[i17];
            objArr[i17] = null;
            hVar.f308572b = i17;
        } else {
            obj = null;
        }
        b bVar = (b) obj;
        if (bVar == null) {
            return new b(cVar);
        }
        bVar.f308549a = null;
        bVar.f308551c.b();
        bVar.f308550b = 0.0f;
        bVar.f308552d = false;
        return bVar;
    }

    public j l() {
        if (this.f308564h + 1 >= this.f308560d) {
            n();
        }
        j jVarA = a(i.SLACK, null);
        int i16 = this.f308557a + 1;
        this.f308557a = i16;
        this.f308564h++;
        jVarA.f308578a = i16;
        this.f308567k.f308555c[i16] = jVarA;
        return jVarA;
    }

    public int m(Object obj) {
        j jVar = ((o3.g) obj).f316140i;
        if (jVar != null) {
            return (int) (jVar.f308581d + 0.5f);
        }
        return 0;
    }

    public final void n() {
        int i16 = this.f308559c * 2;
        this.f308559c = i16;
        this.f308561e = (b[]) Arrays.copyOf(this.f308561e, i16);
        c cVar = this.f308567k;
        cVar.f308555c = (j[]) Arrays.copyOf(cVar.f308555c, this.f308559c);
        int i17 = this.f308559c;
        this.f308563g = new boolean[i17];
        this.f308560d = i17;
        this.f308566j = i17;
    }

    public void o(e eVar) {
        i iVar;
        float f16;
        int i16;
        boolean z16;
        c cVar;
        r((b) eVar);
        int i17 = 0;
        while (true) {
            int i18 = this.f308565i;
            iVar = i.UNRESTRICTED;
            f16 = 0.0f;
            i16 = 1;
            if (i17 >= i18) {
                z16 = false;
                break;
            }
            b bVar = this.f308561e[i17];
            if (bVar.f308549a.f308583f != iVar && bVar.f308550b < 0.0f) {
                z16 = true;
                break;
            }
            i17++;
        }
        if (z16) {
            boolean z17 = false;
            int i19 = 0;
            while (!z17) {
                i19 += i16;
                float f17 = Float.MAX_VALUE;
                int i26 = 0;
                int i27 = -1;
                int i28 = -1;
                int i29 = 0;
                while (true) {
                    int i36 = this.f308565i;
                    cVar = this.f308567k;
                    if (i26 >= i36) {
                        break;
                    }
                    b bVar2 = this.f308561e[i26];
                    if (bVar2.f308549a.f308583f != iVar && !bVar2.f308552d && bVar2.f308550b < f16) {
                        int i37 = 1;
                        while (i37 < this.f308564h) {
                            j jVar = cVar.f308555c[i37];
                            float fC = bVar2.f308551c.c(jVar);
                            boolean z18 = z17;
                            if (fC > f16) {
                                for (int i38 = 0; i38 < 7; i38++) {
                                    float f18 = jVar.f308582e[i38] / fC;
                                    if ((f18 < f17 && i38 == i29) || i38 > i29) {
                                        f17 = f18;
                                        i29 = i38;
                                        i28 = i37;
                                        i27 = i26;
                                    }
                                }
                            }
                            i37++;
                            z17 = z18;
                            f16 = 0.0f;
                        }
                    }
                    i26++;
                    z17 = z17;
                    f16 = 0.0f;
                }
                boolean z19 = z17;
                if (i27 != -1) {
                    b bVar3 = this.f308561e[i27];
                    bVar3.f308549a.f308579b = -1;
                    bVar3.d(cVar.f308555c[i28]);
                    j jVar2 = bVar3.f308549a;
                    jVar2.f308579b = i27;
                    jVar2.d(bVar3);
                    z17 = z19;
                } else {
                    z17 = true;
                }
                if (i19 > this.f308564h / 2) {
                    z17 = true;
                }
                f16 = 0.0f;
                i16 = 1;
            }
        }
        p(eVar, false);
        for (int i39 = 0; i39 < this.f308565i; i39++) {
            b bVar4 = this.f308561e[i39];
            bVar4.f308549a.f308581d = bVar4.f308550b;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x009e A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final int p(n3.e r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 187
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.f.p(n3.e, boolean):int");
    }

    public void q() {
        c cVar;
        int i16 = 0;
        while (true) {
            cVar = this.f308567k;
            j[] jVarArr = cVar.f308555c;
            if (i16 >= jVarArr.length) {
                break;
            }
            j jVar = jVarArr[i16];
            if (jVar != null) {
                jVar.c();
            }
            i16++;
        }
        g gVar = cVar.f308554b;
        j[] jVarArr2 = this.f308568l;
        int length = this.f308569m;
        h hVar = (h) gVar;
        hVar.getClass();
        if (length > jVarArr2.length) {
            length = jVarArr2.length;
        }
        for (int i17 = 0; i17 < length; i17++) {
            j jVar2 = jVarArr2[i17];
            int i18 = hVar.f308572b;
            Object[] objArr = hVar.f308571a;
            if (i18 < objArr.length) {
                objArr[i18] = jVar2;
                hVar.f308572b = i18 + 1;
            }
        }
        this.f308569m = 0;
        Arrays.fill(cVar.f308555c, (Object) null);
        this.f308557a = 0;
        b bVar = (b) this.f308558b;
        bVar.f308551c.b();
        bVar.f308549a = null;
        bVar.f308550b = 0.0f;
        this.f308564h = 1;
        for (int i19 = 0; i19 < this.f308565i; i19++) {
            this.f308561e[i19].getClass();
        }
        int i26 = 0;
        while (true) {
            b[] bVarArr = this.f308561e;
            if (i26 >= bVarArr.length) {
                this.f308565i = 0;
                return;
            }
            b bVar2 = bVarArr[i26];
            if (bVar2 != null) {
                h hVar2 = (h) cVar.f308553a;
                int i27 = hVar2.f308572b;
                Object[] objArr2 = hVar2.f308571a;
                if (i27 < objArr2.length) {
                    objArr2[i27] = bVar2;
                    hVar2.f308572b = i27 + 1;
                }
            }
            bVarArr[i26] = null;
            i26++;
        }
    }

    public final void r(b bVar) {
        if (this.f308565i > 0) {
            a aVar = bVar.f308551c;
            b[] bVarArr = this.f308561e;
            int i16 = aVar.f308546h;
            loop0: while (true) {
                for (int i17 = 0; i16 != -1 && i17 < aVar.f308539a; i17++) {
                    c cVar = aVar.f308541c;
                    j jVar = cVar.f308555c[aVar.f308543e[i16]];
                    if (jVar.f308579b != -1) {
                        float f16 = aVar.f308545g[i16];
                        aVar.g(jVar, true);
                        b bVar2 = bVarArr[jVar.f308579b];
                        if (!bVar2.f308552d) {
                            a aVar2 = bVar2.f308551c;
                            int i18 = aVar2.f308546h;
                            for (int i19 = 0; i18 != -1 && i19 < aVar2.f308539a; i19++) {
                                aVar.a(cVar.f308555c[aVar2.f308543e[i18]], aVar2.f308545g[i18] * f16, true);
                                i18 = aVar2.f308544f[i18];
                            }
                        }
                        bVar.f308550b += bVar2.f308550b * f16;
                        bVar2.f308549a.b(bVar);
                        i16 = aVar.f308546h;
                    } else {
                        i16 = aVar.f308544f[i16];
                    }
                }
                break loop0;
            }
            if (bVar.f308551c.f308539a == 0) {
                bVar.f308552d = true;
            }
        }
    }
}
