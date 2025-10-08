package t8;

import com.tencent.mm.plugin.appbrand.jsapi.u5;

/* loaded from: classes15.dex */
public final class e0 {

    /* renamed from: a, reason: collision with root package name */
    public final int f362130a;

    /* renamed from: b, reason: collision with root package name */
    public final int f362131b;

    /* renamed from: c, reason: collision with root package name */
    public final int f362132c;

    public e0(int i16, int i17, int i18) {
        this.f362130a = i16;
        this.f362131b = i17;
        this.f362132c = i18;
    }

    public boolean a() {
        return this.f362131b != -1;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e0.class != obj.getClass()) {
            return false;
        }
        e0 e0Var = (e0) obj;
        return this.f362130a == e0Var.f362130a && this.f362131b == e0Var.f362131b && this.f362132c == e0Var.f362132c;
    }

    public int hashCode() {
        return ((((u5.CTRL_INDEX + this.f362130a) * 31) + this.f362131b) * 31) + this.f362132c;
    }
}
