package h9;

import android.net.Uri;
import java.util.Arrays;

/* loaded from: classes8.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f259990a;

    /* renamed from: b, reason: collision with root package name */
    public final byte[] f259991b;

    /* renamed from: c, reason: collision with root package name */
    public final long f259992c;

    /* renamed from: d, reason: collision with root package name */
    public final long f259993d;

    /* renamed from: e, reason: collision with root package name */
    public final long f259994e;

    /* renamed from: f, reason: collision with root package name */
    public final String f259995f;

    /* renamed from: g, reason: collision with root package name */
    public final int f259996g;

    public n(Uri uri, int i16) {
        this(uri, 0L, -1L, null, i16);
    }

    public n a(long j16) {
        long j17 = this.f259994e;
        long j18 = j17 != -1 ? j17 - j16 : -1L;
        return (j16 == 0 && j17 == j18) ? this : new n(this.f259990a, this.f259991b, this.f259992c + j16, this.f259993d + j16, j18, this.f259995f, this.f259996g);
    }

    public String toString() {
        return "DataSpec[" + this.f259990a + ", " + Arrays.toString(this.f259991b) + ", " + this.f259992c + ", " + this.f259993d + ", " + this.f259994e + ", " + this.f259995f + ", " + this.f259996g + "]";
    }

    public n(Uri uri, long j16, long j17, String str) {
        this(uri, j16, j16, j17, str, 0);
    }

    public n(Uri uri, long j16, long j17, String str, int i16) {
        this(uri, j16, j16, j17, str, i16);
    }

    public n(Uri uri, long j16, long j17, long j18, String str, int i16) {
        this(uri, null, j16, j17, j18, str, i16);
    }

    public n(Uri uri, byte[] bArr, long j16, long j17, long j18, String str, int i16) {
        boolean z16 = true;
        j9.a.a(j16 >= 0);
        j9.a.a(j17 >= 0);
        if (j18 <= 0 && j18 != -1) {
            z16 = false;
        }
        j9.a.a(z16);
        this.f259990a = uri;
        this.f259991b = bArr;
        this.f259992c = j16;
        this.f259993d = j17;
        this.f259994e = j18;
        this.f259995f = str;
        this.f259996g = i16;
    }
}
