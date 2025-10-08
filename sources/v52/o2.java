package v52;

import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f378596a;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f378597b;

    /* renamed from: c, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f378598c;

    public o2(ArrayList preList, ArrayList sufList, com.tencent.mm.protobuf.g gVar) {
        kotlin.jvm.internal.o.g(preList, "preList");
        kotlin.jvm.internal.o.g(sufList, "sufList");
        this.f378596a = preList;
        this.f378597b = sufList;
        this.f378598c = gVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o2)) {
            return false;
        }
        o2 o2Var = (o2) obj;
        return kotlin.jvm.internal.o.b(this.f378596a, o2Var.f378596a) && kotlin.jvm.internal.o.b(this.f378597b, o2Var.f378597b) && kotlin.jvm.internal.o.b(this.f378598c, o2Var.f378598c);
    }

    public int hashCode() {
        int iHashCode = ((this.f378596a.hashCode() * 31) + this.f378597b.hashCode()) * 31;
        com.tencent.mm.protobuf.g gVar = this.f378598c;
        return iHashCode + (gVar == null ? 0 : gVar.hashCode());
    }

    public String toString() {
        return "SideBarDataCache(preList=" + this.f378596a + ", sufList=" + this.f378597b + ", lastBuffer=" + this.f378598c + ')';
    }
}
