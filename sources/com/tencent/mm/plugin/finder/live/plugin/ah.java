package com.tencent.mm.plugin.finder.live.plugin;

import wq4.tx3;

/* loaded from: classes3.dex */
public final class ah extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ eh f105977d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ tx3 f105978e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ah(eh ehVar, tx3 tx3Var) {
        super(0);
        this.f105977d = ehVar;
        this.f105978e = tx3Var;
    }

    @Override // di5.a
    public Object invoke() {
        eh ehVar = this.f105977d;
        vo2.d dVar = (vo2.d) ehVar.P0(vo2.d.class);
        tx3 tx3Var = this.f105978e;
        if (dVar.C3(tx3Var != null ? tx3Var.getString(1) : null, 1)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveDecorationPlugin", "", null);
            eh.s1(ehVar, tx3Var);
        }
        return oh5.f0.f319900a;
    }
}
