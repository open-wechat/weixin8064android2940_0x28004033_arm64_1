package g71;

import android.net.Uri;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final Uri f236481a;

    /* renamed from: b, reason: collision with root package name */
    public final long f236482b;

    /* renamed from: c, reason: collision with root package name */
    public final long f236483c;

    /* renamed from: d, reason: collision with root package name */
    public final long f236484d;

    /* renamed from: e, reason: collision with root package name */
    public final String f236485e;

    /* renamed from: f, reason: collision with root package name */
    public final int f236486f;

    /* renamed from: g, reason: collision with root package name */
    public final String f236487g;

    /* renamed from: h, reason: collision with root package name */
    public final int f236488h;

    public i(Uri uri, long j16, long j17, long j18, String str, int i16, String str2) {
        this(uri, j16, j16, j18, str, i16, str2, -1);
    }

    public String toString() {
        return "DataSpec[uri=" + this.f236481a + ", absPos=" + this.f236482b + ", pos=" + this.f236483c + ", len=" + this.f236484d + ", key=" + this.f236485e + ", flags=" + this.f236486f + ", uuid=" + this.f236487g + "]";
    }

    public i(Uri uri, long j16, long j17, long j18, String str, int i16, String str2, int i17) {
        boolean z16 = true;
        try {
            if (!(j16 >= 0)) {
                throw new IllegalArgumentException();
            }
            if (!(j17 >= 0)) {
                throw new IllegalArgumentException();
            }
            if (j18 <= 0 && j18 != -1) {
                z16 = false;
            }
            if (!z16) {
                throw new IllegalArgumentException();
            }
            this.f236481a = uri;
            this.f236482b = j16;
            this.f236483c = j17;
            this.f236484d = j18;
            this.f236485e = str;
            this.f236486f = i16;
            this.f236487g = str2;
            this.f236488h = i17;
        } catch (IllegalArgumentException e16) {
            throw new z(e16);
        }
    }
}
