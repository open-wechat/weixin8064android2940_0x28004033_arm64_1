package b91;

import com.tencent.mm.plugin.appbrand.launching.r8;

/* loaded from: classes5.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f13181a;

    /* renamed from: b, reason: collision with root package name */
    public final r8 f13182b;

    public d(boolean z16, r8 reason) {
        kotlin.jvm.internal.o.g(reason, "reason");
        this.f13181a = z16;
        this.f13182b = reason;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f13181a == dVar.f13181a && this.f13182b == dVar.f13182b;
    }

    public int hashCode() {
        return (Boolean.hashCode(this.f13181a) * 31) + this.f13182b.hashCode();
    }

    public String toString() {
        return "AwaitCgiSyncCondition(await=" + this.f13181a + ", reason=" + this.f13182b + ')';
    }
}
