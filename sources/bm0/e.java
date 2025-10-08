package bm0;

import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;

/* loaded from: classes7.dex */
public final class e {

    /* renamed from: a */
    public final Object f16977a;

    /* renamed from: b */
    public f f16978b;

    public e(Object obj, f status, int i16, i iVar) {
        status = (i16 & 2) != 0 ? f.f16979d : status;
        o.g(status, "status");
        this.f16977a = obj;
        this.f16978b = status;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        return o.b(this.f16977a, eVar.f16977a) && this.f16978b == eVar.f16978b;
    }

    public int hashCode() {
        Object obj = this.f16977a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f16978b.hashCode();
    }

    public String toString() {
        return "CameraKitPreloadModel(preload=" + this.f16977a + ", status=" + this.f16978b + ')';
    }
}
