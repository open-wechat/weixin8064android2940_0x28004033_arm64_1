package vl5;

/* loaded from: classes14.dex */
public final class m0 {

    /* renamed from: a, reason: collision with root package name */
    public int f384520a;

    /* renamed from: b, reason: collision with root package name */
    public final int[] f384521b = new int[10];

    public int a() {
        if ((this.f384520a & 128) != 0) {
            return this.f384521b[7];
        }
        return 65535;
    }

    public m0 b(int i16, int i17) {
        if (i16 >= 0) {
            int[] iArr = this.f384521b;
            if (i16 < iArr.length) {
                this.f384520a = (1 << i16) | this.f384520a;
                iArr[i16] = i17;
            }
        }
        return this;
    }
}
