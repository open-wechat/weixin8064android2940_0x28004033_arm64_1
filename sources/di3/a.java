package di3;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import wq4.bs5;

/* loaded from: classes6.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final ArrayList f211707a;

    /* renamed from: b, reason: collision with root package name */
    public final int f211708b;

    /* renamed from: c, reason: collision with root package name */
    public final int f211709c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f211710d;

    /* renamed from: e, reason: collision with root package name */
    public final List f211711e;

    /* renamed from: f, reason: collision with root package name */
    public final bs5 f211712f;

    /* renamed from: g, reason: collision with root package name */
    public final boolean f211713g;

    public a(ArrayList templateList, int i16, int i17, com.tencent.mm.protobuf.g gVar, List list, bs5 bs5Var, boolean z16) {
        o.g(templateList, "templateList");
        this.f211707a = templateList;
        this.f211708b = i16;
        this.f211709c = i17;
        this.f211710d = gVar;
        this.f211711e = list;
        this.f211712f = bs5Var;
        this.f211713g = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return o.b(this.f211707a, aVar.f211707a) && this.f211708b == aVar.f211708b && this.f211709c == aVar.f211709c && o.b(this.f211710d, aVar.f211710d) && o.b(this.f211711e, aVar.f211711e) && o.b(this.f211712f, aVar.f211712f) && this.f211713g == aVar.f211713g;
    }

    public int hashCode() {
        int iHashCode = ((((this.f211707a.hashCode() * 31) + Integer.hashCode(this.f211708b)) * 31) + Integer.hashCode(this.f211709c)) * 31;
        com.tencent.mm.protobuf.g gVar = this.f211710d;
        int iHashCode2 = (iHashCode + (gVar == null ? 0 : gVar.hashCode())) * 31;
        List list = this.f211711e;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        bs5 bs5Var = this.f211712f;
        return ((iHashCode3 + (bs5Var != null ? bs5Var.hashCode() : 0)) * 31) + Boolean.hashCode(this.f211713g);
    }

    public String toString() {
        return "FinderTemplateDataRep(templateList=" + this.f211707a + ", maxAge=" + this.f211708b + ", continue_flag=" + this.f211709c + ", pageBuffer=" + this.f211710d + ", tabs=" + this.f211711e + ", curTab=" + this.f211712f + ", useFirstTemplate=" + this.f211713g + ')';
    }
}
