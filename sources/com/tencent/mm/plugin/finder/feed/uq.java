package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;

/* loaded from: classes9.dex */
public final class uq extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ sf2.v f104988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vq f104989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f104990f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uq(sf2.v vVar, vq vqVar, kotlin.jvm.internal.f0 f0Var) {
        super(0);
        this.f104988d = vVar;
        this.f104989e = vqVar;
        this.f104990f = f0Var;
    }

    @Override // di5.a
    public Object invoke() {
        WxRecyclerAdapter wxRecyclerAdapter;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.SelectPresenter", "activity profile tab update count: " + this.f104988d.f355627d.getInteger(4), null);
        br brVar = this.f104989e.f105066h;
        if (brVar != null && (wxRecyclerAdapter = brVar.f100551r) != null) {
            wxRecyclerAdapter.notifyItemChanged(this.f104990f.f292775d);
        }
        return oh5.f0.f319900a;
    }
}
