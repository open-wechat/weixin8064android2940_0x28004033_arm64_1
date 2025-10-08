package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;

/* loaded from: classes2.dex */
public final class lp extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderImmersiveVideoUIC f127045d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lp(FinderImmersiveVideoUIC finderImmersiveVideoUIC) {
        super(0);
        this.f127045d = finderImmersiveVideoUIC;
    }

    @Override // di5.a
    public Object invoke() {
        return (FinderMediaLayout) this.f127045d.B3().f429294f.findViewById(R.id.fs6);
    }
}
