package t32;

import java.util.Map;

/* loaded from: classes7.dex */
public final class z0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f360545a;

    /* renamed from: b, reason: collision with root package name */
    public final Map f360546b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.modelbase.p0 f360547c;

    /* renamed from: d, reason: collision with root package name */
    public final int f360548d;

    public z0(String str, Map values, com.tencent.mm.modelbase.p0 p0Var, int i16) {
        kotlin.jvm.internal.o.g(values, "values");
        this.f360545a = str;
        this.f360546b = values;
        this.f360547c = p0Var;
        this.f360548d = i16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z0)) {
            return false;
        }
        z0 z0Var = (z0) obj;
        return kotlin.jvm.internal.o.b(this.f360545a, z0Var.f360545a) && kotlin.jvm.internal.o.b(this.f360546b, z0Var.f360546b) && kotlin.jvm.internal.o.b(this.f360547c, z0Var.f360547c) && this.f360548d == z0Var.f360548d;
    }

    public int hashCode() {
        String str = this.f360545a;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.f360546b.hashCode()) * 31;
        com.tencent.mm.modelbase.p0 p0Var = this.f360547c;
        return ((iHashCode + (p0Var != null ? p0Var.hashCode() : 0)) * 31) + Integer.hashCode(this.f360548d);
    }

    public String toString() {
        return "ConsumeNewXmlData(subType=" + this.f360545a + ", values=" + this.f360546b + ", addMsgInfo=" + this.f360547c + ", pendingReason=" + this.f360548d + ')';
    }
}
