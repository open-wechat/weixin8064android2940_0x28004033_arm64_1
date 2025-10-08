package com.tencent.mm.plugin.finder.feed.model;

import wq4.al2;

/* loaded from: classes2.dex */
public final class p2 extends q2 {

    /* renamed from: c */
    public final int f102382c;

    /* renamed from: d */
    public final com.tencent.mm.protobuf.g f102383d;

    /* renamed from: e */
    public final al2 f102384e;

    public p2(int i16, com.tencent.mm.protobuf.g gVar, al2 al2Var) {
        this.f102382c = i16;
        this.f102383d = gVar;
        this.f102384e = al2Var;
        this.f102410a = "Finder.FinderTopicFeedLoader.HotWordRefreshRequest";
    }

    @Override // com.tencent.mm.plugin.finder.feed.model.q2
    public void a() {
        this.f102411b = new g32.l5(null, this.f102382c, this.f102383d, this.f102384e);
        rg0.j1.d().g(this.f102411b);
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder("hashCode: ");
        sb6.append(hashCode());
        sb6.append(", sceneType:");
        sb6.append(this.f102382c);
        sb6.append(", byPassInfo:");
        com.tencent.mm.protobuf.g gVar = this.f102383d;
        sb6.append(gVar == null ? "null" : com.tencent.mm.sdk.platformtools.z2.b(gVar.f181696a));
        return sb6.toString();
    }
}
