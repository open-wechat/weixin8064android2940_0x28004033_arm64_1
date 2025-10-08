package ha4;

import nt0.g9;

/* loaded from: classes4.dex */
public class f0 {

    /* renamed from: m, reason: collision with root package name */
    public static int f260269m;

    /* renamed from: a, reason: collision with root package name */
    public String f260270a;

    /* renamed from: b, reason: collision with root package name */
    public final String f260271b;

    /* renamed from: c, reason: collision with root package name */
    public String f260272c;

    /* renamed from: d, reason: collision with root package name */
    public final String f260273d;

    /* renamed from: e, reason: collision with root package name */
    public final String f260274e;

    /* renamed from: f, reason: collision with root package name */
    public String f260275f;

    /* renamed from: g, reason: collision with root package name */
    public byte[] f260276g;

    /* renamed from: h, reason: collision with root package name */
    public int f260277h;

    /* renamed from: i, reason: collision with root package name */
    public final int f260278i;

    /* renamed from: j, reason: collision with root package name */
    public final int f260279j;

    /* renamed from: k, reason: collision with root package name */
    public int f260280k;

    /* renamed from: l, reason: collision with root package name */
    public final String f260281l;

    public f0(String str, String str2, String str3, int i16, String str4, byte[] bArr) {
        int iT;
        String strTrim;
        this.f260270a = str;
        this.f260271b = str2;
        this.f260273d = str3;
        this.f260278i = i16;
        this.f260274e = str4;
        this.f260276g = bArr;
        if (f260269m == Integer.MAX_VALUE) {
            f260269m = 0;
        }
        int i17 = f260269m + 1;
        f260269m = i17;
        this.f260279j = i17;
        if (i16 != 1 || (iT = g9.t(str)) == -1 || (strTrim = str.substring(0, iT).trim()) == null || strTrim.length() <= 0) {
            return;
        }
        this.f260281l = strTrim;
        this.f260270a = str.substring(iT + 1).trim();
    }
}
