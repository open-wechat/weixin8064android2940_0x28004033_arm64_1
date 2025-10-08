package e4;

/* loaded from: classes12.dex */
public class a {

    /* renamed from: e, reason: collision with root package name */
    public static final byte[] f218361e = new byte[1792];

    /* renamed from: a, reason: collision with root package name */
    public final CharSequence f218362a;

    /* renamed from: b, reason: collision with root package name */
    public final int f218363b;

    /* renamed from: c, reason: collision with root package name */
    public int f218364c;

    /* renamed from: d, reason: collision with root package name */
    public char f218365d;

    static {
        for (int i16 = 0; i16 < 1792; i16++) {
            f218361e[i16] = Character.getDirectionality(i16);
        }
    }

    public a(CharSequence charSequence, boolean z16) {
        this.f218362a = charSequence;
        this.f218363b = charSequence.length();
    }

    public byte a() {
        int i16 = this.f218364c - 1;
        CharSequence charSequence = this.f218362a;
        char cCharAt = charSequence.charAt(i16);
        this.f218365d = cCharAt;
        if (Character.isLowSurrogate(cCharAt)) {
            int iCodePointBefore = Character.codePointBefore(charSequence, this.f218364c);
            this.f218364c -= Character.charCount(iCodePointBefore);
            return Character.getDirectionality(iCodePointBefore);
        }
        this.f218364c--;
        char c16 = this.f218365d;
        return c16 < '\u0700' ? f218361e[c16] : Character.getDirectionality(c16);
    }
}
