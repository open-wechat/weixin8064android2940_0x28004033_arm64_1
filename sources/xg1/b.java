package xg1;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f423375a;

    /* renamed from: b, reason: collision with root package name */
    public c f423376b;

    public b(String deviceId, c errorType) {
        o.g(deviceId, "deviceId");
        o.g(errorType, "errorType");
        this.f423375a = deviceId;
        this.f423376b = errorType;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f423375a, bVar.f423375a) && this.f423376b == bVar.f423376b;
    }

    public int hashCode() {
        return (this.f423375a.hashCode() * 31) + this.f423376b.hashCode();
    }

    public String toString() {
        return "ErrorInfo(deviceId=" + this.f423375a + ", errorType=" + this.f423376b + ')';
    }
}
