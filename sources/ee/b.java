package ee;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final String f220574a;

    /* renamed from: b, reason: collision with root package name */
    public final String f220575b;

    public b(String appId, String str) {
        o.g(appId, "appId");
        this.f220574a = appId;
        this.f220575b = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return o.b(this.f220574a, bVar.f220574a) && o.b(this.f220575b, bVar.f220575b);
    }

    public int hashCode() {
        int iHashCode = this.f220574a.hashCode() * 31;
        String str = this.f220575b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "PendingFinishRuntimeMessage(appId=" + this.f220574a + ", instanceId=" + this.f220575b + ')';
    }
}
