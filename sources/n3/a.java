package n3;

import java.util.Arrays;

/* loaded from: classes15.dex */
public class a {

    /* renamed from: b */
    public final b f308540b;

    /* renamed from: c */
    public final c f308541c;

    /* renamed from: a */
    public int f308539a = 0;

    /* renamed from: d */
    public int f308542d = 8;

    /* renamed from: e */
    public int[] f308543e = new int[8];

    /* renamed from: f */
    public int[] f308544f = new int[8];

    /* renamed from: g */
    public float[] f308545g = new float[8];

    /* renamed from: h */
    public int f308546h = -1;

    /* renamed from: i */
    public int f308547i = -1;

    /* renamed from: j */
    public boolean f308548j = false;

    public a(b bVar, c cVar) {
        this.f308540b = bVar;
        this.f308541c = cVar;
    }

    public final void a(j jVar, float f16, boolean z16) {
        if (f16 == 0.0f) {
            return;
        }
        int i16 = this.f308546h;
        b bVar = this.f308540b;
        if (i16 == -1) {
            this.f308546h = 0;
            this.f308545g[0] = f16;
            this.f308543e[0] = jVar.f308578a;
            this.f308544f[0] = -1;
            jVar.f308586i++;
            jVar.a(bVar);
            this.f308539a++;
            if (this.f308548j) {
                return;
            }
            int i17 = this.f308547i + 1;
            this.f308547i = i17;
            int[] iArr = this.f308543e;
            if (i17 >= iArr.length) {
                this.f308548j = true;
                this.f308547i = iArr.length - 1;
                return;
            }
            return;
        }
        int i18 = -1;
        for (int i19 = 0; i16 != -1 && i19 < this.f308539a; i19++) {
            int i26 = this.f308543e[i16];
            int i27 = jVar.f308578a;
            if (i26 == i27) {
                float[] fArr = this.f308545g;
                float f17 = fArr[i16] + f16;
                fArr[i16] = f17;
                if (f17 == 0.0f) {
                    if (i16 == this.f308546h) {
                        this.f308546h = this.f308544f[i16];
                    } else {
                        int[] iArr2 = this.f308544f;
                        iArr2[i18] = iArr2[i16];
                    }
                    if (z16) {
                        jVar.b(bVar);
                    }
                    if (this.f308548j) {
                        this.f308547i = i16;
                    }
                    jVar.f308586i--;
                    this.f308539a--;
                    return;
                }
                return;
            }
            if (i26 < i27) {
                i18 = i16;
            }
            i16 = this.f308544f[i16];
        }
        int length = this.f308547i;
        int i28 = length + 1;
        if (this.f308548j) {
            int[] iArr3 = this.f308543e;
            if (iArr3[length] != -1) {
                length = iArr3.length;
            }
        } else {
            length = i28;
        }
        int[] iArr4 = this.f308543e;
        if (length >= iArr4.length && this.f308539a < iArr4.length) {
            int i29 = 0;
            while (true) {
                int[] iArr5 = this.f308543e;
                if (i29 >= iArr5.length) {
                    break;
                }
                if (iArr5[i29] == -1) {
                    length = i29;
                    break;
                }
                i29++;
            }
        }
        int[] iArr6 = this.f308543e;
        if (length >= iArr6.length) {
            length = iArr6.length;
            int i36 = this.f308542d * 2;
            this.f308542d = i36;
            this.f308548j = false;
            this.f308547i = length - 1;
            this.f308545g = Arrays.copyOf(this.f308545g, i36);
            this.f308543e = Arrays.copyOf(this.f308543e, this.f308542d);
            this.f308544f = Arrays.copyOf(this.f308544f, this.f308542d);
        }
        this.f308543e[length] = jVar.f308578a;
        this.f308545g[length] = f16;
        if (i18 != -1) {
            int[] iArr7 = this.f308544f;
            iArr7[length] = iArr7[i18];
            iArr7[i18] = length;
        } else {
            this.f308544f[length] = this.f308546h;
            this.f308546h = length;
        }
        jVar.f308586i++;
        jVar.a(bVar);
        this.f308539a++;
        if (!this.f308548j) {
            this.f308547i++;
        }
        int i37 = this.f308547i;
        int[] iArr8 = this.f308543e;
        if (i37 >= iArr8.length) {
            this.f308548j = true;
            this.f308547i = iArr8.length - 1;
        }
    }

    public final void b() {
        int i16 = this.f308546h;
        for (int i17 = 0; i16 != -1 && i17 < this.f308539a; i17++) {
            j jVar = this.f308541c.f308555c[this.f308543e[i16]];
            if (jVar != null) {
                jVar.b(this.f308540b);
            }
            i16 = this.f308544f[i16];
        }
        this.f308546h = -1;
        this.f308547i = -1;
        this.f308548j = false;
        this.f308539a = 0;
    }

    public final float c(j jVar) {
        int i16 = this.f308546h;
        for (int i17 = 0; i16 != -1 && i17 < this.f308539a; i17++) {
            if (this.f308543e[i16] == jVar.f308578a) {
                return this.f308545g[i16];
            }
            i16 = this.f308544f[i16];
        }
        return 0.0f;
    }

    public j d(boolean[] zArr, j jVar) {
        i iVar;
        int i16 = this.f308546h;
        j jVar2 = null;
        float f16 = 0.0f;
        for (int i17 = 0; i16 != -1 && i17 < this.f308539a; i17++) {
            float f17 = this.f308545g[i16];
            if (f17 < 0.0f) {
                j jVar3 = this.f308541c.f308555c[this.f308543e[i16]];
                if ((zArr == null || !zArr[jVar3.f308578a]) && jVar3 != jVar && (((iVar = jVar3.f308583f) == i.SLACK || iVar == i.ERROR) && f17 < f16)) {
                    f16 = f17;
                    jVar2 = jVar3;
                }
            }
            i16 = this.f308544f[i16];
        }
        return jVar2;
    }

    public final j e(int i16) {
        int i17 = this.f308546h;
        for (int i18 = 0; i17 != -1 && i18 < this.f308539a; i18++) {
            if (i18 == i16) {
                return this.f308541c.f308555c[this.f308543e[i17]];
            }
            i17 = this.f308544f[i17];
        }
        return null;
    }

    public final void f(j jVar, float f16) {
        if (f16 == 0.0f) {
            g(jVar, true);
            return;
        }
        int i16 = this.f308546h;
        b bVar = this.f308540b;
        if (i16 == -1) {
            this.f308546h = 0;
            this.f308545g[0] = f16;
            this.f308543e[0] = jVar.f308578a;
            this.f308544f[0] = -1;
            jVar.f308586i++;
            jVar.a(bVar);
            this.f308539a++;
            if (this.f308548j) {
                return;
            }
            int i17 = this.f308547i + 1;
            this.f308547i = i17;
            int[] iArr = this.f308543e;
            if (i17 >= iArr.length) {
                this.f308548j = true;
                this.f308547i = iArr.length - 1;
                return;
            }
            return;
        }
        int i18 = -1;
        for (int i19 = 0; i16 != -1 && i19 < this.f308539a; i19++) {
            int i26 = this.f308543e[i16];
            int i27 = jVar.f308578a;
            if (i26 == i27) {
                this.f308545g[i16] = f16;
                return;
            }
            if (i26 < i27) {
                i18 = i16;
            }
            i16 = this.f308544f[i16];
        }
        int length = this.f308547i;
        int i28 = length + 1;
        if (this.f308548j) {
            int[] iArr2 = this.f308543e;
            if (iArr2[length] != -1) {
                length = iArr2.length;
            }
        } else {
            length = i28;
        }
        int[] iArr3 = this.f308543e;
        if (length >= iArr3.length && this.f308539a < iArr3.length) {
            int i29 = 0;
            while (true) {
                int[] iArr4 = this.f308543e;
                if (i29 >= iArr4.length) {
                    break;
                }
                if (iArr4[i29] == -1) {
                    length = i29;
                    break;
                }
                i29++;
            }
        }
        int[] iArr5 = this.f308543e;
        if (length >= iArr5.length) {
            length = iArr5.length;
            int i36 = this.f308542d * 2;
            this.f308542d = i36;
            this.f308548j = false;
            this.f308547i = length - 1;
            this.f308545g = Arrays.copyOf(this.f308545g, i36);
            this.f308543e = Arrays.copyOf(this.f308543e, this.f308542d);
            this.f308544f = Arrays.copyOf(this.f308544f, this.f308542d);
        }
        this.f308543e[length] = jVar.f308578a;
        this.f308545g[length] = f16;
        if (i18 != -1) {
            int[] iArr6 = this.f308544f;
            iArr6[length] = iArr6[i18];
            iArr6[i18] = length;
        } else {
            this.f308544f[length] = this.f308546h;
            this.f308546h = length;
        }
        jVar.f308586i++;
        jVar.a(bVar);
        int i37 = this.f308539a + 1;
        this.f308539a = i37;
        if (!this.f308548j) {
            this.f308547i++;
        }
        int[] iArr7 = this.f308543e;
        if (i37 >= iArr7.length) {
            this.f308548j = true;
        }
        if (this.f308547i >= iArr7.length) {
            this.f308548j = true;
            this.f308547i = iArr7.length - 1;
        }
    }

    public final float g(j jVar, boolean z16) {
        int i16 = this.f308546h;
        if (i16 == -1) {
            return 0.0f;
        }
        int i17 = 0;
        int i18 = -1;
        while (i16 != -1 && i17 < this.f308539a) {
            if (this.f308543e[i16] == jVar.f308578a) {
                if (i16 == this.f308546h) {
                    this.f308546h = this.f308544f[i16];
                } else {
                    int[] iArr = this.f308544f;
                    iArr[i18] = iArr[i16];
                }
                if (z16) {
                    jVar.b(this.f308540b);
                }
                jVar.f308586i--;
                this.f308539a--;
                this.f308543e[i16] = -1;
                if (this.f308548j) {
                    this.f308547i = i16;
                }
                return this.f308545g[i16];
            }
            i17++;
            i18 = i16;
            i16 = this.f308544f[i16];
        }
        return 0.0f;
    }

    public String toString() {
        int i16 = this.f308546h;
        String str = "";
        for (int i17 = 0; i16 != -1 && i17 < this.f308539a; i17++) {
            str = ((str + " -> ") + this.f308545g[i16] + " : ") + this.f308541c.f308555c[this.f308543e[i16]];
            i16 = this.f308544f[i16];
        }
        return str;
    }
}
