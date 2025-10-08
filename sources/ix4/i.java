package ix4;

import java.util.ArrayList;

/* loaded from: classes14.dex */
public final class i {

    /* renamed from: a */
    public final ArrayList f275004a;

    /* renamed from: b */
    public final ArrayList f275005b;

    /* renamed from: c */
    public final ArrayList f275006c;

    /* renamed from: d */
    public final oh5.g f275007d;

    /* renamed from: e */
    public final oh5.g f275008e;

    /* renamed from: f */
    public final oh5.g f275009f;

    public i(ArrayList fpsList, ArrayList refreshList, ArrayList sensitivityList) {
        kotlin.jvm.internal.o.g(fpsList, "fpsList");
        kotlin.jvm.internal.o.g(refreshList, "refreshList");
        kotlin.jvm.internal.o.g(sensitivityList, "sensitivityList");
        this.f275004a = fpsList;
        this.f275005b = refreshList;
        this.f275006c = sensitivityList;
        this.f275007d = oh5.h.a(new f(this));
        this.f275008e = oh5.h.a(new g(this));
        this.f275009f = oh5.h.a(new h(this));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof i)) {
            return false;
        }
        i iVar = (i) obj;
        return kotlin.jvm.internal.o.b(this.f275004a, iVar.f275004a) && kotlin.jvm.internal.o.b(this.f275005b, iVar.f275005b) && kotlin.jvm.internal.o.b(this.f275006c, iVar.f275006c);
    }

    public int hashCode() {
        return (((this.f275004a.hashCode() * 31) + this.f275005b.hashCode()) * 31) + this.f275006c.hashCode();
    }

    public String toString() {
        return "scrollFpsInfo{ avgFps:" + ((Number) ((oh5.n) this.f275007d).getValue()).doubleValue() + " avgRefresh:" + ((Number) ((oh5.n) this.f275008e).getValue()).doubleValue() + " avgSensitivity:" + ((Number) ((oh5.n) this.f275009f).getValue()).doubleValue() + '}';
    }
}
