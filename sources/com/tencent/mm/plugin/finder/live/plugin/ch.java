package com.tencent.mm.plugin.finder.live.plugin;

import wq4.tx3;

/* loaded from: classes3.dex */
public final class ch extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tx3 f106235d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ boolean f106236e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ vo2.d f106237f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ eh f106238g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ch(tx3 tx3Var, boolean z16, vo2.d dVar, eh ehVar) {
        super(0);
        this.f106235d = tx3Var;
        this.f106236e = z16;
        this.f106237f = dVar;
        this.f106238g = ehVar;
    }

    @Override // di5.a
    public Object invoke() {
        StringBuilder sb6 = new StringBuilder("updateBgDecoration loadDecorationRes:");
        tx3 tx3Var = this.f106235d;
        sb6.append(tx3Var != null ? tx3Var.getString(1) : null);
        sb6.append(" result:");
        boolean z16 = this.f106236e;
        sb6.append(z16);
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDecorationPlugin", sb6.toString(), null);
        if (z16) {
            this.f106237f.f385276g = tx3Var;
            eh ehVar = this.f106238g;
            ehVar.t1();
            ehVar.f3734d.postDelayed(ehVar.f106520q, ((Number) x52.nl.f420402a.g().p()).longValue() * 1000);
        }
        return oh5.f0.f319900a;
    }
}
