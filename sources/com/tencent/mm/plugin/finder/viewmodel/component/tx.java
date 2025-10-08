package com.tencent.mm.plugin.finder.viewmodel.component;

/* loaded from: classes8.dex */
public final class tx extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t21.h f127949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qy f127950e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tx(t21.h hVar, qy qyVar) {
        super(0);
        this.f127949d = hVar;
        this.f127950e = qyVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("onLinkingDevice mrDevice:");
        t21.h hVar = this.f127949d;
        sb6.append(hVar);
        com.tencent.mm.sdk.platformtools.m2.j("FinderProjectionScreenUIC", sb6.toString(), null);
        qy qyVar = this.f127950e;
        qyVar.f127555w = hVar;
        qyVar.f127556x = qyVar.f127557y;
        qyVar.E = nt0.kc.c();
        qyVar.L3(3);
        return oh5.f0.f319900a;
    }
}
