package r42;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final int f341949a;

    /* renamed from: b, reason: collision with root package name */
    public final String f341950b;

    /* renamed from: c, reason: collision with root package name */
    public final String f341951c;

    /* renamed from: d, reason: collision with root package name */
    public final String f341952d;

    /* renamed from: e, reason: collision with root package name */
    public final String f341953e;

    public a(int i16, String carouselAutoSequence, String carouselManSequence, String carouselShowSequence, String carouselClickSequence, int i17, i iVar) {
        i16 = (i17 & 1) != 0 ? -1 : i16;
        carouselAutoSequence = (i17 & 2) != 0 ? "" : carouselAutoSequence;
        carouselManSequence = (i17 & 4) != 0 ? "" : carouselManSequence;
        carouselShowSequence = (i17 & 8) != 0 ? "" : carouselShowSequence;
        carouselClickSequence = (i17 & 16) != 0 ? "" : carouselClickSequence;
        o.g(carouselAutoSequence, "carouselAutoSequence");
        o.g(carouselManSequence, "carouselManSequence");
        o.g(carouselShowSequence, "carouselShowSequence");
        o.g(carouselClickSequence, "carouselClickSequence");
        this.f341949a = i16;
        this.f341950b = carouselAutoSequence;
        this.f341951c = carouselManSequence;
        this.f341952d = carouselShowSequence;
        this.f341953e = carouselClickSequence;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.f341949a == aVar.f341949a && o.b(this.f341950b, aVar.f341950b) && o.b(this.f341951c, aVar.f341951c) && o.b(this.f341952d, aVar.f341952d) && o.b(this.f341953e, aVar.f341953e);
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.f341949a) * 31) + this.f341950b.hashCode()) * 31) + this.f341951c.hashCode()) * 31) + this.f341952d.hashCode()) * 31) + this.f341953e.hashCode();
    }

    public String toString() {
        return "(carouselIndex=" + this.f341949a + ", carouselAutoSequence=" + this.f341950b + ", carouselManSequence=" + this.f341951c + ", carouselShowSequence=" + this.f341952d + ", carouselClickSequence=" + this.f341953e + ')';
    }
}
