package t2;

import android.content.res.Resources;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final Resources.Theme f360287a;

    /* renamed from: b, reason: collision with root package name */
    public final int f360288b;

    public b(Resources.Theme theme, int i16) {
        o.g(theme, "theme");
        this.f360287a = theme;
        this.f360288b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f360287a, bVar.f360287a) && this.f360288b == bVar.f360288b;
    }

    public int hashCode() {
        return (this.f360287a.hashCode() * 31) + Integer.hashCode(this.f360288b);
    }

    public String toString() {
        return "Key(theme=" + this.f360287a + ", id=" + this.f360288b + ')';
    }
}
