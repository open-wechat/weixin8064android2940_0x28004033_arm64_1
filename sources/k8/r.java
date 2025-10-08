package k8;

/* loaded from: classes15.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    public final String f287079a;

    /* renamed from: b, reason: collision with root package name */
    public final g8.n f287080b;

    /* renamed from: c, reason: collision with root package name */
    public final int f287081c;

    /* renamed from: d, reason: collision with root package name */
    public final byte[] f287082d;

    public r(boolean z16, String str, int i16, byte[] bArr, int i17, int i18, byte[] bArr2) {
        int i19 = 1;
        j9.a.a((bArr2 == null) ^ (i16 == 0));
        this.f287079a = str;
        this.f287081c = i16;
        this.f287082d = bArr2;
        if (str != null && (str.equals("cbc1") || str.equals("cbcs"))) {
            i19 = 2;
        }
        this.f287080b = new g8.n(i19, bArr, i17, i18);
    }
}
