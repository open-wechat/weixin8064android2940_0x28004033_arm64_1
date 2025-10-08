package com.tencent.mm.plugin.finder.feed.model;

import wq4.al2;

/* loaded from: classes2.dex */
public final class o2 extends q2 {

    /* renamed from: c, reason: collision with root package name */
    public final int f102369c;

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f102370d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.protobuf.g f102371e;

    /* renamed from: f, reason: collision with root package name */
    public final al2 f102372f;

    public o2(int i16, com.tencent.mm.protobuf.g gVar, com.tencent.mm.protobuf.g gVar2, al2 al2Var) {
        this.f102369c = i16;
        this.f102370d = gVar;
        this.f102371e = gVar2;
        this.f102372f = al2Var;
        this.f102410a = "Finder.FinderTopicFeedLoader.HotWordLoadMoreRequest";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.q2
    public void a() {
        this.f102411b = new g32.l5(this.f102370d, this.f102369c, this.f102371e, this.f102372f);
        rg0.j1.d().g(this.f102411b);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("hashCode: ");
        sb6.append(hashCode());
        sb6.append(", sceneType:");
        sb6.append(this.f102369c);
        sb6.append(", lastBuffer:");
        com.tencent.mm.protobuf.g gVar = this.f102370d;
        sb6.append(gVar == null ? "null" : com.tencent.mm.sdk.platformtools.z2.b(gVar.f181696a));
        sb6.append(", byPassInfo:");
        com.tencent.mm.protobuf.g gVar2 = this.f102371e;
        sb6.append(gVar2 != null ? com.tencent.mm.sdk.platformtools.z2.b(gVar2.f181696a) : "null");
        return sb6.toString();
    }
}
