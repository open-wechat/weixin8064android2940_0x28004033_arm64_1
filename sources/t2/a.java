package t2;

import e2.e;
import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a */
    public final e f360285a;

    /* renamed from: b */
    public final int f360286b;

    public a(e imageVector, int i16) {
        o.g(imageVector, "imageVector");
        this.f360285a = imageVector;
        this.f360286b = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f360285a, aVar.f360285a) && this.f360286b == aVar.f360286b;
    }

    public int hashCode() {
        return (this.f360285a.hashCode() * 31) + Integer.hashCode(this.f360286b);
    }

    public String toString() {
        return "ImageVectorEntry(imageVector=" + this.f360285a + ", configFlags=" + this.f360286b + ')';
    }
}
