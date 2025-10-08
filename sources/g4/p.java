package g4;

import android.view.DisplayCutout;

/* loaded from: classes7.dex */
public final class p {

    /* renamed from: a, reason: collision with root package name */
    public final DisplayCutout f235934a;

    public p(DisplayCutout displayCutout) {
        this.f235934a = displayCutout;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        return f4.c.a(this.f235934a, ((p) obj).f235934a);
    }

    public int hashCode() {
        DisplayCutout displayCutout = this.f235934a;
        if (displayCutout == null) {
            return 0;
        }
        return displayCutout.hashCode();
    }

    public String toString() {
        return "DisplayCutoutCompat{" + this.f235934a + "}";
    }
}
