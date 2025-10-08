package xo0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final b f425688a;

    /* renamed from: b, reason: collision with root package name */
    public final int f425689b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f425690c;

    public a(b ratio, int i16, boolean z16) {
        o.g(ratio, "ratio");
        this.f425688a = ratio;
        this.f425689b = i16;
        this.f425690c = z16;
    }

    public static a a(a aVar, b ratio, int i16, boolean z16, int i17, Object obj) {
        if ((i17 & 1) != 0) {
            ratio = aVar.f425688a;
        }
        if ((i17 & 2) != 0) {
            i16 = aVar.f425689b;
        }
        if ((i17 & 4) != 0) {
            z16 = aVar.f425690c;
        }
        aVar.getClass();
        o.g(ratio, "ratio");
        return new a(ratio, i16, z16);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f425688a, aVar.f425688a) && this.f425689b == aVar.f425689b && this.f425690c == aVar.f425690c;
    }

    public int hashCode() {
        return (((this.f425688a.hashCode() * 31) + Integer.hashCode(this.f425689b)) * 31) + Boolean.hashCode(this.f425690c);
    }

    public String toString() {
        return "CanvasAspectRatioInfo(ratio=" + this.f425688a + ", iconRes=" + this.f425689b + ", isSelected=" + this.f425690c + ')';
    }

    public /* synthetic */ a(b bVar, int i16, boolean z16, int i17, i iVar) {
        this(bVar, i16, (i17 & 4) != 0 ? false : z16);
    }
}
