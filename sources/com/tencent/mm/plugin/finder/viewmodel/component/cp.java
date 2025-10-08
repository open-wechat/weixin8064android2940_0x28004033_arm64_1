package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes2.dex */
public final class cp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveImageUIC f126008d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cp(FinderImmersiveImageUIC finderImmersiveImageUIC) {
        super(0);
        this.f126008d = finderImmersiveImageUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return new RecyclerView(this.f126008d.getActivity(), null);
    }
}
