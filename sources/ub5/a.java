package ub5;

import kotlin.jvm.internal.o;
import org.json.JSONArray;

/* loaded from: classes5.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f372007a;

    /* renamed from: b, reason: collision with root package name */
    public final JSONArray f372008b;

    public a(String detectorSource, JSONArray traceDump) {
        o.g(detectorSource, "detectorSource");
        o.g(traceDump, "traceDump");
        this.f372007a = detectorSource;
        this.f372008b = traceDump;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f372007a, aVar.f372007a) && o.b(this.f372008b, aVar.f372008b);
    }

    public int hashCode() {
        return (this.f372007a.hashCode() * 31) + this.f372008b.hashCode();
    }

    public String toString() {
        return "DetectParams(detectorSource=" + this.f372007a + ", traceDump=" + this.f372008b + ')';
    }
}
