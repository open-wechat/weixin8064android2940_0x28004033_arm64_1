package com.tencent.mm.plugin.finder.profile.filter;

import java.util.LinkedList;
import wq4.n94;

/* loaded from: classes2.dex */
public final class g implements p {

    /* renamed from: a, reason: collision with root package name */
    public final n94 f116441a;

    public g(n94 collectionInfoList) {
        kotlin.jvm.internal.o.g(collectionInfoList, "collectionInfoList");
        this.f116441a = collectionInfoList;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.p
    public com.tencent.mm.protobuf.g a() {
        return null;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.p
    public int b() {
        return this.f116441a.f405524e;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.p
    public int c() {
        return 1;
    }

    @Override // com.tencent.mm.plugin.finder.profile.filter.p
    public LinkedList d() {
        LinkedList collection_info = this.f116441a.f405523d;
        kotlin.jvm.internal.o.f(collection_info, "collection_info");
        return collection_info;
    }
}
