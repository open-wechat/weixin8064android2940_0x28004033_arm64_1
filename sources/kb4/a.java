package kb4;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ra5.p;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public p f288262a;

    /* renamed from: b, reason: collision with root package name */
    public int f288263b;

    public a(p pVar, int i16, int i17, i iVar) {
        pVar = (i17 & 1) != 0 ? null : pVar;
        i16 = (i17 & 2) != 0 ? 12 : i16;
        this.f288262a = pVar;
        this.f288263b = i16;
    }

    public final long a() {
        p pVar = this.f288262a;
        if (pVar != null) {
            return pVar.f343884a;
        }
        return 0L;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f288262a, aVar.f288262a) && this.f288263b == aVar.f288263b;
    }

    public int hashCode() {
        p pVar = this.f288262a;
        return ((pVar == null ? 0 : pVar.hashCode()) * 31) + Integer.hashCode(this.f288263b);
    }

    public String toString() {
        return "VideoEnhancementEffectInfo(effect=" + this.f288262a + ", currentScene=" + this.f288263b + ')';
    }
}
