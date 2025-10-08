package sc;

import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final String f354656a;

    public a(String appId) {
        o.g(appId, "appId");
        this.f354656a = appId;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof a) && o.b(this.f354656a, ((a) obj).f354656a);
    }

    public int hashCode() {
        return this.f354656a.hashCode();
    }

    public String toString() {
        return "LiteAppCrashReportData(appId=" + this.f354656a + ')';
    }
}
