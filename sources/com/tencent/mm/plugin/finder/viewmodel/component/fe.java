package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import gf5.vc0;

/* loaded from: classes.dex */
public final class fe extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ ie f126352d;

    /* renamed from: e */
    public final /* synthetic */ BaseFinderFeed f126353e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(ie ieVar, BaseFinderFeed baseFinderFeed) {
        super(0);
        this.f126352d = ieVar;
        this.f126353e = baseFinderFeed;
    }

    @Override // di5.a
    public Object invoke() {
        vj.h9.b(((f74.k8) ((vj.i9) bv4.n0.c(vj.i9.class))).Ka(), this.f126352d.getActivity(), vc0.TingScene_FinderTimeline, null, 0, 0, ah0.v.t(this.f126353e.getItemId()), 4, null);
        return Boolean.TRUE;
    }
}
