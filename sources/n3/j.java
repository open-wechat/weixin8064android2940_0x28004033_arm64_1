package n3;

import java.util.Arrays;

/* loaded from: classes15.dex */
public class j {

    /* renamed from: d, reason: collision with root package name */
    public float f308581d;

    /* renamed from: f, reason: collision with root package name */
    public i f308583f;

    /* renamed from: a, reason: collision with root package name */
    public int f308578a = -1;

    /* renamed from: b, reason: collision with root package name */
    public int f308579b = -1;

    /* renamed from: c, reason: collision with root package name */
    public int f308580c = 0;

    /* renamed from: e, reason: collision with root package name */
    public final float[] f308582e = new float[7];

    /* renamed from: g, reason: collision with root package name */
    public b[] f308584g = new b[8];

    /* renamed from: h, reason: collision with root package name */
    public int f308585h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f308586i = 0;

    public j(i iVar, String str) {
        this.f308583f = iVar;
    }

    public final void a(b bVar) {
        int i16 = 0;
        while (true) {
            int i17 = this.f308585h;
            if (i16 >= i17) {
                b[] bVarArr = this.f308584g;
                if (i17 >= bVarArr.length) {
                    this.f308584g = (b[]) Arrays.copyOf(bVarArr, bVarArr.length * 2);
                }
                b[] bVarArr2 = this.f308584g;
                int i18 = this.f308585h;
                bVarArr2[i18] = bVar;
                this.f308585h = i18 + 1;
                return;
            }
            if (this.f308584g[i16] == bVar) {
                return;
            } else {
                i16++;
            }
        }
    }

    public final void b(b bVar) {
        int i16 = this.f308585h;
        for (int i17 = 0; i17 < i16; i17++) {
            if (this.f308584g[i17] == bVar) {
                for (int i18 = 0; i18 < (i16 - i17) - 1; i18++) {
                    b[] bVarArr = this.f308584g;
                    int i19 = i17 + i18;
                    bVarArr[i19] = bVarArr[i19 + 1];
                }
                this.f308585h--;
                return;
            }
        }
    }

    public void c() {
        this.f308583f = i.UNKNOWN;
        this.f308580c = 0;
        this.f308578a = -1;
        this.f308579b = -1;
        this.f308581d = 0.0f;
        this.f308585h = 0;
        this.f308586i = 0;
    }

    public final void d(b bVar) {
        int i16 = this.f308585h;
        for (int i17 = 0; i17 < i16; i17++) {
            b bVar2 = this.f308584g[i17];
            a aVar = bVar2.f308551c;
            int i18 = aVar.f308546h;
            while (true) {
                for (int i19 = 0; i18 != -1 && i19 < aVar.f308539a; i19++) {
                    int i26 = aVar.f308543e[i18];
                    j jVar = bVar.f308549a;
                    if (i26 == jVar.f308578a) {
                        float f16 = aVar.f308545g[i18];
                        aVar.g(jVar, false);
                        a aVar2 = bVar.f308551c;
                        int i27 = aVar2.f308546h;
                        for (int i28 = 0; i27 != -1 && i28 < aVar2.f308539a; i28++) {
                            aVar.a(aVar.f308541c.f308555c[aVar2.f308543e[i27]], aVar2.f308545g[i27] * f16, false);
                            i27 = aVar2.f308544f[i27];
                        }
                        bVar2.f308550b += bVar.f308550b * f16;
                        i18 = aVar.f308546h;
                    } else {
                        i18 = aVar.f308544f[i18];
                    }
                }
            }
        }
        this.f308585h = 0;
    }

    public String toString() {
        return "null";
    }
}
