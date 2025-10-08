package ko0;

import com.tencent.maas.base.MJID;
import com.tencent.maas.model.time.MJTime;
import java.util.List;

/* loaded from: classes6.dex */
public final class t {

    /* renamed from: a, reason: collision with root package name */
    public final MJID f291811a;

    /* renamed from: b, reason: collision with root package name */
    public final String f291812b;

    /* renamed from: c, reason: collision with root package name */
    public final String f291813c;

    /* renamed from: d, reason: collision with root package name */
    public final String f291814d;

    /* renamed from: e, reason: collision with root package name */
    public final List f291815e;

    /* renamed from: f, reason: collision with root package name */
    public final MJTime f291816f;

    /* renamed from: g, reason: collision with root package name */
    public final op0.a f291817g;

    public t(MJID segmentID, String roleID, String roleName, String originNarrationFilePath, List captionItems, MJTime totalDurationIncludingExpandable, op0.a materialPrefix) {
        kotlin.jvm.internal.o.g(segmentID, "segmentID");
        kotlin.jvm.internal.o.g(roleID, "roleID");
        kotlin.jvm.internal.o.g(roleName, "roleName");
        kotlin.jvm.internal.o.g(originNarrationFilePath, "originNarrationFilePath");
        kotlin.jvm.internal.o.g(captionItems, "captionItems");
        kotlin.jvm.internal.o.g(totalDurationIncludingExpandable, "totalDurationIncludingExpandable");
        kotlin.jvm.internal.o.g(materialPrefix, "materialPrefix");
        this.f291811a = segmentID;
        this.f291812b = roleID;
        this.f291813c = roleName;
        this.f291814d = originNarrationFilePath;
        this.f291815e = captionItems;
        this.f291816f = totalDurationIncludingExpandable;
        this.f291817g = materialPrefix;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        return kotlin.jvm.internal.o.b(this.f291811a, tVar.f291811a) && kotlin.jvm.internal.o.b(this.f291812b, tVar.f291812b) && kotlin.jvm.internal.o.b(this.f291813c, tVar.f291813c) && kotlin.jvm.internal.o.b(this.f291814d, tVar.f291814d) && kotlin.jvm.internal.o.b(this.f291815e, tVar.f291815e) && kotlin.jvm.internal.o.b(this.f291816f, tVar.f291816f) && this.f291817g == tVar.f291817g;
    }

    public int hashCode() {
        return (((((((((((this.f291811a.hashCode() * 31) + this.f291812b.hashCode()) * 31) + this.f291813c.hashCode()) * 31) + this.f291814d.hashCode()) * 31) + this.f291815e.hashCode()) * 31) + this.f291816f.hashCode()) * 31) + this.f291817g.hashCode();
    }

    public String toString() {
        return "TimbreRequestGroup(segmentID=" + this.f291811a + ", roleID=" + this.f291812b + ", roleName=" + this.f291813c + ", originNarrationFilePath=" + this.f291814d + ", captionItems=" + this.f291815e + ", totalDurationIncludingExpandable=" + this.f291816f + ", materialPrefix=" + this.f291817g + ')';
    }
}
