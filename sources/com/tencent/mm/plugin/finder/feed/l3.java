package com.tencent.mm.plugin.finder.feed;

/* loaded from: classes2.dex */
public final class l3 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f101394a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f101395b;

    public l3(di5.a aVar, di5.a aVar2) {
        this.f101394a = aVar;
        this.f101395b = aVar2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            return this.f101395b.invoke();
        }
        this.f101394a.invoke();
        return oh5.f0.f319900a;
    }
}
