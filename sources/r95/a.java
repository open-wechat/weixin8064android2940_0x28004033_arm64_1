package r95;

import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f343655a;

    /* renamed from: b, reason: collision with root package name */
    public int f343656b;

    /* renamed from: c, reason: collision with root package name */
    public int f343657c;

    /* renamed from: d, reason: collision with root package name */
    public long f343658d;

    /* renamed from: e, reason: collision with root package name */
    public long f343659e;

    public a(String tag) {
        o.g(tag, "tag");
        this.f343655a = tag;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f343655a, ((a) obj).f343655a);
    }

    public int hashCode() {
        return this.f343655a.hashCode();
    }

    public String toString() {
        return "TraceInfo(tag=" + this.f343655a + ')';
    }
}
