package com.tencent.mm.plugin.finder.live.view;

import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class n1 implements i40.f0 {

    /* renamed from: a */
    public final /* synthetic */ Continuation f110140a;

    /* renamed from: b */
    public final /* synthetic */ String f110141b;

    /* renamed from: c */
    public final /* synthetic */ String f110142c;

    public n1(Continuation continuation, String str, String str2) {
        this.f110140a = continuation;
        this.f110141b = str;
        this.f110142c = str2;
    }

    @Override // i40.f0
    public void fail() {
        com.tencent.mm.sdk.platformtools.m2.e("FinderLiveAnchorDataPanelView", "updateLiteApp: createStore fail!", null);
        Result.Companion companion = Result.INSTANCE;
        this.f110140a.resumeWith(Result.m311constructorimpl(-1000));
    }

    @Override // i40.f0
    public void success() {
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorDataPanelView", "updateLiteApp: createStore success!", null);
        Result.Companion companion = Result.INSTANCE;
        i40.g0 g0Var = (i40.g0) bv4.n0.c(i40.g0.class);
        this.f110140a.resumeWith(Result.m311constructorimpl(Integer.valueOf(((com.tencent.mm.feature.lite.i) g0Var).lb(this.f110141b, "dataPanelStore/updateDataPanelStr", this.f110142c))));
    }
}
