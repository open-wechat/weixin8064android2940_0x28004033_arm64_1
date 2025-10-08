package do0;

import com.tencent.maas.base.MJID;

/* loaded from: classes12.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f215120a;

    /* renamed from: b, reason: collision with root package name */
    public final String f215121b;

    public d(MJID segmentID, String roleID) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        this.f215120a = segmentID;
        this.f215121b = roleID;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return kotlin.jvm.internal.o.b(this.f215120a, dVar.f215120a) && kotlin.jvm.internal.o.b(this.f215121b, dVar.f215121b);
    }

    public int hashCode() {
        return (this.f215120a.hashCode() * 31) + this.f215121b.hashCode();
    }

    public String toString() {
        return "RequestIdentity(segmentID=" + this.f215120a + ", roleID=" + this.f215121b + ')';
    }
}
