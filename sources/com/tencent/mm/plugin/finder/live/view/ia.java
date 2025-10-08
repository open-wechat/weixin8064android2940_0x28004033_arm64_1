package com.tencent.mm.plugin.finder.live.view;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class ia implements i40.f0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Continuation f110025a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f110026b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f110027c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f110028d;

    public ia(Continuation continuation, String str, String str2, String str3) {
        this.f110025a = continuation;
        this.f110026b = str;
        this.f110027c = str2;
        this.f110028d = str3;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveProductSizeAssistPanelView", "updateLiteApp: createStore fail!", null);
        Result.Companion companion = Result.INSTANCE;
        this.f110025a.resumeWith(Result.m311constructorimpl(-1000));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveProductSizeAssistPanelView", "updateLiteApp: createStore success!", null);
        Result.Companion companion = Result.INSTANCE;
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        this.f110025a.resumeWith(Result.m311constructorimpl(Integer.valueOf(((com.tencent.mm.feature.lite.i) g0Var).lb(this.f110026b, this.f110027c, this.f110028d))));
    }
}
