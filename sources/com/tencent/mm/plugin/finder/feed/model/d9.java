package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class d9 extends f9 {

    /* renamed from: c, reason: collision with root package name */
    public final n9 f101922c;

    public d9(n9 params) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f101922c = params;
        this.f102001a = "Finder.FinderTopicFeedLoader.TopicLoadMoreRequest";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.f9
    public void a() {
        qp2.u uVarA = this.f101922c.a();
        this.f102002b = uVarA;
        if (uVarA != null) {
            rg0.j1.d().g(this.f102002b);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("hashCode: ");
        sb6.append(hashCode());
        sb6.append(", type:");
        n9 n9Var = this.f101922c;
        sb6.append(n9Var.f102347a);
        sb6.append(", topic:");
        sb6.append(n9Var.f102348b);
        sb6.append(", lastBuffer:");
        com.tencent.mm.protobuf.g gVar = n9Var.f102354h;
        String strB = gVar != null ? com.tencent.mm.sdk.platformtools.z2.b(gVar.f181696a) : null;
        if (strB == null) {
            strB = "null";
        }
        sb6.append(strB);
        return sb6.toString();
    }
}
