package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class pd0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f107832d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ be0 f107833e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pd0(ViewGroup viewGroup, be0 be0Var) {
        super(0);
        this.f107832d = viewGroup;
        this.f107833e = be0Var;
    }

    @Override // di5.a
    public Object invoke() {
        aj0.c cVar = this.f107833e.f106084p;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.live.view.FinderBaseLivePluginLayout");
        return new y92.j(this.f107832d, (com.tencent.mm.plugin.finder.live.view.k0) cVar);
    }
}
