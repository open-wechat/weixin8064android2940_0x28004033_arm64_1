package oh1;

import androidx.recyclerview.widget.h3;

/* loaded from: classes3.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public h3 f319524a;

    /* renamed from: b, reason: collision with root package name */
    public h3 f319525b;

    /* renamed from: c, reason: collision with root package name */
    public final int f319526c;

    /* renamed from: d, reason: collision with root package name */
    public final int f319527d;

    /* renamed from: e, reason: collision with root package name */
    public final int f319528e;

    /* renamed from: f, reason: collision with root package name */
    public final int f319529f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.l f319530g;

    public c(h3 h3Var, h3 h3Var2, int i16, int i17, int i18, int i19, oh5.l lVar) {
        this.f319524a = h3Var;
        this.f319525b = h3Var2;
        this.f319526c = i16;
        this.f319527d = i17;
        this.f319528e = i18;
        this.f319529f = i19;
        this.f319530g = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return kotlin.jvm.internal.o.b(this.f319524a, cVar.f319524a) && kotlin.jvm.internal.o.b(this.f319525b, cVar.f319525b) && this.f319526c == cVar.f319526c && this.f319527d == cVar.f319527d && this.f319528e == cVar.f319528e && this.f319529f == cVar.f319529f && kotlin.jvm.internal.o.b(this.f319530g, cVar.f319530g);
    }

    public int hashCode() {
        h3 h3Var = this.f319524a;
        int iHashCode = (h3Var == null ? 0 : h3Var.hashCode()) * 31;
        h3 h3Var2 = this.f319525b;
        int iHashCode2 = (((((((((iHashCode + (h3Var2 == null ? 0 : h3Var2.hashCode())) * 31) + Integer.hashCode(this.f319526c)) * 31) + Integer.hashCode(this.f319527d)) * 31) + Integer.hashCode(this.f319528e)) * 31) + Integer.hashCode(this.f319529f)) * 31;
        oh5.l lVar = this.f319530g;
        return iHashCode2 + (lVar != null ? lVar.hashCode() : 0);
    }

    public String toString() {
        return "ChangeInfo(oldHolder=" + this.f319524a + ", newHolder=" + this.f319525b + ", fromX=" + this.f319526c + ", fromY=" + this.f319527d + ", toX=" + this.f319528e + ", toY=" + this.f319529f + ", expandInfo=" + this.f319530g + ')';
    }
}
