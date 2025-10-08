package n42;

import kotlin.jvm.internal.o;
import wq4.nr2;

/* loaded from: classes2.dex */
public final class b {

    /* renamed from: c */
    public static final a f308661c = new a(null);

    /* renamed from: a */
    public final int f308662a;

    /* renamed from: b */
    public final nr2 f308663b;

    public b(int i16, nr2 ext) {
        o.g(ext, "ext");
        this.f308662a = i16;
        this.f308663b = ext;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f308662a == bVar.f308662a && o.b(this.f308663b, bVar.f308663b);
    }

    public int hashCode() {
        return (Integer.hashCode(this.f308662a) * 31) + this.f308663b.hashCode();
    }

    public String toString() {
        return "FinderTipsShowTabExt(tabType=" + this.f308662a + ", ext=" + this.f308663b + ')';
    }
}
