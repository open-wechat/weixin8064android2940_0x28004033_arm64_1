package u81;

/* loaded from: classes8.dex */
public final class i {

    /* renamed from: a, reason: collision with root package name */
    public final t21.h f371349a;

    /* renamed from: b, reason: collision with root package name */
    public boolean f371350b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f371351c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f371352d;

    public i(t21.h mrDevice) {
        kotlin.jvm.internal.o.g(mrDevice, "mrDevice");
        this.f371349a = mrDevice;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!kotlin.jvm.internal.o.b(i.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        kotlin.jvm.internal.o.e(obj, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.xwebplugin.video.cast.MRDeviceWithStatus");
        return kotlin.jvm.internal.o.b(this.f371349a, ((i) obj).f371349a);
    }

    public int hashCode() {
        return this.f371349a.hashCode();
    }

    public String toString() {
        return "MRDeviceWithStatus(mrDevice=" + this.f371349a + ", isSelected=" + this.f371350b + ", isConnectSuccess=" + this.f371351c + ", isConnecting=" + this.f371352d + ')';
    }
}
