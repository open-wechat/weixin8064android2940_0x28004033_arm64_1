package oh1;

import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final h3 f319531a;

    /* renamed from: b, reason: collision with root package name */
    public final int f319532b;

    /* renamed from: c, reason: collision with root package name */
    public final int f319533c;

    /* renamed from: d, reason: collision with root package name */
    public final int f319534d;

    /* renamed from: e, reason: collision with root package name */
    public final int f319535e;

    public d(h3 holder, int i16, int i17, int i18, int i19) {
        kotlin.jvm.internal.o.g(holder, "holder");
        this.f319531a = holder;
        this.f319532b = i16;
        this.f319533c = i17;
        this.f319534d = i18;
        this.f319535e = i19;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f319531a, dVar.f319531a) && this.f319532b == dVar.f319532b && this.f319533c == dVar.f319533c && this.f319534d == dVar.f319534d && this.f319535e == dVar.f319535e;
    }

    public int hashCode() {
        return (((((((this.f319531a.hashCode() * 31) + Integer.hashCode(this.f319532b)) * 31) + Integer.hashCode(this.f319533c)) * 31) + Integer.hashCode(this.f319534d)) * 31) + Integer.hashCode(this.f319535e);
    }

    public String toString() {
        return "MoveInfo(holder=" + this.f319531a + ", fromX=" + this.f319532b + ", fromY=" + this.f319533c + ", toX=" + this.f319534d + ", toY=" + this.f319535e + ')';
    }
}
