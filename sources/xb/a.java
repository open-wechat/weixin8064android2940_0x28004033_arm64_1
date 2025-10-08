package xb;

import android.graphics.Rect;
import kotlin.jvm.internal.o;

/* loaded from: classes10.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f422018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f422019b;

    /* renamed from: c, reason: collision with root package name */
    public Rect f422020c;

    public a(int i16, String username, Rect rect) {
        o.g(username, "username");
        o.g(rect, "rect");
        this.f422018a = i16;
        this.f422019b = username;
        this.f422020c = rect;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f422018a == aVar.f422018a && o.b(this.f422019b, aVar.f422019b) && o.b(this.f422020c, aVar.f422020c);
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f422018a) * 31) + this.f422019b.hashCode()) * 31) + this.f422020c.hashCode();
    }

    public String toString() {
        return "LayoutInfo(idx=" + this.f422018a + ", username=" + this.f422019b + ", rect=" + this.f422020c + ')';
    }
}
