package t92;

import android.graphics.Rect;
import di5.p;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f362736a;

    /* renamed from: b, reason: collision with root package name */
    public final Rect f362737b;

    /* renamed from: c, reason: collision with root package name */
    public final b f362738c;

    /* renamed from: d, reason: collision with root package name */
    public final p f362739d;

    public a(int i16, Rect dividerRect, b lineShow, p pVar, int i17, i iVar) {
        lineShow = (i17 & 4) != 0 ? b.f362741e : lineShow;
        pVar = (i17 & 8) != 0 ? null : pVar;
        o.g(dividerRect, "dividerRect");
        o.g(lineShow, "lineShow");
        this.f362736a = i16;
        this.f362737b = dividerRect;
        this.f362738c = lineShow;
        this.f362739d = pVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f362736a == aVar.f362736a && o.b(this.f362737b, aVar.f362737b) && this.f362738c == aVar.f362738c && o.b(this.f362739d, aVar.f362739d);
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.f362736a) * 31) + this.f362737b.hashCode()) * 31) + this.f362738c.hashCode()) * 31;
        p pVar = this.f362739d;
        return iHashCode + (pVar == null ? 0 : pVar.hashCode());
    }

    public String toString() {
        return "Config(color=" + this.f362736a + ", dividerRect=" + this.f362737b + ", lineShow=" + this.f362738c + ", skipBlock=" + this.f362739d + ')';
    }
}
