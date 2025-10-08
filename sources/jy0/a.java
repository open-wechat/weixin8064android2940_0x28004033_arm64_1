package jy0;

import android.text.TextUtils;
import java.io.UnsupportedEncodingException;

/* loaded from: classes10.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f284624a;

    /* renamed from: b, reason: collision with root package name */
    public final long f284625b;

    /* renamed from: c, reason: collision with root package name */
    public final long f284626c;

    /* renamed from: d, reason: collision with root package name */
    public final long f284627d;

    /* renamed from: e, reason: collision with root package name */
    public final String f284628e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f284629f;

    /* renamed from: g, reason: collision with root package name */
    public final long f284630g;

    /* renamed from: h, reason: collision with root package name */
    public long f284631h = -1;

    public a(int i16, long j16, long j17, long j18, String str, boolean z16, long j19) {
        this.f284624a = i16;
        this.f284625b = j16;
        this.f284626c = j17;
        this.f284627d = j18;
        this.f284628e = str;
        this.f284629f = z16;
        this.f284630g = j19;
    }

    public static String a(byte[] bArr, boolean z16) {
        if (bArr == null) {
            return null;
        }
        String str = z16 ? "UTF8" : "Cp437";
        try {
            return new String(bArr, str);
        } catch (UnsupportedEncodingException e16) {
            throw new RuntimeException("System doesn't support ".concat(str), e16);
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || a.class != obj.getClass()) {
            return false;
        }
        a aVar = (a) obj;
        return this.f284626c == aVar.f284626c && this.f284624a == aVar.f284624a && this.f284625b == aVar.f284625b && TextUtils.equals(this.f284628e, aVar.f284628e) && this.f284631h == aVar.f284631h && this.f284630g == aVar.f284630g && this.f284629f == aVar.f284629f && this.f284627d == aVar.f284627d;
    }

    public int hashCode() {
        long j16 = this.f284626c;
        int i16 = (((((int) (j16 ^ (j16 >>> 32))) + 31) * 31) + this.f284624a) * 31;
        long j17 = this.f284625b;
        int iHashCode = i16 + ((int) (j17 ^ (j17 >>> 32)));
        String str = this.f284628e;
        if (str != null) {
            iHashCode = (iHashCode * 31) + str.hashCode();
        }
        long j18 = this.f284631h;
        int i17 = ((iHashCode * 31) + ((int) (j18 ^ (j18 >>> 32)))) * 31;
        long j19 = this.f284630g;
        int i18 = (((i17 + ((int) (j19 ^ (j19 >>> 32)))) * 31) + (this.f284629f ? 1231 : 1237)) * 31;
        long j26 = this.f284627d;
        return i18 + ((int) ((j26 >>> 32) ^ j26));
    }
}
