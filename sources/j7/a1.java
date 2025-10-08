package j7;

/* loaded from: classes14.dex */
public class a1 implements b1 {

    /* renamed from: b, reason: collision with root package name */
    public int f277725b = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f277727d = 0;

    /* renamed from: a, reason: collision with root package name */
    public byte[] f277724a = new byte[8];

    /* renamed from: c, reason: collision with root package name */
    public float[] f277726c = new float[16];

    @Override // j7.b1
    public void a(float f16, float f17) {
        f((byte) 0);
        g(2);
        float[] fArr = this.f277726c;
        int i16 = this.f277727d;
        int i17 = i16 + 1;
        fArr[i16] = f16;
        this.f277727d = i17 + 1;
        fArr[i17] = f17;
    }

    @Override // j7.b1
    public void b(float f16, float f17) {
        f((byte) 1);
        g(2);
        float[] fArr = this.f277726c;
        int i16 = this.f277727d;
        int i17 = i16 + 1;
        fArr[i16] = f16;
        this.f277727d = i17 + 1;
        fArr[i17] = f17;
    }

    @Override // j7.b1
    public void c(float f16, float f17, float f18, float f19) {
        f((byte) 3);
        g(4);
        float[] fArr = this.f277726c;
        int i16 = this.f277727d;
        int i17 = i16 + 1;
        fArr[i16] = f16;
        int i18 = i17 + 1;
        fArr[i17] = f17;
        int i19 = i18 + 1;
        fArr[i18] = f18;
        this.f277727d = i19 + 1;
        fArr[i19] = f19;
    }

    @Override // j7.b1
    public void close() {
        f((byte) 8);
    }

    @Override // j7.b1
    public void d(float f16, float f17, float f18, float f19, float f26, float f27) {
        f((byte) 2);
        g(6);
        float[] fArr = this.f277726c;
        int i16 = this.f277727d;
        int i17 = i16 + 1;
        fArr[i16] = f16;
        int i18 = i17 + 1;
        fArr[i17] = f17;
        int i19 = i18 + 1;
        fArr[i18] = f18;
        int i26 = i19 + 1;
        fArr[i19] = f19;
        int i27 = i26 + 1;
        fArr[i26] = f26;
        this.f277727d = i27 + 1;
        fArr[i27] = f27;
    }

    @Override // j7.b1
    public void e(float f16, float f17, float f18, boolean z16, boolean z17, float f19, float f26) {
        f((byte) ((z16 ? 2 : 0) | 4 | (z17 ? 1 : 0)));
        g(5);
        float[] fArr = this.f277726c;
        int i16 = this.f277727d;
        int i17 = i16 + 1;
        fArr[i16] = f16;
        int i18 = i17 + 1;
        fArr[i17] = f17;
        int i19 = i18 + 1;
        fArr[i18] = f18;
        int i26 = i19 + 1;
        fArr[i19] = f19;
        this.f277727d = i26 + 1;
        fArr[i26] = f26;
    }

    public final void f(byte b16) {
        int i16 = this.f277725b;
        byte[] bArr = this.f277724a;
        if (i16 == bArr.length) {
            byte[] bArr2 = new byte[bArr.length * 2];
            System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
            this.f277724a = bArr2;
        }
        byte[] bArr3 = this.f277724a;
        int i17 = this.f277725b;
        this.f277725b = i17 + 1;
        bArr3[i17] = b16;
    }

    public final void g(int i16) {
        float[] fArr = this.f277726c;
        if (fArr.length < this.f277727d + i16) {
            float[] fArr2 = new float[fArr.length * 2];
            System.arraycopy(fArr, 0, fArr2, 0, fArr.length);
            this.f277726c = fArr2;
        }
    }

    public void h(b1 b1Var) {
        int i16;
        int i17 = 0;
        for (int i18 = 0; i18 < this.f277725b; i18++) {
            byte b16 = this.f277724a[i18];
            if (b16 == 0) {
                float[] fArr = this.f277726c;
                int i19 = i17 + 1;
                i16 = i19 + 1;
                b1Var.a(fArr[i17], fArr[i19]);
            } else if (b16 != 1) {
                if (b16 == 2) {
                    float[] fArr2 = this.f277726c;
                    int i26 = i17 + 1;
                    float f16 = fArr2[i17];
                    int i27 = i26 + 1;
                    float f17 = fArr2[i26];
                    int i28 = i27 + 1;
                    float f18 = fArr2[i27];
                    int i29 = i28 + 1;
                    float f19 = fArr2[i28];
                    int i36 = i29 + 1;
                    float f26 = fArr2[i29];
                    i17 = i36 + 1;
                    b1Var.d(f16, f17, f18, f19, f26, fArr2[i36]);
                } else if (b16 == 3) {
                    float[] fArr3 = this.f277726c;
                    int i37 = i17 + 1;
                    int i38 = i37 + 1;
                    int i39 = i38 + 1;
                    b1Var.c(fArr3[i17], fArr3[i37], fArr3[i38], fArr3[i39]);
                    i17 = i39 + 1;
                } else if (b16 != 8) {
                    boolean z16 = (b16 & 2) != 0;
                    boolean z17 = (b16 & 1) != 0;
                    float[] fArr4 = this.f277726c;
                    int i46 = i17 + 1;
                    float f27 = fArr4[i17];
                    int i47 = i46 + 1;
                    float f28 = fArr4[i46];
                    int i48 = i47 + 1;
                    float f29 = fArr4[i47];
                    int i49 = i48 + 1;
                    b1Var.e(f27, f28, f29, z16, z17, fArr4[i48], fArr4[i49]);
                    i17 = i49 + 1;
                } else {
                    b1Var.close();
                }
            } else {
                float[] fArr5 = this.f277726c;
                int i56 = i17 + 1;
                i16 = i56 + 1;
                b1Var.b(fArr5[i17], fArr5[i56]);
            }
            i17 = i16;
        }
    }
}
