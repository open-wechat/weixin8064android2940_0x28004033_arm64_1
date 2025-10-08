package m2;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final d[] f302002a;

    public a(int i16, int i17) {
        d[] dVarArr = new d[i16];
        for (int i18 = 0; i18 < i16; i18++) {
            dVarArr[i18] = new d(i17);
        }
        this.f302002a = dVarArr;
    }

    public final float a(int i16, int i17) {
        return this.f302002a[i16].f302008b[i17].floatValue();
    }

    public final void b(int i16, int i17, float f16) {
        this.f302002a[i16].f302008b[i17] = Float.valueOf(f16);
    }
}
