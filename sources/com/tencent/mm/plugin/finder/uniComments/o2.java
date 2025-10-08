package com.tencent.mm.plugin.finder.uniComments;

/* loaded from: classes2.dex */
public final class o2 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ di5.a f122567a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ di5.a f122568b;

    public o2(di5.a aVar, di5.a aVar2) {
        this.f122567a = aVar;
        this.f122568b = aVar2;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            this.f122567a.invoke();
        } else {
            this.f122568b.invoke();
        }
        return oh5.f0.f319900a;
    }
}
