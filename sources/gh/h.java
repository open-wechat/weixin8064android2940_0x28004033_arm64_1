package gh;

import kotlin.jvm.internal.o;

/* loaded from: classes5.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final int f247105a;

    /* renamed from: b, reason: collision with root package name */
    public final String f247106b;

    /* renamed from: c, reason: collision with root package name */
    public final String f247107c;

    public h(int i16, String reason, String subReason) {
        o.g(reason, "reason");
        o.g(subReason, "subReason");
        this.f247105a = i16;
        this.f247106b = reason;
        this.f247107c = subReason;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        return this.f247105a == hVar.f247105a && o.b(this.f247106b, hVar.f247106b) && o.b(this.f247107c, hVar.f247107c);
    }

    public int hashCode() {
        int i16 = this.f247105a * 31;
        String str = this.f247106b;
        int iHashCode = (i16 + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.f247107c;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "SmokeResult(code=" + this.f247105a + ", reason=" + this.f247106b + ", subReason=" + this.f247107c + ")";
    }
}
