package aj2;

import com.tencent.mm.protocal.protobuf.FinderObject;
import kotlin.jvm.internal.o;

/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f3980a;

    /* renamed from: b, reason: collision with root package name */
    public final FinderObject f3981b;

    public d(String exportId, FinderObject finderObject) {
        o.g(exportId, "exportId");
        o.g(finderObject, "finderObject");
        this.f3980a = exportId;
        this.f3981b = finderObject;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return o.b(this.f3980a, dVar.f3980a) && o.b(this.f3981b, dVar.f3981b);
    }

    public int hashCode() {
        return (this.f3980a.hashCode() * 31) + this.f3981b.hashCode();
    }

    public String toString() {
        return "FinderExportObject(exportId=" + this.f3980a + ", finderObject=" + this.f3981b + ')';
    }
}
