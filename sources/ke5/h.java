package ke5;

/* loaded from: classes15.dex */
public final class h extends a {

    /* renamed from: c, reason: collision with root package name */
    public short[] f288989c;

    public h(int i16) {
        if (i16 < 0) {
            throw new IllegalArgumentException("initSize < 0");
        }
        this.f288989c = new short[i16];
    }

    public void b(short s16) {
        int i16 = this.f288961b;
        short[] sArr = this.f288989c;
        if (sArr.length - i16 < 1) {
            short[] sArr2 = new short[sArr.length + (sArr.length >> 1)];
            System.arraycopy(sArr, 0, sArr2, 0, i16);
            this.f288989c = sArr2;
        }
        short[] sArr3 = this.f288989c;
        int i17 = this.f288961b;
        sArr3[i17] = s16;
        this.f288961b = i17 + 1;
    }

    public void c(short s16, short s17) {
        b(s16);
        b(s17);
    }

    public void d(short s16, short s17, short s18) {
        b(s16);
        b(s17);
        b(s18);
    }

    public void e(int i16) {
        b((short) i16);
        b((short) (i16 >> 16));
    }
}
