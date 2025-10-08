package mj3;

import kotlin.jvm.internal.o;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f305614a;

    /* renamed from: b, reason: collision with root package name */
    public final long f305615b;

    /* renamed from: c, reason: collision with root package name */
    public final long f305616c;

    /* renamed from: d, reason: collision with root package name */
    public final float f305617d;

    public a(String path, long j16, long j17, float f16) {
        o.g(path, "path");
        this.f305614a = path;
        this.f305615b = j16;
        this.f305616c = j17;
        this.f305617d = f16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f305614a, aVar.f305614a) && this.f305615b == aVar.f305615b && this.f305616c == aVar.f305616c && Float.compare(this.f305617d, aVar.f305617d) == 0;
    }

    public int hashCode() {
        return (((((this.f305614a.hashCode() * 31) + Long.hashCode(this.f305615b)) * 31) + Long.hashCode(this.f305616c)) * 31) + Float.hashCode(this.f305617d);
    }

    public String toString() {
        return "EditRenderScript(path=" + this.f305614a + ", startMs=" + this.f305615b + ", endMS=" + this.f305616c + ", playRate=" + this.f305617d + ')';
    }
}
