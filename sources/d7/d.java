package d7;

import java.util.Arrays;

/* loaded from: classes15.dex */
public class d extends e {

    /* renamed from: h, reason: collision with root package name */
    public int f208457h;

    /* renamed from: i, reason: collision with root package name */
    public g[] f208458i;

    @Override // d7.e
    public int[] a() {
        int i16 = 8;
        int[] iArr = new int[(this.f208457h * 3) + 8];
        Arrays.fill(iArr, 0);
        iArr[0] = this.f208459a;
        int i17 = this.f208457h;
        iArr[1] = ((i17 * 3) + 8) - 2;
        iArr[2] = this.f208461c;
        iArr[3] = this.f208462d;
        iArr[4] = this.f208463e;
        iArr[5] = this.f208464f;
        iArr[6] = this.f208465g;
        iArr[7] = i17;
        for (int i18 = 0; i18 < this.f208457h; i18++) {
            g gVar = this.f208458i[i18];
            iArr[i16] = gVar.f208468a;
            int i19 = i16 + 1;
            iArr[i19] = gVar.f208469b;
            int i26 = i19 + 1;
            iArr[i26] = gVar.f208470c;
            i16 = i26 + 1;
        }
        return iArr;
    }

    @Override // d7.e
    public String toString() {
        return "Continuous{mPointNum=" + this.f208457h + ", mPoint=" + Arrays.toString(this.f208458i) + '}';
    }
}
