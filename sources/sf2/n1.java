package sf2;

/* loaded from: classes2.dex */
public final class n1 implements j5 {

    /* renamed from: d, reason: collision with root package name */
    public final gf5.m4 f355481d;

    public n1(gf5.m4 productCard) {
        kotlin.jvm.internal.o.g(productCard, "productCard");
        this.f355481d = productCard;
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.internal.r0
    public int d(com.tencent.mm.plugin.finder.feed.model.internal.r0 obj) {
        kotlin.jvm.internal.o.g(obj, "obj");
        return ((obj instanceof n1 ? (n1) obj : null) == null || ((n1) obj).f355481d.f242183d != this.f355481d.f242183d) ? -1 : 0;
    }

    public boolean equals(Object obj) {
        n1 n1Var = obj instanceof n1 ? (n1) obj : null;
        return n1Var != null && this.f355481d.f242183d == n1Var.f355481d.f242183d;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f355481d.f242183d;
    }

    @Override // c75.c
    public int h() {
        return n1.class.hashCode();
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("FinderFeedProductListItem:");
        StringBuilder sb7 = new StringBuilder("[product_id=");
        gf5.m4 m4Var = this.f355481d;
        sb7.append(m4Var.f242183d);
        sb7.append(", product_name=");
        sb7.append(m4Var.getTitle());
        sb7.append(", selling_price=");
        sb7.append(m4Var.f242188i);
        sb6.append(sb7.toString());
        String string = sb6.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }
}
