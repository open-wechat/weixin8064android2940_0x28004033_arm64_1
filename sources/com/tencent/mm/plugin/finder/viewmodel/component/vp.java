package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class vp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f128128d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        super(0);
        this.f128128d = finderImmersiveVideoUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return new RecyclerView(this.f128128d.getActivity(), null);
    }
}
