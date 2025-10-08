package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class y6 implements i40.s {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FinderLiveGameDataView f110409a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.c0 f110410b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Continuation f110411c;

    public y6(FinderLiveGameDataView finderLiveGameDataView, kotlin.jvm.internal.c0 c0Var, Continuation continuation) {
        this.f110409a = finderLiveGameDataView;
        this.f110410b = c0Var;
        this.f110411c = continuation;
    }

    @Override // i40.s
    public void a(View liteAppView) {
        kotlin.jvm.internal.o.g(liteAppView, "liteAppView");
        FinderLiveGameDataView finderLiveGameDataView = this.f110409a;
        com.tencent.mm.sdk.platformtools.m2.s(finderLiveGameDataView.f109537f, "startLiteAppView success,liteAppView:" + liteAppView, null);
        FinderLiveGameDataView.d(this.f110410b, this.f110411c, finderLiveGameDataView, true);
    }

    @Override // i40.s
    public void fail() {
        FinderLiveGameDataView finderLiveGameDataView = this.f110409a;
        com.tencent.mm.sdk.platformtools.m2.e(finderLiveGameDataView.f109537f, "startLiteAppView fail!", null);
        FinderLiveGameDataView.d(this.f110410b, this.f110411c, finderLiveGameDataView, false);
    }
}
