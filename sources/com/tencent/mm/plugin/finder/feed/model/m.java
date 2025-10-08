package com.tencent.mm.plugin.finder.feed.model;

import java.util.LinkedList;

/* loaded from: classes2.dex */
public final class m extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f102285d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h42.a f102286e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f102287f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(n nVar, h42.a aVar, LinkedList linkedList) {
        super(0);
        this.f102285d = nVar;
        this.f102286e = aVar;
        this.f102287f = linkedList;
    }

    @Override // di5.a
    public Object invoke() {
        n nVar = this.f102285d;
        nVar.f().post(new l(this.f102286e, this.f102287f, nVar));
        return oh5.f0.f319900a;
    }
}
