package com.tencent.mm.plugin.finder.live.view;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class a7 implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameDataView f109778a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Continuation f109779b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f109780c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f109781d;

    public a7(FinderLiveGameDataView finderLiveGameDataView, Continuation continuation, String str, String str2) {
        this.f109778a = finderLiveGameDataView;
        this.f109779b = continuation;
        this.f109780c = str;
        this.f109781d = str2;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e(this.f109778a.f109537f, "createStore fail!", null);
        Result.Companion companion = Result.INSTANCE;
        this.f109779b.resumeWith(Result.m311constructorimpl(-1000));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j(this.f109778a.f109537f, "createStore success!", null);
        Result.Companion companion = Result.INSTANCE;
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        this.f109779b.resumeWith(Result.m311constructorimpl(Integer.valueOf(((com.tencent.mm.feature.lite.i) g0Var).lb(this.f109780c, "updateBannerInfo", this.f109781d))));
    }
}
