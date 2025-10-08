package x3;

import android.graphics.Insets;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: e, reason: collision with root package name */
    public static final d f419667e = new d(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f419668a;

    /* renamed from: b, reason: collision with root package name */
    public final int f419669b;

    /* renamed from: c, reason: collision with root package name */
    public final int f419670c;

    /* renamed from: d, reason: collision with root package name */
    public final int f419671d;

    public d(int i16, int i17, int i18, int i19) {
        this.f419668a = i16;
        this.f419669b = i17;
        this.f419670c = i18;
        this.f419671d = i19;
    }

    public static d a(int i16, int i17, int i18, int i19) {
        return (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) ? f419667e : new d(i16, i17, i18, i19);
    }

    public static d b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public Insets c() {
        return c.a(this.f419668a, this.f419669b, this.f419670c, this.f419671d);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || d.class != obj.getClass()) {
            return false;
        }
        d dVar = (d) obj;
        return this.f419671d == dVar.f419671d && this.f419668a == dVar.f419668a && this.f419670c == dVar.f419670c && this.f419669b == dVar.f419669b;
    }

    public int hashCode() {
        return (((((this.f419668a * 31) + this.f419669b) * 31) + this.f419670c) * 31) + this.f419671d;
    }

    public String toString() {
        return "Insets{left=" + this.f419668a + ", top=" + this.f419669b + ", right=" + this.f419670c + ", bottom=" + this.f419671d + '}';
    }
}
