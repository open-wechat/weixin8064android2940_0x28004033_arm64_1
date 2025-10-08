package hw0;

/* loaded from: classes13.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public int f265373a = 0;

    /* renamed from: b, reason: collision with root package name */
    public int f265374b = 0;

    /* renamed from: c, reason: collision with root package name */
    public int f265375c = 0;

    /* renamed from: d, reason: collision with root package name */
    public final short[] f265376d;

    public a(int i16) {
        this.f265376d = new short[i16 <= 1 ? 512 : i16];
    }

    public int a(short[] sArr, int i16) {
        if (i16 > sArr.length) {
            i16 = sArr.length;
        }
        if (i16 == 0) {
            return 0;
        }
        short[] sArr2 = this.f265376d;
        int length = sArr2.length;
        int i17 = this.f265375c;
        if (i16 >= i17) {
            i16 = i17;
        }
        int i18 = this.f265373a;
        if (i16 <= length - i18) {
            System.arraycopy(sArr2, i18, sArr, 0, i16);
            int i19 = this.f265373a + i16;
            this.f265373a = i19;
            if (i19 >= length) {
                this.f265373a = 0;
            }
        } else {
            int i26 = length - i18;
            System.arraycopy(sArr2, i18, sArr, 0, i26);
            int i27 = i16 - i26;
            System.arraycopy(sArr2, 0, sArr, i26, i27);
            this.f265373a = i27;
        }
        this.f265375c -= i16;
        return i16;
    }
}
