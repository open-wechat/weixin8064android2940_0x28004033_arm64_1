package b91;

import com.tencent.mm.plugin.appbrand.permission.AppRuntimeApiPermissionBundle;

/* loaded from: classes5.dex */
public final class q extends r {

    /* renamed from: a, reason: collision with root package name */
    public final AppRuntimeApiPermissionBundle f13212a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q(AppRuntimeApiPermissionBundle permission) {
        super(null);
        kotlin.jvm.internal.o.g(permission, "permission");
        this.f13212a = permission;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof q) && kotlin.jvm.internal.o.b(this.f13212a, ((q) obj).f13212a);
    }

    public int hashCode() {
        return this.f13212a.hashCode();
    }

    public String toString() {
        return "Succeed(permission=" + this.f13212a + ')';
    }
}
