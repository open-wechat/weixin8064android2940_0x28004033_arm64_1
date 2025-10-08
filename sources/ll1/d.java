package ll1;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f298681a;

    public d(String url) {
        o.g(url, "url");
        this.f298681a = url;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof d) && o.b(this.f298681a, ((d) obj).f298681a);
    }

    public int hashCode() {
        return this.f298681a.hashCode();
    }

    public String toString() {
        return "PrefetchRes(url=" + this.f298681a + ')';
    }
}
