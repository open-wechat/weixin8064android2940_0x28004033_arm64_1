package id1;

import java.nio.ByteBuffer;
import java.util.List;
import yr.p3;

/* loaded from: classes8.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f269303a;

    /* renamed from: b, reason: collision with root package name */
    public final int f269304b;

    /* renamed from: c, reason: collision with root package name */
    public final String f269305c;

    /* renamed from: d, reason: collision with root package name */
    public final ByteBuffer f269306d;

    /* renamed from: e, reason: collision with root package name */
    public final String f269307e;

    /* renamed from: f, reason: collision with root package name */
    public final p3 f269308f;

    /* renamed from: g, reason: collision with root package name */
    public final List f269309g;

    public e(String appId, int i16, String packageMD5, ByteBuffer wasmBuffer, String wasmPath, p3 listener, List list) {
        kotlin.jvm.internal.o.g(appId, "appId");
        kotlin.jvm.internal.o.g(packageMD5, "packageMD5");
        kotlin.jvm.internal.o.g(wasmBuffer, "wasmBuffer");
        kotlin.jvm.internal.o.g(wasmPath, "wasmPath");
        kotlin.jvm.internal.o.g(listener, "listener");
        this.f269303a = appId;
        this.f269304b = i16;
        this.f269305c = packageMD5;
        this.f269306d = wasmBuffer;
        this.f269307e = wasmPath;
        this.f269308f = listener;
        this.f269309g = list;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return kotlin.jvm.internal.o.b(this.f269303a, eVar.f269303a) && this.f269304b == eVar.f269304b && kotlin.jvm.internal.o.b(this.f269305c, eVar.f269305c) && kotlin.jvm.internal.o.b(this.f269306d, eVar.f269306d) && kotlin.jvm.internal.o.b(this.f269307e, eVar.f269307e) && kotlin.jvm.internal.o.b(this.f269308f, eVar.f269308f) && kotlin.jvm.internal.o.b(this.f269309g, eVar.f269309g);
    }

    public int hashCode() {
        int iHashCode = ((((((((((this.f269303a.hashCode() * 31) + Integer.hashCode(this.f269304b)) * 31) + this.f269305c.hashCode()) * 31) + this.f269306d.hashCode()) * 31) + this.f269307e.hashCode()) * 31) + this.f269308f.hashCode()) * 31;
        List list = this.f269309g;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "TaskQueueData(appId=" + this.f269303a + ", appVersion=" + this.f269304b + ", packageMD5=" + this.f269305c + ", wasmBuffer=" + this.f269306d + ", wasmPath=" + this.f269307e + ", listener=" + this.f269308f + ", funcList=" + this.f269309g + ')';
    }
}
