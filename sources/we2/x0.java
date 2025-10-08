package we2;

import java.util.List;

/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: a, reason: collision with root package name */
    public final List f391449a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f391450b;

    /* renamed from: c, reason: collision with root package name */
    public final List f391451c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f391452d;

    public x0(List list, com.tencent.mm.protobuf.g gVar, List list2, com.tencent.mm.protobuf.g gVar2) {
        this.f391449a = list;
        this.f391450b = gVar;
        this.f391451c = list2;
        this.f391452d = gVar2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        return kotlin.jvm.internal.o.b(this.f391449a, x0Var.f391449a) && kotlin.jvm.internal.o.b(this.f391450b, x0Var.f391450b) && kotlin.jvm.internal.o.b(this.f391451c, x0Var.f391451c) && kotlin.jvm.internal.o.b(this.f391452d, x0Var.f391452d);
    }

    public int hashCode() {
        List list = this.f391449a;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        com.tencent.mm.protobuf.g gVar = this.f391450b;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        List list2 = this.f391451c;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        com.tencent.mm.protobuf.g gVar2 = this.f391452d;
        return iHashCode3 + (gVar2 != null ? gVar2.hashCode() : 0);
    }

    public String toString() {
        return "Cache(seeLaterDataList=" + this.f391449a + ", seeLaterLastBuffer=" + this.f391450b + ", megaVideoFlowList=" + this.f391451c + ", megaVideoLastBuffer=" + this.f391452d + ')';
    }
}
