package com.tencent.mm.plugin.finder.feed.model;

/* loaded from: classes2.dex */
public final class e9 extends f9 {

    /* renamed from: c, reason: collision with root package name */
    public final n9 f101974c;

    public e9(n9 params) {
        kotlin.jvm.internal.o.g(params, "params");
        this.f101974c = params;
        this.f102001a = "Finder.FinderTopicFeedLoader.TopicRefreshRequest";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.f9
    public void a() {
        qp2.u uVarA = this.f101974c.a();
        this.f102002b = uVarA;
        if (uVarA != null) {
            rg0.j1.d().g(this.f102002b);
        }
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("hashCode: ");
        sb6.append(hashCode());
        sb6.append(", type:");
        n9 n9Var = this.f101974c;
        sb6.append(n9Var.f102347a);
        sb6.append(", topic:");
        sb6.append(n9Var.f102348b);
        return sb6.toString();
    }
}
