package n3;

/* loaded from: classes15.dex */
public class b implements e {

    /* renamed from: c */
    public final a f308551c;

    /* renamed from: a */
    public j f308549a = null;

    /* renamed from: b */
    public float f308550b = 0.0f;

    /* renamed from: d */
    public boolean f308552d = false;

    public b(c cVar) {
        this.f308551c = new a(this, cVar);
    }

    public b a(f fVar, int i16) {
        j jVarI = fVar.i(i16, "ep");
        a aVar = this.f308551c;
        aVar.f(jVarI, 1.0f);
        aVar.f(fVar.i(i16, "em"), -1.0f);
        return this;
    }

    public b b(j jVar, j jVar2, j jVar3, int i16) {
        boolean z16 = false;
        if (i16 != 0) {
            if (i16 < 0) {
                i16 *= -1;
                z16 = true;
            }
            this.f308550b = i16;
        }
        a aVar = this.f308551c;
        if (z16) {
            aVar.f(jVar, 1.0f);
            aVar.f(jVar2, -1.0f);
            aVar.f(jVar3, -1.0f);
        } else {
            aVar.f(jVar, -1.0f);
            aVar.f(jVar2, 1.0f);
            aVar.f(jVar3, 1.0f);
        }
        return this;
    }

    public b c(j jVar, j jVar2, j jVar3, int i16) {
        boolean z16 = false;
        if (i16 != 0) {
            if (i16 < 0) {
                i16 *= -1;
                z16 = true;
            }
            this.f308550b = i16;
        }
        a aVar = this.f308551c;
        if (z16) {
            aVar.f(jVar, 1.0f);
            aVar.f(jVar2, -1.0f);
            aVar.f(jVar3, 1.0f);
        } else {
            aVar.f(jVar, -1.0f);
            aVar.f(jVar2, 1.0f);
            aVar.f(jVar3, -1.0f);
        }
        return this;
    }

    public void d(j jVar) {
        j jVar2 = this.f308549a;
        a aVar = this.f308551c;
        if (jVar2 != null) {
            aVar.f(jVar2, -1.0f);
            this.f308549a = null;
        }
        float fG = aVar.g(jVar, true) * (-1.0f);
        this.f308549a = jVar;
        if (fG == 1.0f) {
            return;
        }
        this.f308550b /= fG;
        int i16 = aVar.f308546h;
        for (int i17 = 0; i16 != -1 && i17 < aVar.f308539a; i17++) {
            float[] fArr = aVar.f308545g;
            fArr[i16] = fArr[i16] / fG;
            i16 = aVar.f308544f[i16];
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:89:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x00ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String toString() {
        /*
            Method dump skipped, instructions count: 247
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: n3.b.toString():java.lang.String");
    }
}
