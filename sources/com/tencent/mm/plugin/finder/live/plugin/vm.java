package com.tencent.mm.plugin.finder.live.plugin;

import android.view.ViewGroup;

/* loaded from: classes3.dex */
public final class vm extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f108758d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kn f108759e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vm(ViewGroup viewGroup, kn knVar) {
        super(0);
        this.f108758d = viewGroup;
        this.f108759e = knVar;
    }

    @Override // di5.a
    public Object invoke() {
        cb2.m mVar;
        boolean z16 = kn.V;
        ViewGroup viewGroup = this.f108758d;
        if (z16) {
            viewGroup.setVisibility(8);
        } else {
            viewGroup.setVisibility(4);
        }
        kn knVar = this.f108759e;
        if (knVar.G.containsKey(viewGroup) && (mVar = (cb2.m) knVar.G.get(viewGroup)) != null) {
            mVar.h();
        }
        return oh5.f0.f319900a;
    }
}
