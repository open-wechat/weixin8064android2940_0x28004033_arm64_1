package com.tencent.mm.plugin.finder.feed;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes2.dex */
public final class ny extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ qy f102733d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l75.a f102734e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.finder.feed.model.f f102735f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f102736g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f102737h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ List f102738i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ CopyOnWriteArrayList f102739m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ny(qy qyVar, l75.a aVar, com.tencent.mm.plugin.finder.feed.model.f fVar, boolean z16, boolean z17, List list, CopyOnWriteArrayList copyOnWriteArrayList) {
        super(0);
        this.f102733d = qyVar;
        this.f102734e = aVar;
        this.f102735f = fVar;
        this.f102736g = z16;
        this.f102737h = z17;
        this.f102738i = list;
        this.f102739m = copyOnWriteArrayList;
    }

    @Override // di5.a
    public Object invoke() {
        boolean zD = com.tencent.mm.plugin.finder.assist.n3.f96932a.d();
        qy qyVar = this.f102733d;
        qyVar.f103021h = false;
        ah0.v.V(new my(zD, this.f102733d, qyVar.d().C3(), this.f102734e, this.f102735f, this.f102736g, this.f102737h, this.f102738i, this.f102739m));
        return oh5.f0.f319900a;
    }
}
