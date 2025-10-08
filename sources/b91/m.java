package b91;

/* loaded from: classes3.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final String f13206a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f13207b;

    public m(String appId, boolean z16, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 2) != 0 ? false : z16;
        kotlin.jvm.internal.o.g(appId, "appId");
        this.f13206a = appId;
        this.f13207b = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.jvm.internal.o.b(this.f13206a, mVar.f13206a) && this.f13207b == mVar.f13207b;
    }

    public int hashCode() {
        return (this.f13206a.hashCode() * 31) + Boolean.hashCode(this.f13207b);
    }

    public String toString() {
        return "WALaunchCheckDemoInfoParams(appId=" + this.f13206a + ", warmLaunch=" + this.f13207b + ')';
    }
}
