package nd0;

import android.graphics.Insets;

/* loaded from: classes12.dex */
public final class l {

    /* renamed from: e, reason: collision with root package name */
    public static final l f310057e = new l(0, 0, 0, 0);

    /* renamed from: a, reason: collision with root package name */
    public final int f310058a;

    /* renamed from: b, reason: collision with root package name */
    public final int f310059b;

    /* renamed from: c, reason: collision with root package name */
    public final int f310060c;

    /* renamed from: d, reason: collision with root package name */
    public final int f310061d;

    public l(int i16, int i17, int i18, int i19) {
        this.f310058a = i16;
        this.f310059b = i17;
        this.f310060c = i18;
        this.f310061d = i19;
    }

    public static l a(int i16, int i17, int i18, int i19) {
        return (i16 == 0 && i17 == 0 && i18 == 0 && i19 == 0) ? f310057e : new l(i16, i17, i18, i19);
    }

    public static l b(Insets insets) {
        return a(insets.left, insets.top, insets.right, insets.bottom);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || l.class != obj.getClass()) {
            return false;
        }
        l lVar = (l) obj;
        return this.f310061d == lVar.f310061d && this.f310058a == lVar.f310058a && this.f310060c == lVar.f310060c && this.f310059b == lVar.f310059b;
    }

    public int hashCode() {
        return (((((this.f310058a * 31) + this.f310059b) * 31) + this.f310060c) * 31) + this.f310061d;
    }

    public String toString() {
        return "Insets{left=" + this.f310058a + ", top=" + this.f310059b + ", right=" + this.f310060c + ", bottom=" + this.f310061d + '}';
    }
}
