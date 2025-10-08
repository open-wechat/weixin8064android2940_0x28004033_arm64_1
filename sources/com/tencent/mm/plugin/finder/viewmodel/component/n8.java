package com.tencent.mm.plugin.finder.viewmodel.component;

import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import wq4.gd2;

/* loaded from: classes2.dex */
public final class n8 extends m8 {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f127175e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ p8 f127176f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f127177g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n8(BaseFinderFeed baseFinderFeed, p8 p8Var, c75.s0 s0Var) {
        super(baseFinderFeed);
        this.f127175e = baseFinderFeed;
        this.f127176f = p8Var;
        this.f127177g = s0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        c75.s0 s0Var = this.f127177g;
        BaseFinderFeed baseFinderFeed = this.f127175e;
        this.f127176f.B3(s0Var, (gd2) obj, baseFinderFeed);
    }
}
